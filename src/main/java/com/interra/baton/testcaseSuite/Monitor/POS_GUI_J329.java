package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J329 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Auto QC result column is present by default in 'Tasks in Progress'");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J329 , POS_GUI_J330, POS_GUI_J331");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J329(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J329.", 1);

		//To verify file.
		Vector verifyFileParams = new Vector();
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		// To check in the tasks in progress page.
		
		Browser.getBrowserInstance().delay(10);
//		Navigator.navigateTo("TASKS");
		
		Navigator.navigateTo("Tasks in Progress");
		
		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result"));
		RemoveColumn.put("ADD", ColumnsToRemove);
//		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		
		//To get the heading.
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			list.add(elem.getText());
		}
		
		System.out.println("List got is " + list);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J329 ] : Auto QC result column successfully found to be present ............",
				1, "EQ", list.contains(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result")) ? 1 : 0, 1);
		
		Browser.getBrowserInstance().delay(50);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", form)) {
				if (elm.getTagName().equals("img") && elm.getAttribute("src").contains("result_failure")) {
					flag = 1;
					break;
				}
			}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J329 ] : 'Auto QC result' column  is showing flag correctly as it shows on other pages ........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J329", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}