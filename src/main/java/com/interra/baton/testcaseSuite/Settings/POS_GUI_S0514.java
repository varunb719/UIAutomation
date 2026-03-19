package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0514 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new column is added in the newly created Report Templates.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0514");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0514(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0514 ..... ", 1);
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		ReportTemplates.accessReportTemplates().addNewReportTemplate("NEW_TEMPLATE");
		
		ReportTemplates.accessReportTemplates().openReportTemplate("NEW_TEMPLATE");
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", form)){
			if(elem.getText().contains("Errors") && null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTabContent")){
				elem.click();
				System.out.println("SUCCESSFULLY CLICKED ON THE ERRORS ");
				break;
			}
		}

		String text = null;
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (elm.getAttribute("class") != null && elm.getAttribute("class").contains("grbar leftbar nomargin")) {
				for (WebElement wb : elm.findElements(By.tagName("p"))) {
					if (wb.getText().contains("EBU Code")) {
						text = wb.getText();
						break outer;
					}
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Show EBU code successfully found inside of the newly created report template", 1, "EQ", text.trim().equals("EBU Code") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0514 ..... ", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("NEW_TEMPLATE");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}
