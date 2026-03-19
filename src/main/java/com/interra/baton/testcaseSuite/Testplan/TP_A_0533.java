
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0533 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Baton accepting 0 value for Margin for Action Safe Area.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0533");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0533(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0533", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0533");
		Testplan.accessTestplan().openTestplan("TP_A_0533");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Action Safe Area", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);

		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "more than", "Edit", "25", "Forward",
				1);

		Testplan.accessTestplan().OpenRelatedSettings();

		String[] parameters = { "Top", "0", "Bottom", "0", "Left", "0", "Right", "1" };
		int i = 0;
		Browser.getBrowserInstance().delay(2);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", tablist)) {
//			System.out.println(elem.getText());
//			System.out.println(parameters[i]);
//			if (elem.getText() != null && elem.getText().replace("Percent", "").trim().equals(parameters[i])) {
//				for (WebElement child : ElementParser.accessParser().getListOfDescendantElements(elem)) {
//					System.out.println(child.getTagName());
//					System.out.println(child.getAttribute("value"));
//					if (child.getTagName().equals("input") && child.getAttribute("value").equals("5")) {
//						child.clear();
//						child.sendKeys(parameters[i + 1]);
//						child.click();
//						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Setting value in " + elem.getText()
//								+ " margin as " + parameters[i + 1], 1, "EQ", 1, 1);
//						i = i + 2;
//						break;
//					}
//				}
//			}
//			if (i == 8) {
//				break;
//			}
//		}
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tablist)) {
			if (elem.getText() != null && elem.getText().trim().equals(parameters[i])) {
				String xpath = "//tr//input[@value='5' and @aria-required='true']";
				List<WebElement> xpath1 = Browser.getBrowserInstance().getDriverInstance()
						.findElements(By.xpath(xpath));
				for (WebElement xpath1_elem : xpath1) {
					xpath1_elem.clear();
					xpath1_elem.sendKeys(parameters[i + 1]);
					i = i + 2;
				}
			}
			if (i == 8) {
				break;
			}
		}

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);

		/** Export Required TestPlan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null;
		Vector export = new Vector();
		export.addElement("TP_A_0533");
		try {
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String Report = TaskReport.toString();
		flag = 0;
		System.out.println(Report);
		if (Report.contains("check=\"true\"") && Report.contains("index=\"0\"")
				&& Report.contains("label=\"Action Safe Area\"") && Report.contains("level=\"3\"")
				&& Report.contains("name=\"ActionSafeArea\"") && Report.contains("label=\"Margin\"")
				&& Report.contains("name=\"VideoMargins\"")
				&& Report.contains(
						"restriction=\"{&quot;mode&quot;:&quot;custom&quot;,&quot;value&quot;:{&quot;r&quot;:1,&quot;b&quot;:0,&quot;t&quot;:0,&quot;unit&quot;:&quot;percent&quot;,&quot;l&quot;:0}}\"")
				&& Report.contains("rule=\"==\"")) {
			flag++;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Verify new video quality check Action Safe Area with changed restrictions(0,0,0,1) are shown in XML",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0533 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0533");
	}
}