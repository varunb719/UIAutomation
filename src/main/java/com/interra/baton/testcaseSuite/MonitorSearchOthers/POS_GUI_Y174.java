package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y174 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	public TreeMap<String, ArrayList<String>> AddRemove;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that �Restore Default� is working properly>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y174 , POS_GUI_Y172");
		attributeMap.put("SVN_REVISION", "72262");
	}

	public POS_GUI_Y174(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y174.",	1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		//Clicking on Search Button
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search "+ e.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
				}
			}
		AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Rating");
		ColumnsToAdd.add("Cores");
		ColumnsToAdd.add("Task Source");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");

		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ",
								1,"EQ",	WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();
		//Clicking on Search Button
		for(WebElement e : ElementParser.accessParser().getListOfElements("a",wb2)){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search "+ e.getText().trim() + " .. ",
						1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		int count = 0;
		int result = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", elem);
			Browser.getBrowserInstance().delay(1);
			String s = elem.getText();
			if (s.equals("Rating") || s.equals("Cores") || s.equals("Task Source")) {
				count++;
				}
			if (count == 3) {
				result = 1;
				break ;
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : The given columns has been added", 1, "EQ", result,1);
		AddRemove = null;
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "restoreDefaults");
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ",
								1,"EQ",	WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb3 = elementparser3.getElementObj();
		//Clicking on Search Button
		for(WebElement e : ElementParser.accessParser().getListOfElements("a",wb3)){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search "+ e.getText().trim() + " .. ",
						1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		int flag = 1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			String s = elem.getText();
			if (s.equals("Rating") || s.equals("Cores") || s.equals("Task Source")) {
				flag = 0;
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : The columns has been restored", 1, "EQ",flag, 1);
			}
			
		}
		if (flag ==1) {
			TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] :  The columns has been restored", 1, "EQ", 1,1);

		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y174..... ", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
