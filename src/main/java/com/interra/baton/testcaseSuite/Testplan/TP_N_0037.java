package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user created word list if deleted cannot be restored");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0037");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_N_0037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	 
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_N_0037", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		// Click add button
		WebElement wbObj = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();

//		for (WebElement e : ElementParser.accessParser().getListOfElements("div", wbObj)) {
//			if (e.getText() != null && e.getText().equals("Add")) {
//				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] Add button clicked",1,"EQ",
//						                   WebUtility.accessWebUtility().clickElement(e) == 1 ? 1: 0,1);
//				break;
//			}
//		}
		
		WebUtility.accessWebUtility().selectFormButton(null, "Add");
		// Fill details on popup
		WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", popupelem)) {
			if (e.getAttribute("name") != null && e.getAttribute("name").equals("name")) {
			WebUtility.accessWebUtility().setElementText(e, "abc");
				break;
			}
		}
		//Click Add button
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("a", popupelem)) {
			if (e3.getText().equals("Add")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Add button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}
		//Delete the wordlist
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "abc", "CheckBox", "ON", "Backward");
		// Click delete button
		wbj = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("div", wbj)) {
			if (e.getText() != null && e.getText().equals("Delete")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Delete button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Confirm on popup
		WebElement del = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", del)) {
			if (e.getAttribute("value") != null && e.getAttribute("value").equals("OK")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Confirm deletion.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);

				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		// Restore
		WebElement el = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
//		for (WebElement e : ElementParser.accessParser().getListOfElements("div", el)) {
//			if (e.getText() != null && e.getText().equals("Restore")) {
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on restore button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//
//				break;
//
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Restore");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to find any deleted default word list to restore.");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_N_0037..... ", 1);
	}
}
