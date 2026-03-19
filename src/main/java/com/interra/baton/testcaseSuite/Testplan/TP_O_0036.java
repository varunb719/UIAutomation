package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0036 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Check is visible in test plan setting conformance checks  (Check ID : 4043) and user is able to inherit or override this check from  test plan settings.>"
						+ "Verify that Check is visible in test plan setting conformance checks (Check ID-13658) and user is able to inherit or override this check from  test plan settings."
						+ "Verify that Check is visible in test plan setting conformance checks  (Check ID : 4041 and 4042) and user is able to inherit or override this check from  test plan settings");
		attributeMap.put("JIRA_ID", "BTN-28670 + BTN-28542 + BTN-29378");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0036,TP_O_0040,TP_O_0044");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_O_0036(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0036", 1);
      	int ctr = 0;
      	Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		String[] testplan = { "Material eXchange Format (MXF) Test Plan", "MPEG-2 Program Test Plan","Material eXchange Format (MXF) Test Plan" };
		String text[] = { "4043: Edit Unit count and Container Duration mismatch error.",
				"13658: ATSC A/53 user data and SCTE 20 user data are not interleaved in correct order.",
				"4041: Inconsistent Slice Count value in Index Table segments." };
		String format[] = { "MXF", "MPEG2 Video", "MXF" };
		for (ctr = 0; ctr <= 2; ctr++) {
			func(testplan[ctr], format[ctr], text[ctr]);
		}
	}

	void func(String testplan, String format, String text) {
		int flag = 0;
		Testplan.accessTestplan().testplanSettingsSection(testplan, "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Conformance Checks settings");
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Conformance Checks", "CheckBox", "ON", "Forward");
          //Change option to custom
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (eleinner.getAttribute("type") != null && eleinner.getAttribute("value") != null
					&& eleinner.getAttribute("type").equals("radio")
					&& eleinner.getAttribute("value").equals("custom")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on custom option", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Select format
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outter : for (WebElement element : ElementParser.accessParser().getListOfElements("select", elem)) {
			if (element.getAttribute("name") != null && element.getAttribute("name").equals("format") && element.isEnabled()) {
				for(WebElement option : ElementParser.accessParser().getListOfElements("Option", element)){
					if(option.getText().equals(format)){
						TLM.accessTLM().addReport("Report|Testcase}: Clicked on selected option", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(option) == 1 ? 1 : 0, 1);
						break outter;
					}
				}
			}
		}
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement element : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (element.getAttribute("data-dojo-attach-point") != null
					&& element.getAttribute("data-dojo-attach-point").equals("_buttonNode")
					&& element.getAttribute("class") != null && element.getAttribute("class") != null
					&& element.getAttribute("class").equals(
							"dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton dijitArrowButtonContainer")) {
				TLM.accessTLM().addReport("Report|Testcase]:Click on dropdown of checks:", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		elem = ElementParser.accessParser().processElementAsForm("CHECK_LIST").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (eleinner.getText().trim().equals(text)) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report| Testcase]: Check" + text + "is present", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0036", 1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
