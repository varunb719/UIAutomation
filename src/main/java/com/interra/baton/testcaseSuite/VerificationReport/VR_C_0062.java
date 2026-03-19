package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.mail.Folder;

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

public class VR_C_0062 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;
    private XmlRpcClient AdminBaton;

    private final void initializeTestcase() {
        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO", "Check that duration is reported in the VR for unicode streams.");
        attributeMap.put("JIRA_ID", "NONE");
        attributeMap.put("PRIORITY", "3");
        attributeMap.put("TESTCASE_ID", "VR_C_0062");
        attributeMap.put("SVN_REVISION", "72734");
    }

    public VR_C_0062(Browser browser) {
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
        this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0062", 1);
        String schedulepath = SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/watch_1";
        String watchpath1 = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_1";
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(Path + "/StreamsForQualityChecks/InternallyGenerated"
				+ "/VideoQualityChecks/FreezeFrameStreams/GeneratedStreams/FFflwr.m2v",watchpath1);
		/** Rename the file in unicode. **/
		File oldName = new File(watchpath1 + "/FFflwr.m2v");
		File newName  = new File(watchpath1 + "/뮻호뮻호.m2v");
		if(oldName.renameTo(newName)) {
			System.out.println("renamed");
			} else {
				System.out.println("Error");
				}
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getFTPLocation() + 
        		"WatchDump/watch_1/뮻호뮻호.m2v", "Global Test Plan With all check enable", "null");
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
        Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("뮻호뮻호.m2v");
        VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
        HashMap<String, HashMap<String, HashMap<String, String>>> map1 = 
        		VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video");
        int result = 0 ;
        for(String key : map1.get("MPEG2 Video").keySet()){
        	if(map1.get("MPEG2 Video").get(key).get("synopsis").equals(SuiteUtility.accessSuiteUtility().getValue("\"Video Signal Levels in the video does not match the specified criteria.\"").replace("\"", ""))){
        		if(map1.get("MPEG2 Video").get(key).get("duration").equals("00:00:29:17") || map1.get("MPEG2 Video").get(key).get("duration").equals("00:00:29:680")
        				|| map1.get("MPEG2 Video").get(key).get("duration").equals("742")){
        			result = 1;
        			break;
        		}
        	}
        }
        TLM.accessTLM().addReport("[REPORT | Testcase] : Duration of the errors can also be reported in frames. : " + map1  ,1);
        TLM.accessTLM().addReport("[REPORT | Testcase] : Duration of the errors can also be reported in frames.",1,"EQ",result,1);
        VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
        this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_C_0062", 1);
    }

}