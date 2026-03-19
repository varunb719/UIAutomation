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

public class POS_GUI_S0720 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that on opening Auto QC Report, Auto QC only is set by default in Select Error source drop down"
				+ "Verify that Define tab sequence for HTML Report setting is added in all reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0720, POS_GUI_S0721, POS_GUI_S0732");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0720(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		int flag = 0;
		ReportTemplates.accessReportTemplates().openReportTemplate("Auto QC Report");
		outer: for (WebElement TableObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(TableObj);
			int Row = objTable.getRowCount();
			String Header = objTable.getHeaderText(0);
			if (Header.equals("Set Report display options")) {
				for (int row = 1; row < Row; row++) {
					System.out.println(objTable.getCellInstance(row, 0));
					System.out.println(objTable.getCellInstance(row, 1));
					if (objTable.getCellInstance(row, 0).getText().trim().contains("Select Error source")
							&& objTable.getCellInstance(row, 1).getText().trim().contains("Auto QC only")) {
						flag++;
						break outer;
					}
				}
			}
		}

		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0720 ] : Auto QC only should be set by default in Select Error source drop down",
				1, "EQ", flag, 1);
		//POS_GUI_S0732
		flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().trim().contains("Define tab sequence for HTML Report")) {
				flag++;
				break;
			}
		}
		
		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0732 ] : Define tab sequence for HTML Report setting should be added by default in Auto QC Only Report ",
				1, "EQ", flag, 1);

		flag = 0;
		ReportTemplates.accessReportTemplates().openReportTemplate("Eyeball QC Report");
		outer: for (WebElement TableObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(TableObj);
			int Row = objTable.getRowCount();
			String Header = objTable.getHeaderText(0);
			if (Header != null && Header.equals("Set Report display options")) {
				for (int row = 1; row < Row; row++) {

					List<WebElement> list = new ArrayList<WebElement>();
					list = ElementParser.accessParser().getListOfElements("tr", objTable.getCellInstance(row, 1));
					for (WebElement elem : list) {
						if (elem.getText().trim().contains("Select Error source")
								|| elem.getText().trim().contains("Eyeball QC only")) {
							flag++;
							break outer;
						}
					}
				}
			}
		}

		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0721 ] :Error Report QC only should be set by default in Select Error source drop down",
				1, "EQ", flag, 1);
		//POS_GUI_S0732
				flag =0;
				for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (elem.getText().trim().contains("Define tab sequence for HTML Report")) {
						flag++;
						break;
					}
				}
				
				TLM.accessTLM().addReport(
						" [ Testcase | POS_GUI_S0732 ] : Define tab sequence for HTML Report setting should be added by default in Eyeball QC Report ",
						1, "EQ", flag, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0720 ..... ",
				1);

	}
}
