package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0362 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Now info Related to Report review by Admin would be logged in Baton Logs");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0362,VR_F_0363,VR_F_0364");
		
	}
	public VR_F_0362 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0362,VR_F_0363, VR_F_0364 ",	1);
		/**  Schedule file. **/
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf","Material eXchange Format (MXF) Test Plan","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		Navigator.navigateTo("TASKS");
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		Map<String, ArrayList<String>> windowdata =VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");	
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().addReportCommentWithoutRating("VR_F_0362 _Report Comment Added");
		Browser.getBrowserInstance().delay(2);
	
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		String TaskID = RestApiCaller.accessRestApiCaller().getIdOftask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf", null);
		
		System.out.println("TAskID " + TaskID);
		
		// jira issue filled for export system info response install_dir showing api-server path- that should be C:\Baton only
					//Right now using full path here. asjira issue fixed- will use method getInstallationInfoValue 
					
		String ReportCommentAdded = "[task::"+TaskID+"]: Comment with Id-1 is added to the report by Administrator";
		boolean ReporTCommentfound = SuiteUtility.accessSuiteUtility().searchFromBottom("C:\\Baton\\api_server\\var\\logs\\Baton.log", ReportCommentAdded);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_F_0362 ] : Api Server log discplayed ReporTCommentfound comment added   ",1,"EQ",  ReporTCommentfound?1:0 , 1);
		
		if(Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {		
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		
		windowdata =VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_SD_dolby_10_2.mxf");	
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		 Browser.getBrowserInstance().delay(5);
		
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		 WebUtility.accessWebUtility().refreshBrowser();
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
	
		 String IgnoreMsg = "[task::"+TaskID+"]: All errors ignored by Administrator";
		 boolean IgnoreMsgFound = SuiteUtility.accessSuiteUtility().searchFromBottom("C:\\Baton\\api_server\\var\\logs\\Baton.log", IgnoreMsg);
			
			TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_F_0363 ] : Api Server log discplayed IgnoreMsgFound comment added   ",1,"EQ",  ReporTCommentfound?1:0 , 1);
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");		 	
		 VerificationReport.accessVerificationReport().restoreActions("All Errors");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 String RestoreErrorMsg = "[task::"+TaskID+"]: All errors restored by Administrator";
		 boolean RestoreErrorMsgfound = SuiteUtility.accessSuiteUtility().searchFromBottom("C:\\Baton\\api_server\\var\\logs\\Baton.log", RestoreErrorMsg);
			
		 TLM.accessTLM().addReport(" [ REPORT | Testcase | VR_F_0364 ] : Api Server log discplayed RestoreErrorMsgfound comment added   ",1,"EQ",  RestoreErrorMsgfound?1:0 , 1);
			
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0362,VR_F_0363, VR_F_0364 ",1); 
		try {
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		

     }
	  
}

