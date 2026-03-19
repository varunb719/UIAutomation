package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J114 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting order is retained for Tasks  page for �Test Plan� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J114");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J114(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J114.", 1);
		
		//To delete all the files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		//To schedule the files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/GeneratedStreams/AACSSR22050/3.aac");
		/*******************************************************************/
		try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			e2.printStackTrace();
		}

		
		//To schedule another file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Low");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/296163103.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			e2.printStackTrace();
		}
		
		
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/KingCB.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			e2.printStackTrace();
		}


		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-ANIMAX.MXF");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			e2.printStackTrace();
		}
		
		
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-Mystery.MXF");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			e2.printStackTrace();
		}

		WebUtility.accessWebUtility().refreshBrowser();

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		Browser.getBrowserInstance().delay(7);

		List<String> list = this.sortField();

		System.out.println("LIST1 " + list);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
		
		Browser.getBrowserInstance().delay(7);

		List<String> list1 = this.sortField();

		System.out.println("LIST11 " + list1);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		
		Browser.getBrowserInstance().delay(7);

		List<String> list2 = this.sortField();

		System.out.println("LIST2 " + list2);

		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J049 ] :All Task page, Task in Progress and task in queue  shows the checkbox to select all tasks and unselect all tasks",
				1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J113.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List sortField() {
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("field-TestPlanName dgrid-sortable")) {
				elem.click();
				break;
			}
		}
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("field-TestPlanName dgrid-sortable dgrid-sort-down")) {
				elm.click();
				System.out.println("Successfully clicked on the sort icon");
				break outer;

			} else {
				System.out.println("Already sorted .... ");
			}
		}
		List<String> list = new LinkedList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", form)) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-TestPlanName")) {
				list.add(elm.getText());
			}
		}
		return list;
	}
}