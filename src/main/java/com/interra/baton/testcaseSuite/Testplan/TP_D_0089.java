package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0089 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Filtering Criteria is working when any is applied ."
				+ "Verify that Filtering Criteria is working when and is applied ");
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0089,TP_D_0090");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0089(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0089", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0089");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0090");
		Testplan.accessTestplan().gotoTestplanPage();
	
		// Apply tags to testplans
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0089", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format", "Add");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					SuiteUtility.accessSuiteUtility().verifyToastContent("Tags applied Successfully"), 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0090", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		taglist.clear();
		taglist.put("Frame Rate", "Add");
		Testplan.accessTestplan().editTags(taglist);
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);

		// Goto change the tag preferences
		for (int ctr = 0; ctr < 2; ctr++) {
			String res = null;
			Browser.getBrowserInstance().delay(4);
			WebElement element = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", element)) {
				if (elem.getAttribute("title").equals("Manage Tags")) {

					TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) {
				if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement ele : ElementParser.accessParser().getListOfElements("span", Elempop)) {
				if (ele.getAttribute("id") != null && ele.getAttribute("id").equals("on")) {
					TLM.accessTLM().addReport("Report|Testcase]: Found the filter options ", 1);

					// Change the tag preference
					res = func(ele);
					break;
				}
			}
			TLM.accessTLM().addReport("Report|Testcase]: Value obtained is:" + res, 1);
			// Click on save icon
			for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
				if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
					TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					break;
				}
			}
			try {
				String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
				TLM.accessTLM().addReport("Report|Testcase]: Saved the changes", 1, "EQ",
						message.contains("Changes saved successfully") ? 1 : 0, 1);
			} catch (Exception e) {
				TLM.accessTLM().addReport("Report|Testcase]:Saved the changes" + e.getMessage(), 1, "EQ", 0, 1);
			}
			Browser.getBrowserInstance().delay(4);
			HashMap<String, ArrayList<String>> tagsToselect = new HashMap<String, ArrayList<String>>();
			ArrayList<String> subtags = new ArrayList<String>();
			tagsToselect.put("Format", subtags);
			tagsToselect.put("Frame Rate", subtags);
			// Validate the testplans are displayes according to filter logic set
			Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 0);

			wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
			for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
				if (eleminner.getText().isEmpty() == false) {
					subtags.add(eleminner.getText());
				}
			}
			//TP_D_0090
			if (res.contains("All")) {
				TLM.accessTLM().addReport("Report|Testcase]: Condition for all filter validated", 1, "EQ",
						subtags.size() == 0 ? 1 : 0, 1);
			}
			// TP_D_0089
			else if (res.contains("Any")) {
				TLM.accessTLM().addReport("Report|Testcase]: Condition for Any filter validated", 1, "EQ",
						subtags.size() == 2 ? 1 : 0, 1);
			}
			subtags.clear();
			WebUtility.accessWebUtility().refreshBrowser();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0089", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0089");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0090");

	}

	String func(WebElement ele) {
		String value = null;
		JavascriptExecutor exe = (JavascriptExecutor) objBrowser.getDriverInstance();
		try {
			TLM.accessTLM().addReport("Report|Testcase]: Clicked on filter options", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
			value = exe	.executeScript("return window.getComputedStyle(arguments[0], ':after').getPropertyValue('content');", ele).toString();
			if (value.equals("none"))
				value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();

		} catch (Exception ex) {
			value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();
		}

		return value;
	}
}
