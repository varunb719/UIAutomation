package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;

public class TP_A_0613 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can set multiple restrictions for check chunk");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0613");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0613(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0613 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Audio Test Plan", "TP_A_0613");
		Testplan.accessTestplan().openTestplan("TP_A_0613");
		// Enable log and check for chunks feature
		Testplan.accessTestplan().selectTestplanSection("BWF Audio");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Chunks", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);

		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();

		// Click on + icon to add more restrictions
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
			if (elem.getAttribute("data-dojo-attach-point") != null
					&& elem.getAttribute("data-dojo-attach-point").equals("iconNode")
					&& elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		// Enter the values
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		int index = 0;
		ArrayList<WebElement> elements = new ArrayList<WebElement>();
		ArrayList<String> feature = new ArrayList<String>();
		feature.add("JUNK");
		feature.add("Not Present");
		feature.add("mext");
		feature.add("Present");
		feature.add("qlty");
		feature.add("Not Present");
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitButtonText")
					&& eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("containerNode,textDirNode")) {
				elements.add(eleminner);
			}
		}
		elements.remove(0);
		for (WebElement elem : elements) {
			try {

				WebUtility.accessWebUtility().clickElement(elem);
				setvalue(feature.get(index));
			} catch (Exception ex) {
				TLM.accessTLM().addReport("Report|Testcase]:" + ex.toString(), 1);
			}
			index++;

		}
		// Validate settings are saved
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved successfully", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		ArrayList<String> values = new ArrayList<String>();

		WebUtility.accessWebUtility().refreshBrowser();
		Testplan.accessTestplan().selectTestplanSection("BWF Audio");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Chunks");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span",tablist))
		{
			if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("option"))
			{
				values.add(elem.getText().trim());
			}
		}
		values.remove(0);
		TLM.accessTLM().addReport("Report|Testcase]: All values saved successfully", 1, "EQ", feature.equals(values) ? 1:0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0613", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0613");
	}

	void setvalue(String value) {
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_DROPDOWN").getElementObj())) {
			if ((elem.getAttribute("role") != null && elem.getAttribute("role").equals("option")
					&& elem.getText().trim().equals(value))) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected value:" + elem.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}
}
