package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0626 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the widget for frame rate check in section criteria. User should be able to add frame rate section on clicking + icon.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0626");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0626(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0626.", 1);
		/** Copy TestPlan */
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0626");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_A_0626");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Browser.getBrowserInstance().setAPIStepMark(1);
		/** create criteria. **/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		Testplan.accessTestplan().createNewCriteria("Video Description", data);

//		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING");
//		WebElement elem = eleparser.getElementObj();
		WebElement el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		outer: for (WebElement e : ElementParser.accessParser().getListOfElements("tr", el)) {
			if (e.getText().trim().contains("Frame rate")) {
				// Validate user can select value from dropdown
				try {
					loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", e)) {
						if (eleminner.getAttribute("data-dojo-attach-point") != null
								&& eleminner.getAttribute("data-dojo-attach-point").equals("_buttonNode")) {
							TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown icon", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
							try{
								eleminner.click();
							}catch(Exception exe){

							}

							WebElement ele = ElementParser.accessParser().processElementAsForm("CHECK_LIST")
									.getElementObj();
							for (WebElement ele3 : ElementParser.accessParser().getListOfElements("div", ele)) {
								if (ele3.getText().trim().equals("12 FPS")) {
									TLM.accessTLM().addReport("Report|Testcase]: Selected value", 1, "EQ",
											WebUtility.accessWebUtility().clickElement(ele3) == 1 ? 1 : 0, 1);
									break loop;

								}
							}
						}
					}
				} catch (Exception exe) {
					TLM.accessTLM().addReport("Report|Testcase]:" + exe.toString(), 1);
				}
				// Validate user can enter a value
				for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", e)) {
					if (eleminner.getAttribute("name") != null && eleminner.getAttribute("name").trim().equals("value")
							&& eleminner.getAttribute("role") != null
							&& eleminner.getAttribute("role").equals("textbox")) {
						int res = WebUtility.accessWebUtility().setElementText(eleminner, "45");
						TLM.accessTLM().addReport("Report|Testcase]: User can enter a value", 1, "EQ", res, 1);
						break;
					}
				}

				// Click on add icon
				for (WebElement span : ElementParser.accessParser().getListOfElements("span", e)) {
					if (span.getAttribute("class") != null
							&& span.getAttribute("class").equals("dijitReset dijitInline dijitButtonNode")) {
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(span) == 1 ? 1 : 0, 1);
						break outer;
					}
				}

			}
		}

		// Validate new restriction added
		int count3 = 0;
//		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING").getElementObj();
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		outer: for (WebElement tr : ElementParser.accessParser().getListOfElements("tr", el)) {
			if (tr.getText().trim().contains("Frame rate")) {
				for (WebElement input : ElementParser.accessParser().getListOfElements("input", tr)) {
					if (input.getAttribute("role") != null && input.getAttribute("role").equals("textbox")) {
						count3++;
					}
				}
				TLM.accessTLM().addReport("Report|Testcase]: New restriction added", 1, "EQ", count3, 2);

				// Click on remove icon
				for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", tr)) {
					if (ele_icon.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon")
							&& ele_icon.getAttribute("class") != null) {
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on remove icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		// Validate restriction is removed
		count3 = 0;
//		ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING").getElementObj();
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement tr : ElementParser.accessParser().getListOfElements("tr", el)) {
			if (tr.getText().trim().contains("Frame rate")) {
				for (WebElement input : ElementParser.accessParser().getListOfElements("input", tr)) {
					if (input.getAttribute("role") != null && input.getAttribute("role").equals("textbox")) {
						count3++;
					}
				}
				TLM.accessTLM().addReport("Report|Testcase]: restriction deleted", 1, "EQ", count3, 1);
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0626.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0626");
	}

}
