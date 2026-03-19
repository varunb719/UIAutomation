package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_D_0100 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that able to import tagged testplans in zip files ");
		attributeMap.put("JIRA_ID", "BTN-26075");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0100");
		attributeMap.put("SVN_REVISION", "230016");
	}

	public TP_D_0100(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_D_0100", 1);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Testplan" + File.separator + "TP_D_0100.zip";
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		// Import testplan
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").contains("uploadedFiles")) {
				Elem.sendKeys(FilePath);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		// Enable checkbox for import tag
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Import and apply tags to Test Plan(s).",
				"CheckBox", "ON", "Forward");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem.getAttribute("value") && null != elem.getAttribute("name")
					&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")) {
				TLM.accessTLM().addReport("Clicked on import button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(10);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try {
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "closeButtonNode");
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:" + e.getMessage(), 1, "EQ", 0, 1);

		}
		int flag = 0;
		Browser.getBrowserInstance().delay(4);
		// Validate that testplan is imported with tag
		try {
			String tooltip = Testplan.accessTestplan().hoveroverTag("TP_D_100");
			if (tooltip.contains("MusicAudio"))
				flag++;
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:" + e.toString(), 1, "EQ", 0, 1);
		}
		TLM.accessTLM().addReport("Report|Testcase]: Testplan is imported with tag", 1, "EQ", flag, 1);

		flag = 0;
		try {
			String tooltip = Testplan.accessTestplan().hoveroverTag("TP_D_0100");
			if (tooltip.contains("720x608"))
				flag++;
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:" + e.toString(), 1, "EQ", 0, 1);
		}
		TLM.accessTLM().addReport("Report|Testcase]: Testplan is imported with tag", 1, "EQ", flag, 1);
	}

	/*******************
		 * Clean the State *
		 *******************/
		public final void cleanState() {
			this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0100", 1);
			Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0100");
			Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_100");
	}
}
