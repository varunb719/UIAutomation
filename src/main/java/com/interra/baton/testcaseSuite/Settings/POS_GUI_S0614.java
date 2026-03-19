package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0614 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new field is added in Setup > Settings > Miscellaneous > Task Manager Settings tab �Show host name of checker in task list � with a Checkbox.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0614, POS_GUI_S0615, POS_GUI_S0616");
		attributeMap.put("SVN_REVISION", "72645");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0614(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0614...",
				1);
		
		int flag = this.clickHostname("ON");

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Option to Show host name of checker in task list found successfully ... ",
				1, "EQ", flag, 1);
		
//		//To schedule some files.
		
		/**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/10 minutes.mxf");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		
//		
//		//To add checker server column.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Checker Server");
		AddRemove.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		
		//To check if the host name is coming on the tasks page.
		String text = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("field-Checker")) {
				text = elem.getText();
				break;
			}
		}
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Checker with host name successfully shown in Tasks page.... ",
				1, "EQ", (text.toLowerCase().contains(System.getenv("COMPUTERNAME").toLowerCase())) ? 1 : 0, 1);
		
		//To disable the check for host name.
		this.clickHostname("OFF");
		
		//To check if only ip address is coming
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		String text1 = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("field-Checker")) {
				text1 = elem.getText();
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Checker with host name successfully shown in Tasks page.... ",
				1, "EQ", (text1.contains(SuiteUtility.accessSuiteUtility().getSystemIP()) && !text1.toLowerCase().contains(System.getenv("COMPUTERNAME").toLowerCase())) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0614.", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
	
	private int clickHostname(String str) {

		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		
		WebElement wb = elementparser.getElementObj();
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		int flag = 0;
		 for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("Show host name of checker in task list")) {
				flag = 1;
			}
		}
	    WebUtility.accessWebUtility().editFormElementForLabel(form, "Show host name of checker in task list", "CheckBox", str,"Forward");
	    Browser.getBrowserInstance().delay(3);
	    

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		return flag;
	}
}