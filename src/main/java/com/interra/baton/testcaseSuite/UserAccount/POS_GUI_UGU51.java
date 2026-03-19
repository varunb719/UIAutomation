package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU51 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that master toggle bar is working properly.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU51");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU51(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU51.", 1);
		/* 1.Go to user Accounts */

		Navigator.navigateTo("Users");
		/* Click on any User */
		Accounts.accessAccounts().clickOnUserLoginID("user");
		/* Click on Permission */
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		/* Click on edit Button */
		// Black Theme
		//Accounts.accessAccounts().clickOnButton("edit");

    //	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Edit");

		/* Click on Master Toggle Bar */		WebElement mastertoggle = AccountsOR.getDisplayedElement("ClickOnMasterToggleBar");
		int masterToggle = WebUtility.accessWebUtility().clickElement(mastertoggle);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU51] : Clicked on master toggle bar .",
				1, "EQ", masterToggle, 1);
		Browser.getBrowserInstance().delay(4);

		/* Validate Master Toggle Bar is working */
		//List<WebElement> listOfToggleBar = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@aria-labelledby=\"userPermissionContainer_tablist_dijit_layout_ContentPane_0\"]//div[@class='sliderbuttonPerm_sf round']"));
		List<WebElement> listOfToggleBar = AccountsOR.getListOfElements("MasterToggle");
		List<WebElement> listOfDisplayedToggleBar1 = new ArrayList<>() ;
		for(WebElement elem1 :listOfToggleBar)
		{
				listOfDisplayedToggleBar1.add(elem1);
			
		}
		
		int elemsize = listOfDisplayedToggleBar1.size();
		int count = 0;
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : listOfToggleBar) {
			String color = elem.getCssValue("border-color");

			String[] numbers = color.replace("rgb(", "").replace(")", "").split(",");
			int r = Integer.parseInt(numbers[0].trim());
			int g = Integer.parseInt(numbers[1].trim());
			int b = Integer.parseInt(numbers[2].trim());
			String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);

			if (hex.equalsIgnoreCase("#CD5C5C")) {
				count++;
			}
		}
		
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU51] : All Toggle bar colour is red.", 1,
				"EQ",elemsize == count ? 1:0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU51 ..... ",
				1);

	}
}
