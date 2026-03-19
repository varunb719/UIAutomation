package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0550 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that no other user except Admin can change this setting.");
		attributeMap.put("JIRA_ID", "BTN-37869");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0550");
		attributeMap.put("SVN_REVISION","72645");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0550 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0550 ...", 1);

		// To login using user account.
		try {
			Home.accessHome().batonLogout(1);
		}
		catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		
		// Again login Baton with new created user */
		Browser.getBrowserInstance().delay(3);
		
		try {
			Home.accessHome().batonLogin("user", "user", 1);
		}
		catch (Exception e) {
			
			System.out.println("Baton is login state");
		}
		
		 //Trying to go the others tab.
		int flag = 0;
		try {
			Navigator.navigateTo("SETUP");
			Browser.getBrowserInstance().delay(5);
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Others")) {
					flag = 1;
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}
		catch (Exception e) {
		}

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Baton Systems Settings tab successfully not found to be displayed for other than admin ... ",
				1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0550.", 1);
		try {
			Home.accessHome().batonLogout(1);
		}
		catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		
		// Again login Baton with new created user */
		Browser.getBrowserInstance().delay(3);
		
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		}
		catch (Exception e) {
			
			System.out.println("Baton is login state");
		}

	}
}