package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that while registering a content location, name field is also incorporated.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A027");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A027 ..... ", 1);

		// To check for the names of different content locations.
		int flag = 0;
		
		//String[] atr = new String[] {"UNC/CIFS/Samba", "SAN" , "Local" , "FTP" , "S3 Storage" , "Google Storage" , "Azure Storage" , "Interplay" , "AMP" , "Spectrum Server" , "Http Server","OpenStack Swift"};
		
		String[] atr = new String[] {"UNC/CIFS/Samba", "SAN" ,
				"FTP" , "S3 Storage" , "Google Storage" , "Azure Storage" ,  "Http Server", "Dropbox"};
		
		
		ContentLoc.accessContentLoc().gotoContentLocationPage();

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");

		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String st : atr) {
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
			for (WebElement web : List1) {
				if (web.getText().equalsIgnoreCase(st)) {
					WebUtility.accessWebUtility().clickElement(web);
					break;
				}
			}
			for (WebElement elm : ElementParser.accessParser().getListOfElements("td", webelementpop)) {
				if (elm.getText().contains("Name *")) {
					flag++;
					break;
				}
			}
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(), "Back");
		}
		System.out.println("Flag =" +flag);
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A027 ] : Name field successfully found to be incorporated in the registering pop up....... ", 1, "EQ", flag, 8);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A027 ..... ", 1);

	}
}