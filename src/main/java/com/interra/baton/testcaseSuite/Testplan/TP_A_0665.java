package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0665 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a setting as â€œDefault view of Test Planâ€� is added up at My preference.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0665");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public TP_A_0665(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0665.", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Default view of Test Plan", new String[] { "Flat", "RadioButton" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		int flag = 0;
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		try {
			ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
			WebElement sec = sectionparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", sec)) {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					flag = 1;
					break;
				}
			}
		} 
		catch (Exception exe) {
			TLM.accessTLM().addReport("Report|Terstcase]: Flat view validated for testplans with non editable restrictions  ", 1, "EQ",
					flag, 0);
		}
             TLM.accessTLM().addReport("Report|Testcase]: Flat view validated", 1, "EQ", flag, 0);
		// Change it back to default Hierarchical view
		innerMap2.replace("Default view of Test Plan", new String[] { "Hierarchical", "RadioButton" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		flag = 0;
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		try {
			ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
			WebElement sec = sectionparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", sec)) {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					flag = 1;
					break;
				}
			}
		} 
		catch (Exception e) {
			TLM.accessTLM().addReport("Report| Testcase]:" + e.toString(), 1);
		}
		TLM.accessTLM().addReport("Report|Testcase]:Hierarchical view validated ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0665.", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Default view of Test Plan", new String[] { "Hierarchical", "RadioButton" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}

}
