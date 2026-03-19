package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0025 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that, a conformance settings1586 -Invalid DIF Block ID found. is added up in the Baton..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0025");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_O_0025(Browser browser) {
		objBrowser = browser;
		;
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
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0025", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser parser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = parser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().equalsIgnoreCase("DV Video")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on DV video check.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int flag = 0;
		parser = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		wb = parser.getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (elem.getText().contains("11586")) {
				TLM.accessTLM().addReport("[Report:Testcase]: Conformance check 11586 found", 1);

				for (WebElement elem2 : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (elem2.getText().trim().equals("Invalid DIF Block ID found.")) {
						flag++;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[Report:Testcase]: Conformance check 11586 added up with ccorrect description", 1,
				"EQ", flag, 1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0025..... ", 1);
	}
}
