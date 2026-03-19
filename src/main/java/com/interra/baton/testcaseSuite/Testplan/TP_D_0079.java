package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;
import java.io.File;
import java.util.ArrayList;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0079 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the details for the tag created by a user are visible for every Baton user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0079");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0079(Browser browser) {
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
	ArrayList<String> tagname = new ArrayList<String>();

	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0079", 1);
		// Create tag to add
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		tagname.add("testtag");
		tagdetail.put("testtag", "for video");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		WebElement wbobj = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wbobj)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/*** Validate the tag is visible **/
		flag = 0;
		wbobj = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", wbobj)) {
			if (elename.getText().trim().equals("testtag")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(3);
				String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
				if (tooltip.contains("for video")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0079", 1);
		Testplan.accessTestplan().deleteTag(tagname);
	}
}
