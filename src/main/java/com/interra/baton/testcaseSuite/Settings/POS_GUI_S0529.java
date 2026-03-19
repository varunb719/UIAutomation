package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0529 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"Verify that if the selected report template in a registered post QC default actions 'Copy Report' is renamed, then the renamed template should get auto-selected in the Copy report, and the original report template is not displayed in the options");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0529");
		attributeMap.put("SVN_REVISION", "72645");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0529(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						"[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0529  .",
						1);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {

		}

		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}

		String rt_renamed = "Detailed Report Renamed";

		/**
		 * Register a SmartFolder
		 * 
		 * 
		 */
		String path = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform()
				.equals("Win")) {
			path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
					+ "\\BatonDump\\WatchDump\\watch_1";
		} else {
			path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
					+ "/BatonDump/WatchDump/watch_1";
		}
		TreeMap<String, String[]> map1;
		map1 = new TreeMap<String, String[]>();
		map1.put("Path", new String[] { path });
		map1.put("Name:", new String[] { "POS_GUI_S0529_SmartFolder" });
		map1.put("Description:", new String[] { "POS_GUI_S0529_SmartFolder" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map1);

		/**
		 * Change the Smart folder to Advance mode
		 */

		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(path);

		/**
		 * Create Post QC DEfault Action with Default Actions with REport
		 * Template Detailed Report
		 */

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		inneMap2.put("PDF", new String[] { "With File", "Detailed Report" });
		outermap.put("Copy Report", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, path,
				"Post QC");

		/**
		 * Navigate to Reports Template Page and Edit Detailed Report
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();

		WebElement wb = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().openReportTemplate(
				"Detailed Report");

		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*",
				"Edit", rt_renamed, "Forward");
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		/**
		 * Navigate and open created smart folder
		 */
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(path);

		/**
		 * Clicked on DEfault Actions button
		 */
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"button", wb)) {
			if (elem.getText().equals("Default Actions")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicked on Default Actions Button .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem), 1);
			}
		}

		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"label", wb)) {
			if (elem.getText().equals("Post QC")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicked on Radio Button for Post QC.. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem), 1);
				break;
			}
		}

		 wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"select", wb)) {
			System.out.println(elem.getAttribute("data-dojo-attach-point"));
			if (elem.getAttribute("data-dojo-attach-point")!=null && elem.getAttribute("data-dojo-attach-point").equals(
					"actiontypeselect")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Select Copy Report option from dropdwon  .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility().selectOption(
										elem, "copy report"), 1);
				break;
			}
		}

		int rt_select = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM")
				.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"span", wb)) {
			if (elem.getAttribute("class").equals("basicselect")) {
				for (WebElement select_elem : ElementParser.accessParser()
						.getListOfElements("option", elem)) {
					if (select_elem.isSelected()
							&& select_elem.getText().equals(rt_renamed)) {
						rt_select++;
					}

				}
			}
		}

		TLM.accessTLM()
				.addReport(
						" [ REPORT | Testcase ] : Renamed Report Template is appearing in the dropdown and selected by default  .. ",
						1, "EQ", rt_select, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						"[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0529.",
						1);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

		SmartFolder.accessSmartFolder().deleteSmartFolder();

		ArrayList<String> rt_array = new ArrayList<String>();
		rt_array.add("Detailed Report Renamed");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(rt_array);

		ArrayList<String> restore_RT = new ArrayList<String>();
		restore_RT.add("ALL");
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(
				restore_RT);

	}
}