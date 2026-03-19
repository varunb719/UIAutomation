package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0067 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a planner or user will be able to select multiple test plans and remove the tags from all of them.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0067,TP_D_0068");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");

	}

	public TP_D_0067(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0067", 1);
		
		// Login as planner
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		
		// Select testplans to apply tag to
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "AllFormatTestPlan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		
		// Click add/remove
		wbj = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("button", wbj)) {
			if (e.getText().contains("Add/ Remove Tags")) {
				TLM.accessTLM().addReport("Clicking done on add/remove tags.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Add resolution tags
		WebElement elePop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", elePop)) {
			if (elem.getText().trim().equals("Resolution")) {
				TLM.accessTLM().addReport("Clicking done on Resolution tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		int flag = 0;
		WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (el.getText().trim().equals("720x480") || el.getText().trim().equals("4096x2160")) {
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("addIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						flag++;
						break;
					}

				}
			}
			if (flag == 2) {
				break;
			}
		}
		// Click apply
		wbj = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (e3.getAttribute("value") != null && e3.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/*** Validate the tags ***/
		Browser.getBrowserInstance().delay(3);
		int flag1 = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
			if (elename.getText().trim().contains("AllFormatTestPlan")) {
				for (WebElement eleid : ElementParser.accessParser().getListOfElements("span", elename)) {
					if (eleid.getAttribute("class").contains("tagimg")) {
						Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
						actions.moveToElement(eleid).perform();
						Browser.getBrowserInstance().delay(3);
						String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
						if(tooltip.contains("4096x2160"))
								{
							flag1=1;
							break outer;
								}
						
					}
				}

			}
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ",flag1, 1);

		/*********** Remove a tag */////
		flag = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "AllFormatTestPlan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		// Click add/remove
		wbj = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for (WebElement eleTag : ElementParser.accessParser().getListOfElements("button", wbj)) {
			if (eleTag.getText().contains("Add/ Remove Tags")) {
				TLM.accessTLM().addReport("Clicking done on add/remove tags.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleTag) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elePop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", elePop)) {
			if (elem.getText().trim().equals("Resolution")) {
				TLM.accessTLM().addReport("Clicking done on Resolution tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer2: for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (el.getText().trim().equals("720x480") || el.getText().trim().equals("4096x2160")) {
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("removeIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						flag++;
						break;
					}

				}
			}
			if (flag == 2) {
				break outer2;
			}
		}
		// Click apply
		wbj = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (e3.getAttribute("value") != null && e3.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}

		/**** Validate removal of tags */////
		Browser.getBrowserInstance().delay(3);
		int flag3 = 1;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
	       for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
			if (elename.getText().trim().contains("MP4 Test Plan") || elename.getText().trim().equals("AllFormatTestPlan")) {
				for (WebElement eleid : ElementParser.accessParser().getListOfElements("span", elename)) {
					if (eleid.getAttribute("class").contains("tagimg")) {
						flag3 = 0;
					}
				}
				TLM.accessTLM().addReport("Removal successful from."+ elename.getText(), 1, "EQ", flag3, 1);
			}
			flag3=1;
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0067", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);

	}
}
