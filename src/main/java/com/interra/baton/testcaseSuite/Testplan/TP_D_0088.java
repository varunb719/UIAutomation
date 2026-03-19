package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0088 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to sort tags ascending/descending "
				+ "Verify that when user select tags to shown again then it is displayed again in the order selected ");
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0088,TP_D_0087");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0088(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Test case
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0088", 1);
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("PLANNER");
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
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
		/***  Change order of tags to descending  ***/
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("i", Elempop)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").contains("fa fa-sort-alpha-desc") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on descending order icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		Browser.getBrowserInstance().delay(4);
		/***  Validate tags are displayed in descending order   ***/
		WebElement element = null;
		ArrayList<String> tagdesc = new ArrayList<String>();
		List<String> tagname = new ArrayList<String>();
		//		tagname.add("Workflow");
		tagname.add("VFormat");
		tagname.add("Standards");
		tagname.add("Scanning");
		tagname.add("Resolution");
		tagname.add("Frame Rate");
		tagname.add("Format");
		tagname.add("Content Type");
		tagname.add("Container");
		tagname.add("Audio Track");
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
			if (ele.getText().isEmpty() == false) {
				tagdesc.add(ele.getText());
			}
		}
		Boolean res = tagname.equals(tagdesc);
		TLM.accessTLM().addReport("Report|Testcase]: Tags are displayed in order selected", 1, "EQ", res.equals(true) ? 1 : 0, 1);

		/***************** TP_D_87 ***************************************************************************////
		tagdesc.clear();
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		taglist = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***   Select a tag to hide  ***/
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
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
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***   Click on save icon  ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		/***  Check the tag is hidden and others are in order  ***/
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
			if (ele.getText().isEmpty() == false) {
				tagdesc.add(ele.getText());
			}
		}
		tagname.remove("Frame Rate");
		res = tagname.equals(tagdesc);
		TLM.accessTLM().addReport("Report|Testcase]: Tags are displayed in order selected", 1, "EQ", res.equals(true) ? 1 : 0, 1);
		/***   Again show the tag   ***/
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(5);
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
		/***   Select a tag to show  ***/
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
		/***  Click on save icon   ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
//		SuiteUtility.accessSuiteUtility().verifyToastContent("Tags saved successfully");
		Browser.getBrowserInstance().delay(4);
		/***   Check that tag shown is at correct position  ***/
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
			}
		}
		tagdesc.clear();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
			if (ele.getText().isEmpty() == false) {
				tagdesc.add(ele.getText());
			}
		}
		tagname.add(4, "Frame Rate");
		res = tagname.equals(tagdesc);
		TLM.accessTLM().addReport("Report|Testcase]: Tags are displayed in order selected", 1, "EQ",res.equals(true) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0088", 1);
	}
}