package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU49 {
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
		attributeMap.put("SCENARIO","User Preferences should be user specific.\r\n" + 
				"\r\n" + 
				"Note: Check with all users (Admin, Planner, User, Viewer)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU49");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU49(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU49.",	1);
		/* 1) Login Baton With Admin login */		
		/* 2) Now go to User Preferences Section */
		/* 3) Click on Edit button and Change the default settings of "Default view of Test Plan" from "Hierarchial" to "Flat" */
		ArrayList<String> user  = new ArrayList<>();
		user.add("admin");
		//user.add("planner");
		//user.add("user");
		//user.add("viewer");
		
		for (String userName : user) {		
			TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
			innerMap2.put("Default view of Test Plan", new String[] { "Flat", "RadioButton" });
			Home.accessHome().editUserPreferancesSettings(innerMap2);
			//int editPReference = SuiteUtility.accessSuiteUtility().verifyToastContent("Your settings have been updated successfully");
			//int editPReference = SuiteUtility.accessSuiteUtility().verifyToastContent("Updated Successfully");
			
		//	System.out.println(editPReference);
		//	TLM.accessTLM().addReport("[UserAccount |  POS_GUI_UGU49 ] : Setting should be saved properly.", 1, "EQ", 1,editPReference);
//			
			
			CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("My Preferences");
			
			//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		//	WebUtility.accessWebUtility().selectFormButton(null,"Edit");
			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Edit"));
			
			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Flat"));
			//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

			//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		//	WebUtility.accessWebUtility().selectFormButton(null,"Save");
			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Save"));
			
			WebElement pref2 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Flat");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting should be saved properly.", 1, "EQ",
					pref2.isSelected()?1:0, 1);
			/* 4)Now login with planner ,and check that settings of "Default view of Test Plan" is set to "Hierarchial". */
			ArrayList<String> userNew  = new ArrayList<>();
			userNew.add("admin");
			userNew.add("planner");
			userNew.add("user");
			userNew.add("viewer");
			for(String userNameNew : userNew) {
				if(!userNameNew.contains(userName)) {
					Home.accessHome().batonLogout(1);
					Home.accessHome().batonLogin(userNameNew, userNameNew, 1);
					CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
					Browser.getBrowserInstance().delay(5);
					SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("My Preferences");
					//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
					//WebUtility.accessWebUtility().selectFormButton(null,"Edit");
					WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Edit"));
					
					WebElement pref = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Hierarchical");
					TLM.accessTLM().addReport("[UserAccount |  POS_GUI_UGU49 ] : User preference settings should be editable and specific to user..", pref.isSelected());
					
					WebElement pref1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Flat");
					TLM.accessTLM().addReport("[UserAccount |  POS_GUI_UGU49 ] : User preference settings should be editable and specific to user..", !(pref1.isSelected()));
					
				}
			}
			innerMap2.put("Default view of Test Plan", new String[] { "Hierarchical", "RadioButton" });
			Home.accessHome().editUserPreferancesSettings(innerMap2);
		}
		
	}
	
	
	
	/*******************
		 * Clean the State *
		 *******************/
		public final void cleanState() {
			TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
			innerMap2.put("Default view of Test Plan", new String[] { "Hierarchical", "RadioButton" });
			Home.accessHome().editUserPreferancesSettings(innerMap2);
//			
	     }
}
