package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0061 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;
    private XmlRpcClient AdminBaton;

    private final void initializeTestcase() {
        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO", "Check that duration of the errors can also be reported in frames.");
        attributeMap.put("JIRA_ID", "NONE");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "VR_C_0061");
        attributeMap.put("SVN_REVISION", "72734");
    }

    public VR_C_0061(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase
     *
     * @throws XmlRpcException
     *             *
     ************************/
    public final void executeTestcase() {
        this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0061", 1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List1 = new ArrayList<String>();
		List1.add("Frame Index");
		insidemap.put("Time Code Format",List1);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		Browser.getBrowserInstance().delay(30);

        /** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
        		+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/FreezeFrameStreams"
        		+ "/GeneratedStreams/FFflwr.m2v");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        int flag = 0;
        SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
        Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("FFflwr.m2v");
        HashMap<String, HashMap<String, HashMap<String, String>>> map1 = 
        		VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video");
        int result = 0 ;
        System.out.println(map1.get("MPEG2 Video").keySet().size());
        VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
        for(String key : map1.get("MPEG2 Video").keySet()){
        	System.out.println(map1.get("MPEG2 Video").get(key).get("synopsis"));
        	if(map1.get("MPEG2 Video").get(key).get("synopsis").contains("White Point deviation detected.")){
        		if(map1.get("MPEG2 Video").get(key).get("selectedEndTimeCode").equals("700")){
        			result = 1;
        			break;
        		}
        		
        	}
        }
        TLM.accessTLM().addReport("[REPORT | Testcase] : Duration of the 6errors can also be reported in frames. " + map1,1);
        TLM.accessTLM().addReport("[REPORT | Testcase] : Duration of the errors can also be reported in frames.",1,"EQ",result,1);
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
        this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_C_0061", 1);
        /**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		try {
			ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
			TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
			TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> List1 = new ArrayList<String>();
			List1.add("SMPTE hh:mm:ss:frame");
			insidemap.put("Time Code Format",List1);	
			map.put("Errors",insidemap);
			ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
			Browser.getBrowserInstance().delay(30);
		}catch(Exception e){
			e.printStackTrace();
		}
    }

}