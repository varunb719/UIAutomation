package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0133 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the button is not displayed when user is logged through in built 'user' account");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0133, POS_GUI_S0134, POS_GUI_S0135");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0133(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0133 ...",
				1);
		
		String string[] = new String[]{"planner", "user"};
		
		for(String str : string){

		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin(str, str, 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}

		int flag = 0;
		NetworkServices.accessNetworkSer().selectoptionfromDropDown("Setup/NetworkServices/MailServer");
		Browser.getBrowserInstance().delay(5);
		
		WebElement form = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", form)){
			if(elm.isDisplayed() && elm.getText().contains("Clear E-Mail Queue")){
				flag = 1;
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | TestCase ] :  Clear E-Mail Queue button successfully not found for the "+ str + "....login ....", 1, "EQ", flag, 0);
		
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0133", 1);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}

		Browser.getBrowserInstance().delay(3);

		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
	}
}