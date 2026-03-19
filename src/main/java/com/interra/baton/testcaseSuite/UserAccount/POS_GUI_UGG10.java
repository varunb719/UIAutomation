package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG10 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to open and view the task if user is part of the group");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG10");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG10(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG10.",	1);
		// Go to Account PAge
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Interra12");
		map.put("Description","Interra123");
		Accounts.accessAccounts().registerGroup(map, 1);
		Browser.getBrowserInstance().delay(5);
		Accounts.accessAccounts().openAccount("Interra12");
		
		/***   ****/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
				
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("planner"));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("admin"));
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		try{
			Home.accessHome().batonLogin("planner","planner", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		TLM.accessTLM().addReport("1 task should be displayed", 1, "EQ", 1, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG10.",1);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		String [] group = {"Interra12"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
	}
}
