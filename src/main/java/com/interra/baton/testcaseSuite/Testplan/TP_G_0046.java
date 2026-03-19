package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0046 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that a new test plan with only the REDCODE format can be created>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0046");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_G_0046(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0046", 1);
		// Create the testplan
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch_G0046");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("REDCODE");
		ElementeryFormats.put("Containers", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		int flag = 0;
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().testplanSettingsSection("TestPlanFromScratch_G0046", "Supported Formats", 0);
		// Validate the redcode format is selected
		WebElement wb = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (elem.getText().contains("REDCODE")) {
				for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", elem)) {
					if (elem1.getAttribute("type") != null && elem1.getAttribute("type").equals("checkbox")
							&& elem1.getAttribute("checked") != null && elem1.getAttribute("checked").equals("true")) {
						flag = 1;
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("Report| Testcase]: Format Redcode is selected under Container section", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0046", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch_G0046");
	}
}