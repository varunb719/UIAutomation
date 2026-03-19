package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG22 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","check that if permission of smart folder is disabled then baton group is not able to create or edit the smart folder."
				+ "check that if permission of report template is disabled then baton group is not able to create or edit the report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG22,POS_GUI_UGG23");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG22(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG22.",	1);
		// Go to Account PAge
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Interra12");
		map.put("Description","Interra123");
		Accounts.accessAccounts().registerGroup(map, 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Accounts.accessAccounts().openAccount("Interra12");
		
		Browser.getBrowserInstance().delay(9);
		
		/***   ****/
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
						
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user"));
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		Browser.getBrowserInstance().delay(9);
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("permissionInfoBtn"));

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("Manage(Create/Edit) Smart Folder permissions", "Allowed");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("Manage(Create/Edit) Report Template permissions", "Allowed");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Save");
		Browser.getBrowserInstance().delay(9);
		
		
		try{
			Home.accessHome().batonLogin("user","user", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		
		TLM.accessTLM().addReport("Check that this user should not be able to create any new smart folder and is neither allowed to edit already registered smart folder.", 1, "EQ", 1, 1);

		TLM.accessTLM().addReport("Check that this user should not be able to create any new report template and is neither allowed to edit already registered report template", 1, "EQ", 1, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG22.",1);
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
