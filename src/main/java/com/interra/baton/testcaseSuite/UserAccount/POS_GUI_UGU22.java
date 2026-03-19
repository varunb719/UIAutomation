package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU22 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;
	private XmlRpcClient AdminBaton;
	public static int	i = 1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that any user can add 'Report Comment' For Verification Report.\r\n" + 
				"\r\n" + 
				"Note: Check with all users (Admin, Planner, User, Viewer)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU22");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU22(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU8.",	1);
		/* Pre-requisite: files should be scheduled */
		/** Schedule a file. **/
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		
		ReportComment("viewer","viewer");
		ReportComment("admin","Administrator");
		ReportComment("user","User");
		ReportComment("planner","Test Plan Manager");
	}
	
	public void ReportComment(String user, String AddedByOnVR) {

		/* 1. Login in Baton with Admin/Planner/User/Viewer */
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, user, 1);
		Navigator.navigateTo("TASKS");
				
		/** Starting Review in VR. **/
		Browser.getBrowserInstance().delay(3);
		/* 2. Open VR */
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/* Add Report comment */
		/* 3. Click on start review
		4. Click “Add report comment”
		5. Add some comment tab and click on finish review
		*/
		
		VerificationReport.accessVerificationReport().addReportCommentWithoutRating("POS_GUI_UGU22 Comment");
		
		/* 6. Navigate to comment --> Report comment tab and observe */		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		Browser.getBrowserInstance().delay(2);
		WebElement comment  = Accounts.accessAccounts().checkCommentSectionOnVR("comment");
		TLM.accessTLM().addReport("[USERGROUP | ReportComment] : Comments Visible ", comment.getText().contains("POS_GUI_UGU22 Comment"));
		
		
		WebElement addedBy = Accounts.accessAccounts().checkCommentSectionOnVR("addedBy");
		System.out.println(addedBy);
		System.out.println(AddedByOnVR);
		TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedBy Visible ",addedBy.getText().contains(AddedByOnVR));
		
		WebElement addedOn = Accounts.accessAccounts().checkCommentSectionOnVR("addedOn");
		if(addedOn.getText() != null) {
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedOn Visible ", 1 , "EQ",1, 1);
		}
		else {
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : addedOn Visible ", 1 , "EQ",0, 1);
				
		}
		
		/* 7. Again click on Start review and navigate to comment tab
		8. Edit the report comment by clicking “:”
		*/
		/* Edit Report Comment */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().editReportCommentWithoutRating("POS_GUI_UGU22 Comment", "POS_GUI_UGU22 Comment Updated");
		/* 9  Now delete comment by clicking “:”. */
		/* Start Review */
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		Browser.getBrowserInstance().delay(1);
		
		/* Click on : three dots vertical */
		
		
		WebElement three_dots = MonitorTaskOR.getElement("MORE_OPTIONS");
		if(three_dots.isDisplayed()) {
			three_dots.click();			
		}
		TLM.accessTLM().addReport("[USERGROUP | ReportComment] : CLICKED ON THREE DOTS VERTICAL ",three_dots.isDisplayed() );
		/* Delete Comment */
		WebElement commentDelete = VerificationReportOR.getDisplayedElement("COMMENT_DELETE");
		if(commentDelete.isDisplayed()) {
			commentDelete.click();
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : CLICKED ON COMMENT DELETE ", 1 , "EQ",1, 1);
		}
		else {
			TLM.accessTLM().addReport("[USERGROUP | ReportComment] : CLICKED ON COMMENT DELETE ", 1 , "EQ",0, 1);
		}
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		/* 10. Observe Audit trail tab */
		System.out.println(i);
		String si = Integer.toString(i);
		
		HashMap<String , HashMap<String , String >> validate1 = 
		VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		
		TLM.accessTLM().addReport(" [ USERGROUP | AuditTrail ] : AUDITTRAIL TAB CONTAINS INFORMATION ",
				(validate1.get(si).get("Comment").contains("Comment with Id-1 is added to the report by "+AddedByOnVR)));
		
		i=i+3;
		//VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU22.",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }


}
