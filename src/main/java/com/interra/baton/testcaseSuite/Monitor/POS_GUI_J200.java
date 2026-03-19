package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J200 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is Able to Sort Recent Tasks According to user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J200");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J200(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J200.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("User");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3", "Audio Test Plan", "none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(3);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("user", "user");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		Browser.getBrowserInstance().delay(3);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("planner", "planner");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/13033b03.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Browser.getBrowserInstance().delay(3);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		// To get the list of the task and user
		//MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		Navigator.navigateTo("TASKS");
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", form)){
			if(null != elem.getAttribute("class")  && elem.getAttribute("class").contains("field-User dgrid-sortable") ){
				elem.click();
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		outer : for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&&  elm.getAttribute("class").contains("field-User dgrid-sortable dgrid-sort-down") ) {
					elm.click();
					System.out.println("Successfully clicked on the sort icon");
					break outer;
			
			} else {
				System.out.println("Already sorted .... ");
			}
		}

		Browser.getBrowserInstance().delay(2);
		List<String> list = new LinkedList<String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-User")){
				for(WebElement elem : ElementParser.accessParser().getListOfChildElements(elm)) {
					if(elem.getTagName().equals("div") && null != elem.getText()){
						list.add(elem.getText());
					}
				}
			}
		}
		
		System.out.println("FILE GOT IS ::: " + list);
		
		int flag = 0;
		if(list.get(0).equalsIgnoreCase("Administrator")){
			flag++;
		}
		if(list.get(1).equalsIgnoreCase("Test Plan Manager")){
			flag++;
		}
		if(list.get(2).equalsIgnoreCase("User")){
			flag++;
		}
		
		System.out.println("FLAG VALUE IS :::::: " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Files successfully got sorted on clicking the sort icon .......", 1, "EQ",
				flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J200.", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}