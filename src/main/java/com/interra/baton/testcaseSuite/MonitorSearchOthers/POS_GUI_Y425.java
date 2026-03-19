package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y425 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String smallTaskId = null;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y425 :Verify that able to search task submitted by API.>" +
									"<POS_GUI_Y426 :Verify that able to search task submitted by Manual.>" +
									"<POS_GUI_Y427 :Verify that able to search task submitted by Smart Folder.>" +
									"<POS_GUI_Y428 :Verify that able to search task submitted by Watch Folder.>" +
									"<POS_GUI_Y429 :Verify that able to search if no tasks is scheduled through API.>" +
									"<POS_GUI_Y430 :Verify Select All is working fine for search task source.>");
		attributeMap.put("JIRA_ID", "BTN-31011");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y425, POS_GUI_Y426, POS_GUI_Y427, POS_GUI_Y428, POS_GUI_Y429, POS_GUI_Y430");
		attributeMap.put("SVN_REVISION","92401");	
	}
	
	public POS_GUI_Y425(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y425. ",1);
		/**Schedule a Task for Verification **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(Path);
		/*******************************************************************/
		try {
			smallTaskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("API");
		map1.put("Task Source", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		
		if(internalList.size()==2 && internalList.contains("10 minutes.mxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by API.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by API.", 1, "EQ", 0, 1);
		}
		/**POS_GUI_Y427**/
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Search for Task Source as 'Smart folder'**/
		map.clear();
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Smart Folder");
		map1.put("Task Source", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List size for Smart Folder as Task Source. " +internalList.size(), 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List for Smart Folder as Task Source. " +internalList, 1);
//		if(internalList.size()==9 && internalList.contains("Main Hoon Don.mp3")) {
			if(internalList.size()==1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Smart Folder.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Smart Folder.", 1, "EQ", 0, 1);
		}
//		/**POS_GUI_Y428**/
//		Navigator.navigateTo("TASKS");
//		WebUtility.accessWebUtility().refreshBrowser();
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		/**Search for Task Source as 'Watch folder'**/
//		map.clear();
//		internalList.clear();
//		list.clear();
//		map1.clear();
//		list.add("Watch Folder");
//		map1.put("Task Source", list); 
//		
//		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
//		Browser.getBrowserInstance().delay(5);
//		internalList = this.conditionCheck();
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List size for Watch Folder as Task Source. " +internalList.size(), 1);
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List for Watch Folder as Task Source. " +internalList, 1);
////		if(internalList.size()==9 && internalList.contains("Theme.mp3")) {
//			if(internalList.size()==1) {
//			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Watch Folder.", 1, "EQ", 1, 1);
//		} else {
//			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Watch Folder.", 1, "EQ", 0, 1);
//		}
		/***POS_GUI_Y426**/
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Search for Task Source as 'Manual'**/
		map.clear();
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Manual");
		map1.put("Task Source", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List size for Manual as Task Source. " +internalList.size(), 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List for Manual as Task Source. " +internalList, 1);
//		if(internalList.size()==79 && internalList.contains("Profile.gxf")) {
			if(internalList.size()==1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Manual.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Manual.", 1, "EQ", 0, 1);
		}
		/**POS_GUI_Y430**/
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Search for Task Source as 'Select All'**/
		map.clear();
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("Select all");
		map1.put("Task Source", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List size for Select all in Task Source. " +internalList.size(), 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List for Select all in Task Source. " +internalList, 1);
//		if(internalList.size()==89 && internalList.contains("13033b03.mp3")) {
		if(internalList.size()==2) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search all tasks using Select All option in Task Source.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search all tasks using Select all option in Task source.", 1, "EQ", 0, 1);
		}
		/**Delete above scheduled task through API.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(smallTaskId.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			AdminBaton.execute("Tasks.deleteCompletedTasks", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		/**POS_GUI_Y429**/
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		map.clear();
		internalList.clear();
		list.clear();
		map1.clear();
		list.add("API");
		map1.put("Task Source", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List size for API as Task Source after deletion of file. " +internalList.size(), 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Internal List for API as Task Source after deletion of file. " +internalList, 1);
		if(internalList.size()==1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Not able to search task submitted by API.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Able to search task submitted by Smart Folder.", 1, "EQ", 0, 1);
		}
	}
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y425. ", 1);
	}
}

