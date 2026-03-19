package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J230 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the Baton “Change Priority” functionality is working fine in Baton under different user rights Planner/User as non admin.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J230");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("Edition", "NotStandard,NotSL8");
	}

	public POS_GUI_J230(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J230", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		/** Make checker secondary. **/
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Home.accessHome().batonLogin("user", "user", 1);
		/**
		 * Schedule three tasks.
		 */
		List<String> fileList = new ArrayList<String>();
		fileList.add("10 minutes.mxf");
		fileList.add("Main Hoon Don.mp3");
		fileList.add("dv.gxf");
		
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"+ File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user", "user");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3"+ File.separator + "Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user", "user");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan With all check enable");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("High");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String thirdPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"+ File.separator + "dv.gxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user", "user");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("Global Test Plan With all check enable");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("High");
		verifyFileParams3.addElement(thirdPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Navigate to Tasks in Queue.
		 */
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verify if the tasks list is available inside 'Tasks in Queue'
		 */
		int count =0;
		ArrayList<String> changePriority = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) { 
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && fileList.contains(elem.getText())) {
				count ++;
				if (count > 1) {
					changePriority.add(elem.getText());
					System.out.println("Adding in changepriority list : "+ elem.getText());
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tasks are present in Tasks in Queue.", 1, "EQ", (count > 0)? 1: 0, 1);
		/**
		 * Click on the checkbox for the filename whose priority needs to be updated.
		 */
		for(String fileName : changePriority) {
			System.out.println("filename for which checkbox is clicked : " +fileName);
			TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Clicked on the checkbox against file with name : "+ fileName, 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(fileName)), 1);
		}
		/**
		 * Verify 'Change Priority' Button appears and click on the arrow to change the priority.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("Priority") && elem.getAttribute("class").contains("arrowicon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Arrow Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) , 1);
				break;
			}
		}
		/**
		 * Select the updated priority from the list.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("PRIORITY_BUTTON_PANEL").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("PriorityNormal") && elem.getText().contains("Normal")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on Normal Priority.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Navigate back to Tasks.
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Logout and login as admin to update the checker server as primary.
		 */
		Home.accessHome().batonLogin("admin", "admin", 1);
		Browser.getBrowserInstance().delay(2);
		HashMap<String, String> variable1 = new HashMap<String,String>(); 
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
		Home.accessHome().batonLogin("user", "user", 1);

		RestApiCaller.accessRestApiCaller().actionOnAutoRefresh(false, null);
		/**
		 * Wait for the task to finish.
		 */
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Verify the priority for the files we updated priority earlier.
		 */
		System.out.println("elements in changepriority list: "+  changePriority);
		int Name=0;
		int Priority=0;
		int flag=0;
		int normalflag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			Name = objTable.getColIdxOfHeader("File");
			Priority=objTable.getColIdxOfHeader("Priority");
			flag = 1;
			if(flag == 1){
				break;
				}
			}
		System.out.println("The Column name is "+Name);
		System.out.println("The Size of the file is  "+Priority);
		for (String eachFile : changePriority) {
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elemObj);
				if(objTable.getCellInstance(0, Name).getText().equalsIgnoreCase(eachFile)){
					System.out.println("Each File is : "+ eachFile);
					for(WebElement e:ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(0, Priority))){
						if(null!=e.getAttribute("src") && e.getAttribute("src").contains("priority_normal.svg")){
							normalflag+=1;
							System.out.println("Value of flag is : "+normalflag);
							break;
						}
					}
				}
			}
		}
		System.out.println("Final value of flag is : "+normalflag);
		System.out.println("size of list is : " +changePriority.size());
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task is finished with updated priority.", 1, "EQ", (normalflag == changePriority.size())? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Testcase execution completed. ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J230", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user", "user");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		/**
		 * Logout and login as admin
		 */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
