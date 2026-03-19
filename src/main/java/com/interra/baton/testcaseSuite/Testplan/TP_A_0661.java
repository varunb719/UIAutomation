package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0661 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to select one relative settings at a time.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0661");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0661(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0661", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_0661");
		Testplan.accessTestplan().openTestplan("TP_A_0661");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");

		// Select check for SeqHdr and SeqExtn feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("SeqHdr and SeqExtn", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		int flag = 0;
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		// Open related settings
		Testplan.accessTestplan().OpenRelatedSettings();

		// Select I Frame in related settings
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", tablist)) {
			if (eleminner.getText().equals("All Frames")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Clicked on All frames", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement wb = elementparser1.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (ele.getText().trim().equals("I Frames")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcase ] : Click on I frames ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele), 1);
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(4);
		// Validate settings have been saved
		WebUtility.accessWebUtility().refreshBrowser();
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");
		Testplan.accessTestplan().ClickOnTestPlanCheck("SeqHdr and SeqExtn");
		Testplan.accessTestplan().OpenRelatedSettings();

		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for (WebElement inner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (inner.getAttribute("class") != null && inner.getAttribute("class").equals("dijitTitlePaneContentInner")
					&& inner.getText().contains("I Frames")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report| Testcase]: Related settings saved as I Frames successfully", 1, "EQ", flag,
				1);

		// Change it back to All frames
		flag = 0;
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleminner.getText().equals("I Frames")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Clicked on I  frames", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = elementparser1.getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (eleminner.getText().trim().equals("All Frames")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcase ] : Click on All frames ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner), 1);
			}
		}

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(4);
		// Validate settings have been saved
		WebUtility.accessWebUtility().refreshBrowser();

		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");
		Testplan.accessTestplan().ClickOnTestPlanCheck("SeqHdr and SeqExtn");
		Testplan.accessTestplan().OpenRelatedSettings();

		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for (WebElement inner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (inner.getAttribute("class") != null && inner.getAttribute("class").equals("dijitTitlePaneContentInner")
					&& inner.getText().contains("All Frames")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report| Testcase]: Related settings saved as All Frames successfully", 1, "EQ", flag,
				1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0661", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0661");
	}
}
