package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU63 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Now Support to add Multiple search bases has been added in User section and group section also"
				+ "Verify that option Assign Viewer role as default role has been added to assign default role to a ldap user.");
		attributeMap.put("JIRA_ID", "BTN-37009");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU63, POS_GUI_LUGU64, POS_GUI_LUGU65");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU63(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU63.", 1);

		/**** Go to LDAP server page ****/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		data.put("Login Attribute", "sAMAccountName");
//		data.put("Role Attribute", "title");
		
		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Check LDAP User and Group Search Base ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		
		List<WebElement> useraddicon = AccountsOR.getListOfElements("USERADDICON");
		
		List<WebElement> groupaddicon = AccountsOR.getListOfElements("GROUPADDICON");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : OPtion to add multiple search base should be present for User search base.", 1, "EQ",
				useraddicon.size(), 1);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : OPtion to add multiple search base should be present for Group search base.", 1, "EQ",
				groupaddicon.size(), 1);
		
		/**** POS_GUI_LUGU64 starts here ****/
		/**** Go to LDAP Authorization settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		
//		/**** Check for Setting "Assign Viewer role as default role" ****/
//		WebElement element = AccountsOR.getElement("VIEWERROLESLIDDERBUTTON");
//		String color = element.getCssValue("background-color");
//
//		String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
//		int r = Integer.parseInt(numbers[0].trim());
//		int g = Integer.parseInt(numbers[1].trim());
//		int b = Integer.parseInt(numbers[2].trim());
//		String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
		WebElement element =  SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Assign Viewer role as default role");

		if (element.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting is present and by Default it should be enabled.", 1, "EQ",
					1, 1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting is present and by Default it should be enabled.", 1, "EQ",
					0, 1);
		}
		
		/**** POS_GUI_LUGU64 ends here ****/
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU63", 1);
		
		Accounts.accessAccounts().gotoLDAPServerPage();

		Browser.getBrowserInstance().delay(1);

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
