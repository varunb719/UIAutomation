package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A034 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Name filed is auto-filled upon registration of all content locations");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A034");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A034 ..... ", 1);

		ContentLoc.accessContentLoc().gotoContentLocationPage();
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement web : List1) {
//			if (web.getText().equalsIgnoreCase("Local")) {
			if (web.getText().equalsIgnoreCase("SAN")) {
				WebUtility.accessWebUtility().clickElement(web);
				break;
			}
		}
		
		//To click on the Back button.
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(),"Back");
		
		//TO try to register wrong content location.
		List1 = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement web : List1) {
			if (web.getText().equalsIgnoreCase("UNC/CIFS/Samba")) {
				WebUtility.accessWebUtility().clickElement(web);
				break;
			}
		}
		
		String text = null;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("tr", webelementpop)){
			if(elm.getText().contains("Name")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)){
					if(null != elem.getAttribute("value") && elem.getAttribute("value").contains("UNC")){
						text = elem.getAttribute("value");
					}
				}
			}
		}
	
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A034 ] : Name field successfully found to be auto filled in the registration popup ....... ", 1, "EQ",(text.contains("UNC")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A034 ..... ", 1);
	}
}