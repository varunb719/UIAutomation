package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0587 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that on fresh installation, for all templates ,EBU codes should be disabled by default, that is should be in available columns and not in current columns for all templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0587");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0587(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0587 ...",
				1);

		// Open Report template.
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();

		ReportTemplates.accessReportTemplates().clickonSpan("Errors", wb2);

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		int flag = 0;

		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (elm.getAttribute("class").contains("leftbar")) {
				if (elm.getText().contains("Available Columns") && elm.getText().contains("EBU Code")) {
					flag++;
					break;
				}
			}
		}

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : EBU code successfully found under the Available columns section... ", 1,
				"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0587", 1);

	}
}