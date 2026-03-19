package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0109 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that hide/unhide is working fine for new added tag ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0109");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0109(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	ArrayList<String> tagname = new ArrayList<String>();

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0109", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("tag1", "for audio");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement tagbar = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tagbar)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to hide
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("tag1")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag tag1", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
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
		Browser.getBrowserInstance().delay(6);
		int flag = 0;
		// Validate tag1 is not displayed on tagbar
		tagbar = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", tagbar)) {
			if (eleinner.getText().equals("tag1") && eleinner.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Tag hidden successfully", 1, "EQ", flag, 0);

		

		// Click on manage tag and make tag visible
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tagbar)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to show
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("tag1")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag tag1", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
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
		Browser.getBrowserInstance().delay(6);
		// Validate tag is visible
		flag = 0;
		tagbar = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", tagbar)) {
			if (eleinner.getText().equals("tag1") && eleinner.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Tag is visible successfully", 1, "EQ", flag, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0109", 1);
		tagname.add("tag1");
		Testplan.accessTestplan().deleteTag(tagname);
	}
	
}

