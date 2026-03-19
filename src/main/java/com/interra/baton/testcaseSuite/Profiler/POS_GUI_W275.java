package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.XmlUtils;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W275 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    /***********************
     * Testcase Attributes *
     ***********************/
    private final void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO","Verify that Baton is able to profile the elementary streams in UV files"
        		+ "Baton should be able to profile the mp4a atom with version2 specific stream "
        		+ "Verify that user can profile any MP4 stream having BWF essence");
        attributeMap.put("JIRA_ID", "None");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "POS_GUI_W275,POS_GUI_W276,POS_GUI_W277");
    }

    public POS_GUI_W275(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase *
     ************************/
    public final void executeTestcase() {

        TLM.accessTLM().addReport("[ REPORT | executeTestcase ] : Execution initiated for POS_GUI_W275,POS_GUI_W276,POS_GUI_W277.", 1);

        // ----------------------------
        // 1️⃣ PROFILE INDIVIDUAL STREAMS
        // ----------------------------

        String stream1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
                + File.separator + "MP4Streams" + File.separator + "UltraViolet"
                + File.separator + "DECE_UV_854_23_640x75" + File.separator
                + "Solekai021_854_23_640x75" + File.separator + "Solekai021_854_23_640x75.uvu";

        String stream2 = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()
                + "\\Baton\\Baton Customer\\JIRA\\Interra-DMG\\BTN-9168\\qc_test_video.mov";

        String stream3 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
                + File.separator + "MP4Streams" + File.separator + "TVB"
                + File.separator + "PREVIEW.mov";

        RestApiCaller.accessRestApiCaller().createProfiles(stream1, null);
        RestApiCaller.accessRestApiCaller().createProfiles(stream2, null);
        RestApiCaller.accessRestApiCaller().createProfiles(stream3, null);
//
        Profiler.accessProfiler().waitForTaskFinished();

        // ----------------------------
        // 2️⃣ PARSE VR OUTPUT FOR ALL 3 FILES
        // ----------------------------

        HashMap<String, HashMap<String, HashMap<String, String>>> vrFile1 =
                getVRData("Solekai021_854_23_640x75.uvu", "[VR - File1]");

        HashMap<String, HashMap<String, HashMap<String, String>>> vrFile2 =
                getVRData("qc_test_video.mov", "[VR - File2]");

        HashMap<String, HashMap<String, HashMap<String, String>>> vrFile3 =
                getVRData("PREVIEW.mov", "[VR - File3]");

        // Build dynamic expected Map for XML Validation
        Map<String, HashMap<String,String>> exp1 = buildExpectedMap(vrFile1);
        Map<String, HashMap<String,String>> exp2 = buildExpectedMap(vrFile2);
        Map<String, HashMap<String,String>> exp3 = buildExpectedMap(vrFile3);

        // ----------------------------
        // 3️⃣ GENERATE SEPARATE TEST PLANS
        // ----------------------------

        Profiler.accessProfiler().generateProfiledTestPlan(
                new ArrayList<String>() {{ add("Solekai021_854_23_640x75.uvu"); }},
                "POS_GUI_W275");

        Profiler.accessProfiler().generateProfiledTestPlan(
                new ArrayList<String>() {{ add("qc_test_video.mov"); }},
                "POS_GUI_W276");

        Profiler.accessProfiler().generateProfiledTestPlan(
                new ArrayList<String>() {{ add("PREVIEW.mov"); }},
                "POS_GUI_W277");

        // ----------------------------
        // 4️⃣ DOWNLOAD XMLs
        // ----------------------------

        // Read the downloaded XML and verify EBU codes
        String xmlDir = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT" ;
      
        RestApiCaller.accessRestApiCaller().getxmlOfTestplan("POS_GUI_W275", xmlDir, null);
        RestApiCaller.accessRestApiCaller().getxmlOfTestplan("POS_GUI_W276", xmlDir, null);
        RestApiCaller.accessRestApiCaller().getxmlOfTestplan("POS_GUI_W277", xmlDir, null);

        String tpXml1 = xmlDir + File.separator + "POS_GUI_W275.xml";
        String tpXml2 = xmlDir + File.separator + "POS_GUI_W276.xml";
        String tpXml3 = xmlDir + File.separator + "POS_GUI_W277.xml";

        // ----------------------------
        // 5️⃣ VALIDATE ALL 3 XMLs
        // ----------------------------

        validateDynamicConfigurations(tpXml1, exp1, "POS_GUI_W275");
        validateDynamicConfigurations(tpXml2, exp2, "POS_GUI_W276");
        validateDynamicConfigurations(tpXml3, exp3, "POS_GUI_W277");

        TLM.accessTLM().addReport("[ REPORT ] : Validation completed for all 3 files.", 1);
    }

    /************************
     * VR PARSER METHOD
     ************************/
    private HashMap<String, HashMap<String, HashMap<String, String>>> getVRData(String file, String tag) {

        Map<String, ArrayList<String>> window =
                VerificationReport.accessVerificationReport().openVRInNewWindow(file);

        HashMap<String, HashMap<String, HashMap<String, String>>> data =
                VerificationReport.accessVerificationReport().getSummaryPageNodeDetails();
        
        VerificationReport.accessVerificationReport().closeVRInNewWindow(window);
        
        Navigator.navigateTo("Profiles");
        TLM.accessTLM().addReport(tag + " Data: " + data, 1);
        return data;
    }

    /************************
     * BUILD EXPECTED MAP
     ************************/
    private Map<String, HashMap<String,String>> buildExpectedMap(
    	        HashMap<String, HashMap<String, HashMap<String,String>>> vr) {

    	    Map<String, HashMap<String,String>> finalMap = new HashMap<>();

    	    // ----------------------------7
    	    // 1) CONTAINER
    	    // ----------------------------
    	    String containerName = vr.get("Container").get("Conformance")
    	            .keySet().iterator().next();

    	    HashMap<String,String> cont = new HashMap<>();
    	    cont.put("category", guessCategory(containerName));
    	    cont.put("name", cleanName(containerName));   // FIXED
    	    cont.put("type", "container");

    	    finalMap.put("Container", cont);

    	    // ----------------------------
    	    // 2) VIDEO
    	    // ----------------------------
    	    String videoName = vr.get("Video").get("Conformance")
    	            .keySet().iterator().next();

    	    HashMap<String,String> video = new HashMap<>();
    	    video.put("category", guessCategory(videoName));
    	    video.put("name", cleanName(videoName));   // FIXED
    	    video.put("type", "elementary");

    	    finalMap.put("Video", video);

    	    // ----------------------------
    	    // 3) AUDIO
    	    // ----------------------------
    	    String audioName = vr.get("Audio").get("Conformance")
    	            .keySet().iterator().next();

    	    HashMap<String,String> audio = new HashMap<>();
    	    audio.put("category", guessCategory(audioName));
    	    audio.put("name",  cleanName(audioName));   // FIXED
    	    audio.put("type", "elementary");

    	    finalMap.put("Audio", audio);

    	    return finalMap;
    	}

    private String guessCategory(String name) {
        name = name.toLowerCase();
        if (name.contains("h264")) return "H264Video";
        if (name.contains("aac")) return "AACAudio";
        if (name.contains("bwf")) return "BWFAudio";
        if (name.contains("mov")) return "MP4";  
        if (name.contains("mp4")) return "MP4";
        if (name.contains("mpeg2")) return "MPEG2Video";
        if (name.contains("ultraviolet")) return "UltraViolet";
        return "Unknown";
    }
    private String cleanName(String s) {

        // Remove (ID=7), (ID=3) etc.
        s = s.replaceAll("\\(ID=.*?\\)", "");

        // Collapse extra spaces
        s = s.replaceAll("\\s+", " ").trim();

        // Remove spaces between "H264 Video" → "H264Video"
        s = s.replace(" Video", "Video");
        s = s.replace(" Audio", "Audio");
        s = s.replace(" File", "");

        return s;
    }


    /************************
     * VALIDATION METHOD
     ************************/
    private void validateDynamicConfigurations(
            String xmlPath,
            Map<String, HashMap<String,String>> expectedMap,
            String tcID) {

        try {
            Document doc = XmlUtils.loadXml(xmlPath);

            for (String key : expectedMap.keySet()) {

                HashMap<String,String> attrs = expectedMap.get(key);

                boolean exists = XmlUtils.containsTagWithAttributes(doc,"configuration",attrs);

                TLM.accessTLM().addReport(
                        "["+tcID+"] Validate " + key + " : " + attrs,
                        1,
                        "EQ",
                        exists ? 1 : 0,
                        1
                );
            }

        } catch (Exception e) {
            TLM.accessTLM().addReport(
                    "["+tcID+"] Exception occurred while validating XML.",
                    1, "EX", 0, 1);
        }
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
        TLM.accessTLM().addReport("[ Testcase | cleanState ] : Cleaning profiler tasks POS_GUI_W275,POS_GUI_W276,POS_GUI_W277.", 1);
        SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
    }
}
