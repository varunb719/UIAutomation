package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0085 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to hide and show multiple tags in a single go.");
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0085");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0085(Browser browser) {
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
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0085", 1);
		Navigator.navigateTo("PLANNER");
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title") != null && elem.getAttribute("title").contains("Manage Tags")) 
			{
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int count=0;
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/***  Select  tags to hide   ***/
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if(elename.getAttribute("role") != null && elename.getAttribute("role").equals("treeitem"))
				if (elename.getText().trim().equals("Frame Rate") || elename.getText().trim().equals("Resolution") ) {
					elename.click();
					count++;
					Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
//					for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop))
					for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
						if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
							TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
							break;
						}
					}
				}
			if(count==2) {
				break;
			}
		}
		/***   Click on save icon   ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes saved successfully");

		/***   Validate the tag is hidden  ***/
		int flag = 0;
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleinner.getText().equals("Frame Rate") || eleinner.getText().equals("Resolution")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Hidden tag is not displayed on tag management bar", 1, "EQ", flag,	0);
		/**** Validate tag is hidden from add/Remove tag page  ***/
		flag = 0;
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", Elempop)) {
			if (eleminner.getText().equals("Frame Rate")  || eleminner.getText().equals("Resolution")) {
				flag++;
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		TLM.accessTLM().addReport("Report|Testcase]: Hidden tag is not displayed on Add/Remove tags", 1, "EQ", flag, 0);

		/*** Check user is able to show multiple tags    ***/
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		count = 0;
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/***    Select  tags to show   ***/
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().contains("Resolution")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag "+elename.getText(), 1, "EQ",WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
					if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) {
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
						count++;
						Browser.getBrowserInstance().delay(5);
						break;					
					}
				}
			}
		}
//		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/***    Select  tags to show   ***/
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().contains("Frame Rate")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag "+elename.getText(), 1, "EQ",WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
					if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) {
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
						count++;
						Browser.getBrowserInstance().delay(5);
						break;					
					}
				}
			}
		}
		count=0;
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes saved successfully");
		/*** Validate the tag is visible on tag management bar  ***/
		flag = 0;
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleinner.getText().equals("Frame Rate") || eleinner.getText().equals("Resolution") ) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Tag displayed "+eleinner.getText(), 1);
				if(flag==2) {
					break;
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]:  tags are  displayed on tag management bar", 1, "EQ", flag, 2);
		/*** Validate tag is visible from add/Remove tag page  ***/
		flag = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", Elempop)) {
			if (eleminner.getText().contains("Frame Rate") || eleminner.getText().contains("Resolution")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Tag displayed"+eleminner.getText(), 1);
				if(flag==2) {
					break;
				}
			}	
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		TLM.accessTLM().addReport("Report|Testcase]:  tags are  displayed on Add/Remove tags", 1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0085", 1);
	}
}