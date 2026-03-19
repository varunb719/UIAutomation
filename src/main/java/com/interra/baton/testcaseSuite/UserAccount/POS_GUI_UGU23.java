package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU23 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;
	private XmlRpcClient AdminBaton;
	public  int	i = 1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that any user can add 'Error Comments' for Verification Report.\r\n" + 
				"\r\n" + 
				"Note: Check with all users (Admin, Planner, User, Viewer)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU23");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU23(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU23.",	1);
		/* Pre-Requestes : Files should be scheduled */
		/** Schedule a file. **/		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"\\Baton Regression\\BatonQA\\"
				+ "StreamsforPriorityRegression\\PackageFormat\\MPEGDash\\BTN-7168\\"
				+ "SPE_The_International_Trailer\\Trailer_.mpd");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		ReportComment("admin","Administrator");
//		ReportComment("user","user");
//		ReportComment("planner","Test Plan Manager");
	}
	
	public void ReportComment(String user, String AddedByOnVR) {
		/* 1. Login in Baton with Admin/Planner/User/Viewer */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, user, 1);
		Navigator.navigateTo("TASKS");
		/*  2.Open some scheduled stream. */
		
		/** Starting Review in VR. **/
		Browser.getBrowserInstance().delay(3);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Trailer_.mpd");
		/* Add Report comment */
//		3.Goto Errors tab. Click start Review and Add 2-3 error comments for 2-3 different errors.
//		4 Click on finish review
//		5.Goto Comments -> Error Comments tab.
//		6.Again click on Start review and navigate to comment tab
//		8.Edit the report comment by clicking “:”
//		9.Now delete comment by clicking “:”.
//		10.Observe Audit trail tab	
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "The number of audio track(s) are 2. Specified criteria: Report as Serious if  'Audio Tracks Count'  is not 1.", "POS_GUI_UGU23_COMMENT 1");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "AdaptationSet mimeType for Period 1, AdaptationSet 1 found to be audio/vnd.sony.m4a.  \n" + 
				"Restriction specified: audio/vnd.sony.sna, audio/mp4.", "POS_GUI_UGU23_COMMENT 2");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "The"
				+ " number of video track(s) are 6. Specified criteria: Report as Serious if  'Video Tracks Count'  is not 1.", "POS_GUI_UGU23_COMMENT 3");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(2);
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Error Comments");
		
		
		WebElement comment  = VerificationReport.accessVerificationReport().checkCommentSectionOnVR("comment");
		TLM.accessTLM().addReport("[USERGROUP | ReportComment] : Comments Visible ", comment.getText().contains("POS_GUI_UGU23_COMMENT 2"));
//		
//		
		WebElement addedBy = Accounts.accessAccounts().checkCommentSectionOnVR("addedBy");
		TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedBy Visible ",addedBy.getText().contains(AddedByOnVR));
//		
		WebElement addedOn = Accounts.accessAccounts().checkCommentSectionOnVR("addedOn");
		if(addedOn.getText() != null) {
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedOn Visible ", 1 , "EQ",1, 1);
		}
		else {
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedOn Visible ", 1 , "EQ",0, 1);
				
		}
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
    	VerificationReport.accessVerificationReport().actionOnError("Edit","POS_GUI_UGU23_COMMENT 1","POS_GUI_UGU23_COMMENT UPDATE 1");
    	VerificationReport.accessVerificationReport().actionOnError("Edit","POS_GUI_UGU23_COMMENT 2","POS_GUI_UGU23_COMMENT UPDATE 2");
    	VerificationReport.accessVerificationReport().actionOnError("Edit","POS_GUI_UGU23_COMMENT 3","POS_GUI_UGU23_COMMENT UPDATE 3");
    	
    	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
    	
    	
    	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
    	VerificationReport.accessVerificationReport().actionOnError("Delete","POS_GUI_UGU23_COMMENT UPDATE 1",null);
    	VerificationReport.accessVerificationReport().actionOnError("Delete","POS_GUI_UGU23_COMMENT UPDATE 2",null);
    	VerificationReport.accessVerificationReport().actionOnError("Delete","POS_GUI_UGU23_COMMENT UPDATE 3",null);
    	
    	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		
		/* Check in Audit Trail */
		System.out.println(i);
		String si = Integer.toString(i);
		
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		
		//System.out.println(validate1.get(i).get("Comment"));
		if(validate1.get(si).get("Comment").contains("Comment added on 1 error(s) by "+AddedByOnVR)){
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION ",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION.",1,"EQ",0, 1);
		}
		i=i+3;
		si = Integer.toString(i);
		if(validate1.get(si).get("Comment").contains("Comment with Id-1 is edited by "+AddedByOnVR)){
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION ",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION.",1,"EQ",0, 1);
		}
		i=i+3;
		si = Integer.toString(i);
		if(validate1.get(si).get("Comment").contains("Comment with Id-1 is deleted by "+AddedByOnVR)){
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION ",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION.",1,"EQ",0, 1);
		}
		i=i+3;
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU23.",1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }

}
