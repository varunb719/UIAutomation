package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0026 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that, a conformance settings 16906 -Un-expected sequence number of CC708 channel packet  is added up in the Baton...");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0026,TP_O_0024");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_O_0026(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0026", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser parser = ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR");
		WebElement wb = parser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getText().equals("Data")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Data.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		wb = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().trim().equals("Closed Caption")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Closed captions.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/* Validate the check */
		int flag = 0;
		parser = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		wb = parser.getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (elem.getText().contains("16906")) {
				System.out.println(elem.getText());
				TLM.accessTLM().addReport("[Report:Testcase]: Conformance check 16906 found", 1);
				for (WebElement elem2 : ElementParser.accessParser().getListOfElements("span", elem)) {
					System.out.println(elem2.getText());

					if (elem2.getText().trim().equals("Unexpected sequence number of CC708 channel packet.")) {
						flag++;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[Report:Testcase]: Conformance check 16906 added up with ccorrect description", 1,
				"EQ", flag, 1);

		/** TP_O_24 starts **/
		parser = ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR");
		wb = parser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getText().equals("Container")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Container.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		wb = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().trim().equals("MXF")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on MXF.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		LinkedHashMap<String, String> checks = new LinkedHashMap<String, String>();
		checks.put("4901", "Frame Layout is not as per specification.");
		checks.put("4902", "Stored F2 offset is not as per specification.");
		checks.put("4903", "Sampled X offset is not as per specification.");
		checks.put("4904", "Sampled Y offset is not as per specification.");
		checks.put("4905", "Display F2 offset is not as per specification.");
		checks.put("4906", "Image Start offset is not as per specification.");
		checks.put("4907", "Padding Bits is not as per specification.");
		checks.put("4908", "Profile and Level is not as per specification.");
		checks.put("4909", "Low Delay is not as per specification.");
		flag = 0;
		parser = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		wb = parser.getElementObj();
		int j = 0;
		Set<String> keys = checks.keySet();
		String[] array = new String[keys.size()];
		for (String s : keys) {
			array[j++] = s;
		}

		int ctr = 0;
	       for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (elem.getText().contains(array[ctr])) {
				TLM.accessTLM().addReport("[Report:Testcase]: Conformance check found" + array[ctr], 1);
				inner: for (WebElement elem2 : ElementParser.accessParser().getListOfElements("span", elem)) {
                         // Check the synopsis
					if (elem2.getText().trim().equals(checks.get(array[ctr]))) {
						TLM.accessTLM().addReport("[Report:Testcase]: Corect synopsis found for" + array[ctr], 1);
						flag++;
						break inner;
					}
				}
				// Check is enabled or not
				for (WebElement elem3 : ElementParser.accessParser().getListOfElements("img", elem)) {
					if (elem3.getAttribute("src").contains("True.png")) {
						flag++;
						TLM.accessTLM().addReport("[Report:Testcase]:Default value enabled found for" + array[ctr], 1);
						break;

					}
				}
				// Check the severity
				if (elem.getText().contains("Serious")) {
					flag++;
					TLM.accessTLM().addReport("[Report| Testcase]: Error found", 1);
				}

				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check" + array[ctr] + "validated", 1, "EQ", flag,
						3);
				flag = 0;
				ctr++;
				if (ctr == keys.size())
					break;
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0026..... ", 1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
