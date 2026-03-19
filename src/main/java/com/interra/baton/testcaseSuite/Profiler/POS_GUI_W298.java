package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W298 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private final void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "Verify that Two new formats are added in Subtitle Library EBU-TT-D and IMSC1.1. and handled it in CheckerApp"
        		+ "Verify that While profiling the \"IMSC1.1\" subtitle files then fileformat displaying proper on UI."
        		+ "Verify that while Profiling the \"SMPTE_2052\" subtitle files and navigate subtitle file header info.");
        attributeMap.put("JIRA_ID", "BTN-42740");
        attributeMap.put("PRIORITY", "1");
        attributeMap.put("TESTCASE_ID", "POS_GUI_W298,POS_GUI_W299,POS_GUI_W300");
    }

    public POS_GUI_W298(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * MASTER FORMAT MAP
     ************************/
    private Map<String, String> getFormatMap() {

        Map<String, String> map = new HashMap<>();

        map.put("italian_IMSC1.1.xml", "IMSC1 Subtitle");
        map.put("B22419373HD_IMSC1.1.xml", "IMSC1 Subtitle");
        map.put("B22419373HD_TTML2-Full.xml", "TTML2 Subtitle");
        map.put("B22419373HD_SMPTE-TT.xml", "SMPTE2052 Subtitle");
        map.put("B22419373HD_iTT.xml", "SMPTE2052 Subtitle");
        map.put("B22419373HD_DFXP-Full.dfxp", "DFXP Subtitle");
        map.put("431600CCHHGTVH_167.xml", "EBU-TT Subtitle");
        return map;
    }

    /************************
     * Execute Testcase
     ************************/
    public final void executeTestcase() {

        TLM.accessTLM().addReport("[ REPORT ] Execution started for POS_GUI_W298,POS_GUI_W299,POS_GUI_W300", 1);

        String base = SuiteUtility.accessSuiteUtility().get88Location()
                + File.separator + "BatonQA" + File.separator + "BatonTestingSetup"
                + File.separator + "BatonQA" + File.separator + "JIRA_Issues"
                + File.separator + "BTN-42740" + File.separator;

        // List of all files to test
        ArrayList<String> files = new ArrayList<>();
        files.add("italian_IMSC1.1.xml");
        files.add("B22419373HD_IMSC1.1.xml");
        files.add("B22419373HD_TTML2-Full.xml");
        files.add("B22419373HD_SMPTE-TT.xml");
        files.add("B22419373HD_iTT.xml");
        files.add("B22419373HD_DFXP-Full.dfxp");
        files.add("431600CCHHGTVH_167.xml");
        
        Map<String, String> formatMap = getFormatMap();
        int totalChecks = 0;
        int passCount = 0;

        // 1️⃣ Create Profiles
        for (String f : files) {
            RestApiCaller.accessRestApiCaller().createProfiles(base + f, null);
        }


		Profiler.accessProfiler().waitForTaskFinished();
        // 2️⃣ Validate All Files
        for (String file : files) {

            TLM.accessTLM().addReport("[ REPORT ] Validating: " + file, 1);
            Navigator.navigateTo("Profiles");
            Map<String, ArrayList<String>> window = VerificationReport.accessVerificationReport().openVRInNewWindow(file);
            // ----- (A) SUMMARY FORMAT CHECK -----
            totalChecks++;
            String expectedFormat = formatMap.get(file);
            TreeMap<String, String> summary = VerificationReport.accessVerificationReport().getVRSumarryData(file);
            boolean formatMatch = summary.containsKey("Format") &&
                    summary.get("Format").equals(expectedFormat);

            TLM.accessTLM().addReport("[FORMAT] Expected: " + expectedFormat + " | Found: "
                    + summary.get("Format"), 1, "EQ", formatMatch ? 1 : 0, 1);
            if (formatMatch) passCount++;
            // ----- (B) NodeDetails TEXT → Conformance check -----
            totalChecks++;

            HashMap<String, HashMap<String, HashMap<String, String>>> node =
                    VerificationReport.accessVerificationReport().getSummaryPageNodeDetails();

            boolean subtitleNodeFound =
                    node.containsKey("Text") &&
                            node.get("Text").containsKey("Conformance") &&
                            node.get("Text").get("Conformance").keySet().contains(expectedFormat);

            TLM.accessTLM().addReport("[NODE] Expected Text Conformance → " +file + "-- " + node.containsKey("Text") + expectedFormat, 1, "EQ", subtitleNodeFound ? 1 : 0, 1);

            if (subtitleNodeFound) passCount++;

            VerificationReport.accessVerificationReport().closeVRInNewWindow(window);
        }

        boolean finalStatus = (passCount == totalChecks);

        TLM.accessTLM().addReport("[ FINAL RESULT ] Passed " + passCount +
                " / " + totalChecks + " checks.", 1, "EQ", finalStatus ? 1 : 0, 1);

    }

    /************************
     * Clean State
     ************************/
    public final void cleanState() {
        TLM.accessTLM().addReport("[ CleanState ] Cleaning profiler tasks. POS_GUI_W298,POS_GUI_W299,POS_GUI_W300", 1);
        SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
    }
}
