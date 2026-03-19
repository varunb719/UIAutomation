package com.interra.baton.testcaseSuite.UserAccount;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU123 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that the added comment is displayed in Logs related to report review");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU123,POS_GUI_UGU124");
	}

	public POS_GUI_UGU123(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU123.", 1);
		//Login with Planner
		Home.accessHome().batonLogin("planner", "planner",1);
		//Copy TestPlan and Schedule a File
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "POS_GUI_UGU123");
		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+ File.separator+ "MXF"+ File.separator+ "10 minutes.mxf";
		taskMap.put("media_file", path);
        taskMap.put("priority", "High");
        taskMap.put("test_plan", "POS_GUI_UGU123");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "POS_GUI_UGU12");
		HashMap<String, String> taskMap1 = new HashMap<>();
		String path1 =SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "Profile.gxf";
		taskMap1.put("media_file", path1);
        taskMap1.put("priority", "Normal");
        taskMap1.put("test_plan", "POS_GUI_UGU12");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap1, null);
		
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		HashMap<String ,String> data = new HashMap<String ,String>();
		data.put("nodename", "BWF Audio (ID=3,Parent=2)");
		data.put("synopsis", "The number of audio channels does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Add comment", "POS_GUI_UGU123_Error_Comment_Planner");
		
		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		//SuiteUtility.accessSuiteUtility().getInstallationInfoValue("");
		// jira issue filled for export system info response install_dir showing api-server path- that should be C:\Baton only
		//Right now using full path here. asjira issue fixed- will use method getInstallationInfoValue
		String user = "Test Plan Manager";
		String installDir = "C:" + File.separator + "Baton" + File.separator + "api_server"; 
		String logFile = installDir + File.separator + "var" + File.separator + "logs" + File.separator + "baton.log";
        String searchText = "Comment added on 1 error(s) by " + user ;
        TLM.accessTLM().addReport(
        	    " [ REPORT | POS_GUI_UGU123] : Comment added by Planner in api_server_log",1,"EQ",SuiteUtility.accessSuiteUtility().searchLogFile(logFile, searchText) ? 1 : 0, 1);	
        VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		///user
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user",1);
        Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		HashMap<String ,String> data1 = new HashMap<String ,String>();
		data1.put("nodename", "LPCM Audio (ID=1)");
		data1.put("synopsis", "The number of audio channels does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data1, "Add comment", "POS_GUI_UGU12_Error_Comment_user");
		
		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		String username = "User";
		searchText = "Comment added on 1 error(s) by " + username;
		 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU123] : Comment added by Planner in api_server_log",1,"EQ",SuiteUtility.accessSuiteUtility().searchLogFile(logFile, searchText) ? 1 : 0, 1);	
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		
		
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Accounts.accessAccounts().createUserInGroup("ABCD", "admin_rights");
		
		Home.accessHome().batonLogin("ABCD", "ABCD",1);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "POS_GUI_UGU12");
		String Path12 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "Profile.gxf";	
		HashMap<String, String> taskMap2 = new HashMap<>();
		taskMap2.put("media_file", Path12);
		taskMap2.put("priority", "Normal");
		taskMap2.put("test_plan", "POS_GUI_UGU12");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap2, null);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
        Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		HashMap<String ,String> data2 = new HashMap<String ,String>();
		data2.put("nodename", "LPCM Audio (ID=2)");
		data2.put("synopsis", "The number of audio channels does not match the specified criteria.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Add comment", "POS_GUI_UGU124_Error_Comment_ABCD");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		String user1 = "ABCD";
		searchText = "Comment added on 1 error(s) by "+ user1;
		 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU123] : Comment added by Planner in api_server_log",1,"EQ",SuiteUtility.accessSuiteUtility().searchLogFile(logFile, searchText) ? 1 : 0, 1);	
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);	
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
try {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU123 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_UGU123", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_UGU12", null);
		String [] account = {"ABCD"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);
} catch (Exception e) {
    this.objBrowser.objTLM.addReport(
        " [ Testcase | cleanState ] : Execution failed due to exception - " + e.getMessage(), 1
    );
    e.printStackTrace(); 
}
	}
}
