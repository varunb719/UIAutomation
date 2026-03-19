package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J306 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that for the column �Task Source�, sorting is working properly in the Search  page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J305, POS_GUI_J306");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J306(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J306.", 1);

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Task Source");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");

		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow.aac", "Video Test Plan", "null");

		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow.aac";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Navigator.navigateTo("TASKS");

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("field-TaskSource dgrid-sortable")) {
				elem.click();
				break;
			}
		}

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("field-TaskSource dgrid-sortable dgrid-sort-down")) {
				elm.click();
				System.out.println("Successfully clicked on the sort icon");
				break outer;

			} else {
				System.out.println("Already sorted .... ");
			}
		}

		List<String> list = new LinkedList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-TaskSource")){
				list.add(elm.getText());
			}
		}
		
		System.out.println("FILE GOT IS ::: " + list);
		
		int flag = 0;
		if(list.get(0).contains("API")){
			flag++;
		}
		if(list.get(1).contains("Manual")){
			flag++;
		}
	
		System.out.println("FLAG VALUE IS :::::: " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Files successfully got sorted on clicking the sort icon .......", 1, "EQ",
				flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J306", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}