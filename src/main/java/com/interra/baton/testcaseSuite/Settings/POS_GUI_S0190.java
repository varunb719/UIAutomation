package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0190 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<click on each of the templates and check that each of the template can be edited successfully.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0190");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_S0190(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0190 ..... ", 1);
		String Map = "{Detailed Report=template1}," + "{Container Errors Report=template2},"
				+ "{Summarized View Report=template3}," + "{Field Technician Report=template4},"
				+ "{Video and Container Errors Report=template5}," + "{Video Errors Report=template6},"
				+ "{Flat View Report=template6}," + "{Audio Errors Report=template7},"
				+ "{Baton Default Report=template8}," + "{Baton Compact Report=template9},"
				+ "{Editor Report=template10}," + "{Audio and Container Errors Report=template11}";
		TreeMap<String, String> dict1 = this.Converter(Map);
		System.out.println("The value under thge Tab   " + dict1);
		System.out.println("The Keys of the Dict is   " + dict1.keySet());
		for (String ReportTemplateName : dict1.keySet()) {
			this.EditAndVerifyEachReporttemplate(ReportTemplateName, dict1.get(ReportTemplateName));
		}

	}

	private void EditAndVerifyEachReporttemplate(String ReportTemplateName, String description) {
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> ReportNames = wb.findElements(By.tagName("a"));
		for (WebElement Name : ReportNames) {
			if (Name.getText().equals(ReportTemplateName)) {
				System.out.println(Name.getText());
				TLM.accessTLM().addReport(
						" [ REPORT | editReportTemplate ] : Clicking done on the " + ReportTemplateName + " .. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Description", "Edit", description, "Forward");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
//			if (elem.getText().equals("Save")) {
//				WebUtility.accessWebUtility().clickElement(elem);
//				break;
//
//			}
//		}
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			int Row = objTable.getRowCount();
			int flag = 0;
			for (int row = 0; row < Row; row++) {
				if (objTable.getCellInstance(row, 2).getText().equals(ReportTemplateName)
						&& objTable.getCellInstance(row, 3).getText().equals(description)) {
					flag += 1;
					TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Template   " + ReportTemplateName
							+ " is present with there respective description.. ", 1, "EQ", 1, 1);
					return;
				}
			}
		}
		if (flag != 1) {
			TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Template   " + ReportTemplateName
					+ " is present with there respective description.. ", 1, "EQ", 0, 1);
			return;
		}
	}

	private TreeMap<String, String> Converter(String Map) {
		String MainKey = null;
		TreeMap<String, String> FormatTable1 = new TreeMap<String, String>();
		String[] keyset = Map.split("},");
		for (String Key1 : keyset) {
			if (Key1.contains("=") && !Key1.contains("{}")) {
				String[] value = Key1.split("=");
				FormatTable1.put(value[0].replace("{", ""), value[1].replace("}", ""));
			}
		}
		return FormatTable1;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0190 ..... ",
				1);

		ArrayList<String> array = new ArrayList<String>();
		array.add("ALL");
		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Calling DeleteReportTemplates for deletion of all report templates ..... ",
				1);
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Calling RestoreBuiltinReportTemplates for restoring of all report templates ..... ",
				1);
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
	}
}