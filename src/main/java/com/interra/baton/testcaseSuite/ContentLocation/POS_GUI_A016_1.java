package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_A016_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"<Verify that that Baton schedule one task if allowed core limit=2 and core per task = 2 is set even if Task Limit is more than 1 for registered content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A016_1");
		attributeMap
		.put("SVN_REVISION",
				"63360");
	}

	public POS_GUI_A016_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A016_1 ..... ", 1);
		/**Delete All Existing Tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Register a Shared  location
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		map = new TreeMap<String, String>();
		map.put("Name *", "SharedLocationA016");
		map.put("Location *",path);
		map.put("Login","batonQA");
		map.put("Password","B@70nQ@D#c17");
		map.put("Task Limit", "2");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"UNC/CIFS/Samba", map, 1);
		/**Validate that the Content Location is enabled.**/
		String [] contentLoc = new String[1] ;
		contentLoc[0] = map.get("Location *");
		try{
			ContentLoc.accessContentLoc().EnableConLocation(contentLoc, 1);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception occured in enabling Content Location. ", 1, "EQ", 1, 1);
		}
		/**
		 * Setting allowed core limit=2 and core per task = 2 
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "2"); 
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );

		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);

		/**Schedule two tasks**/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/GXF/Foxtel/296163103.gxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 

		Browser.getBrowserInstance().delay(5);
		/***Schedule another Task.**/
		Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MP3/Err_Omkara.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams1.clear();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 

		Browser.getBrowserInstance().delay(5);
//		MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Progress");
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List is : "+internalList, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Internal List is : "+internalList.size(), 1);
		if(internalList.size()==2 && internalList.contains("296163103.gxf")) {
			TLM.accessTLM().addReport(" [REPORT | Setting] : Only 1 task could be scheduled simultaneously at a time.", 1, "EQ", 1, 1);
			return;
		}
		TLM.accessTLM().addReport(" [REPORT | Setting] : Only 1 task could be scheduled simultaneously at a time.", 1, "EQ", 0, 1);
	}
	
	/**
	 * This method is used to verify the result
	 */ 
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A016_1 ..... ", 1);

		/**
		 * Checker Configuration
		 */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );

		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(5);
		/**Remove the above added content location**/
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		Browser.getBrowserInstance().delay(8);
		/**Delete All Existing Tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
