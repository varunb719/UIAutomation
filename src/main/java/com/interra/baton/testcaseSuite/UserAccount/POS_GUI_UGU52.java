package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU52 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"check that even if master toggle bar is red or green then any selected section can be changed.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU52");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU52(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU52.", 1);
		/* 1.Go to user Accounts */

		Navigator.navigateTo("Accounts");
		/* Click on any User */
		Accounts.accessAccounts().clickOnUserLoginID("viewer");
		/* Click on Permission */
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Content Locations");
		
	    /* Click on edit Button */
    	//Accounts.accessAccounts().clickOnButton("edit");
		Browser.getBrowserInstance().delay(3);
    	WebUtility.accessWebUtility().selectFormButton(null, "Edit");
    	Browser.getBrowserInstance().delay(3);
		/* Click on Master Toggle Bar */
		WebElement mastertoggle = AccountsOR.getDisplayedElement("ClickOnMasterToggleBar");
		Browser.getBrowserInstance().delay(3);
		int masterToggle = WebUtility.accessWebUtility().clickElement(mastertoggle);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU50] : master toggle bar is working properly.",
				1, "EQ", masterToggle, 1);
		Browser.getBrowserInstance().delay(3);
		WebElement singletoggle = AccountsOR.getDisplayedElement("SingleToggleBar");
		int ret = WebUtility.accessWebUtility().clickElement(singletoggle);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU52] :  Toggle for single content location turned green.", 1, "EQ",
				ret, 1);
		/* Validation of single Toggle Bar */
		Browser.getBrowserInstance().delay(5);
		String color = singletoggle.getCssValue("border-color");

		String[] numbers = color.replace("rgb(", "").replace(")", "").split(",");
		int r = Integer.parseInt(numbers[0].trim());
		int g = Integer.parseInt(numbers[1].trim());
		int b = Integer.parseInt(numbers[2].trim());
		String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);

		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU52] : Toggle bar colour is turned green.", 1,
				"EQ", (hex.equalsIgnoreCase("#377839") || hex.equalsIgnoreCase("#4CAF50")) ? 1:0, 1);
        
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU52 ..... ",
				1);

	}
}
