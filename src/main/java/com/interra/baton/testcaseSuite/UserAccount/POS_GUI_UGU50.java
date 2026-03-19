package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU50 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that toggle bars is workling properly on all the tabs like: Test Plans, Content Locations, Watch Folders, Smart Folders, rfeport Templates, Email Templates and advanced permissions");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU50");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU50(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU50.", 1);
		/* 1.Go to user Accounts */
		/*"Pre-requisites:Few smart folders should be registered

		1. Navigate to “Setup --> Accounts --> Users”.
		2. Click on any user say planner and then click on permissions icon.
		3. Check that for all the tabs, initially the toggle bar is greyed out.
		4. Make some changes say disable all the smart folders.
		5. Now login with the above user and check that permissions are working properly."
		*/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		Navigator.navigateTo("Users");
		/* Click on any User */
		Accounts.accessAccounts().clickOnUserLoginID("planner");
		/* Click on Permission */
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Smart Folders");
		WebElement mastertoggle = AccountsOR.getDisplayedElement("ClickOnMasterToggleBar");
		Browser.getBrowserInstance().delay(5);
		String color1 = mastertoggle.getCssValue("border-color");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU50] : Check that for all the tabs, initially the toggle bar is greyed out.",
				1, "EQ", color1.contains("rgb(128, 128, 128)")? 1:0, 1);
		
		
	    /* Click on edit Button */
		// Black Theme Change
    	//Accounts.accessAccounts().clickOnButton("edit");
//    	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement mastertoggle1 = AccountsOR.getDisplayedElement("ClickOnMasterToggleBar");
		int masterToggle1 = WebUtility.accessWebUtility().clickElement(mastertoggle1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU50] : master toggle bar is working properly.",
				1, "EQ", masterToggle1, 1);
		
		WebElement singletoggle = AccountsOR.getDisplayedElement("SingleToggleBar");
		int ret = WebUtility.accessWebUtility().clickElement(singletoggle);
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU50] :  Toggle for single content location turned green.", 1, "EQ",
				ret, 1);
		/* Validation of single Toggle Bar */
		Browser.getBrowserInstance().delay(5);
		String color = singletoggle.getCssValue("border-color");

		String[] numbers = color.replace("rgb(", "").replace(")", "").split(",");
		int r = Integer.parseInt(numbers[0].trim());
		int g = Integer.parseInt(numbers[1].trim());
		int b = Integer.parseInt(numbers[2].trim());
		String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);

		//TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU50] : check that user is able to change the toggle bar from green to red and vice versa..", 1,
			//	"EQ", hex.equalsIgnoreCase("#4CAF50") ? 1:0, 1);
		
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU50] : check that user is able to change the toggle bar from green to red and vice versa..", 1,
				"EQ", (hex.equalsIgnoreCase("#377839") || hex.equalsIgnoreCase("#4CAF50") )? 1:0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU50 ..... ",
				1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

	}
}
