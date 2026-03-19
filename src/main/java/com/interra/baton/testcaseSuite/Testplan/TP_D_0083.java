package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0083 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is able to Hide Tags from planner and only tags which are not hidden are shown."
						+ "Verify that user is able to show Tags again on planner>"	);
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0083,TP_D_0084");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0083(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0083", 1);
		
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement taglist = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to hide
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Frame Rate")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag Frame Rate", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
//		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop)) {
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			System.out.println(ele_icon.isEnabled());
			System.out.println(ele_icon.getAttribute("title"));
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
			else {
				System.out.println("ELSE************************");
			}
		}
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

		// Validate the tag is hidden
		int flag = 0;
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleinner.getText().equals("Frame Rate") && eleinner.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Hidden tag is not displayed on tag management bar", 1, "EQ", flag,
				0);

		// Validate tag is hidden from add/Remove tag page
		flag = 0;
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", Elempop)) {
			if (eleminner.getText().equals("Frame Rate")) {
				flag++;
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		TLM.accessTLM().addReport("Report|Testcase]: Hidden tag is not displayed on Add/Remove tags", 1, "EQ", flag, 0);
		flag=0;
	
		/******************************************* TP_D_0084 **********************************************************/
        Testplan.accessTestplan().gotoTestplanPage();
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		taglist = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to show
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Frame Rate")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag Frame Rate", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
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

		// Validate the tag is visible on tag management bar
		flag = 0;
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleinner.getText().equals("Frame Rate") && eleinner.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]:  tag is displayed on tag management bar", 1, "EQ", flag, 1);

		// Validate tag is visible from add/Remove tag page
		flag = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", Elempop)) {
			System.out.println(eleminner.getText());
			if (eleminner.getText().trim().equals("Frame Rate")) {
				flag++;
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		TLM.accessTLM().addReport("Report|Testcase]:  tag is  displayed on Add/Remove tags", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0083", 1);

	}
}
