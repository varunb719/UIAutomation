package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0730 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify reports by making changes in newly added report templates."
				+ "Verify that Define tab sequence for HTML Report setting is added by default when user create new template ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0730, POS_GUI_S0733");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0730(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0723 ] : Execution initiated for POS_GUI_S0730, POS_GUI_S0733 ..... ",
				1);

		ReportTemplates.accessReportTemplates().addNewReportTemplate("NEW REPORT730");
		ReportTemplates.accessReportTemplates().openReportTemplate("NEW REPORT730");
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		WebElement element = ElementParser.accessParser().processElementAsForm("REPORT_DISPLAY_OPTION_TABLE").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(element,"Select Error source","DropDown","Auto QC only","Forward", 1);
		

		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		
		 element = ElementParser.accessParser().processElementAsForm("REPORT_DISPLAY_OPTION_TABLE").getElementObj();
		 flag=0;
		 outer: for (WebElement TableObj : ElementParser.accessParser().getListOfElements("table", element)) {
				Table objTable = new Table(TableObj);
				int Row = objTable.getRowCount();
				if(Row>1){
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
			}

			TLM.accessTLM().addReport(
					" [ Testcase | POS_GUI_S0730 ] : Auto QC only option get selected after created a new report template",
					1, "EQ", flag, 1);
			
			flag =0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", element)) {
				if (elem.getText().trim().contains("Define tab sequence for HTML Report")) {
					flag++;
					break;
				}
			}
			
			TLM.accessTLM().addReport(
					" [ Testcase | POS_GUI_S0733 ] : Define tab sequence for HTML Report setting should be added by default when user create new template ",
					1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0723 ..... ",
				1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("NEW REPORT730");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		Browser.getBrowserInstance().delay(10);
	}
}
