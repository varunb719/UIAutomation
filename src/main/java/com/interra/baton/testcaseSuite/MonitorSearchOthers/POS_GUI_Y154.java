package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y154 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String largeTaskId = null;
	private String smallTaskId = null;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y154 :Verify that user can search tasks on basis of multiple selection  for Running+ Ready in Status Field.>" +
				 					"<POS_GUI_Y157 :Verify that user can search tasks on basis of multiple selection  for Running + finished in Status Field.>" +
				 					"<POS_GUI_Y158 :Verify that user can search tasks on basis of multiple selection  for Running+ Aborted in Status Field.>" +
				 					"<POS_GUI_Y159 :Verify that user can search tasks on basis of multiple selection  for Running+ Cancelled in Status Field.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y154, POS_GUI_Y157, POS_GUI_Y158, POS_GUI_Y159");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y154(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y154. ",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(5);
		/**
		 * Import Test Plan.
		 */
		String TestPlanPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator +"batonDump" +File.separator+ "TestPlan" + File.separator+"DefaultTestPlan" +File.separator + "Global Test Plan With all check enable.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(TestPlanPath);
		}catch(Exception e){
			
		}
		/**
		 * Schedule a File.
		 */
		String Path =  SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ File.separator + "GXF" + File.separator + "Foxtel" + File.separator +"296163103.gxf";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			largeTaskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Wait for Task to be In-Progress State**/
		Browser.getBrowserInstance().delay(180);		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		/**Make Checker Server as 'Secondary'**/
//		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
//		HashMap<String, String> variable = new HashMap<String, String>();
//		variable.put(Localchecker, "Secondary");
//		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		HashMap<String, Integer> checkerIds = RestApiCaller.accessRestApiCaller().getListOfAllCheckers(token);
		JSONArray checkerIDs = new JSONArray(checkerIds.values());
		RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(checkerIDs, "secondary", token);
		
		
		
		
		
		/**Schedule a Task for Verification such that the task remains in Queue**/
		Path =  SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MXFStreams" + File.separator + "10 minutes.mxf";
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
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Running");
		list.add("Ready");
		map1.put("Status", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(15);
		internalList = this.conditionCheck();
		if(internalList.size() ==3 && internalList.contains("10 minutes.mxf") && internalList.contains("296163103.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Ready in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Ready in Status Field. " , 1, "EQ", 0, 1);
		}
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Reset Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		map.clear();
		map1.clear();
		internalList.clear();
		list.clear();
		list.add("Running");
		list.add("Finished");
		map1.put("Status", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(15);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Obtained List is : "+internalList.size(), 1);
		if( internalList.size()==2 && internalList.contains("296163103.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Finished in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Finished in Status Field. " , 1, "EQ", 0, 1);
		}
		
		/**POS_GUI_Y158**/
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Reset Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		map.clear();
		map1.clear();
		internalList.clear();
		list.clear();
		list.add("Running");
		list.add("Aborted");
		map1.put("Status", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(15);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Aborted List is : "+internalList.size(), 1);
		if( internalList.size()==2 && internalList.contains("296163103.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Aborted in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Aborted in Status Field. " , 1, "EQ", 0, 1);
		}
		
		/**POS_GUI_Y159**/
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Reset Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		map.clear();
		map1.clear();
		internalList.clear();
		list.clear();
		list.add("Running");
		list.add("Cancelled");
		map1.put("Status", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(15);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Cancelled List is : "+internalList.size(), 1);
		if( internalList.size()==2 && internalList.contains("296163103.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Cancelled in Status Field. " , 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks on basis of multiple selection  for Running+ Cancelled in Status Field. " , 1, "EQ", 0, 1);
		}
		/**Delete All the scheduled tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(smallTaskId.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			AdminBaton.execute("Tasks.cancelTasksInQueue", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteCancelledTasks", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.abortAllTasksInProgress", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector TaskID = new Vector(); 
		TaskID.addElement(largeTaskId.toString());
		Vector vector = new Vector();
		vector.addElement(TaskID);
		try {
			AdminBaton.execute("Tasks.deleteAbortedTasks", vector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		/**Make Checker Server Primary Again**/
//		Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
//		variable = new HashMap<String, String>();
//		variable.put(Localchecker, "Primary");
//		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		checkerIds = RestApiCaller.accessRestApiCaller().getListOfAllCheckers(token);
		checkerIDs = new JSONArray(checkerIds.keySet());
		RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(checkerIDs, "primary", token);
		
		/**Delete Task from Projects Folder In checker.**/
		String platform = SuiteUtility.accessSuiteUtility().getMachinePlatform();
		String ProjectFolderPath=null;
		if(platform.equals("Mac")){
			ProjectFolderPath = "/Applications/Baton/batonSites/CheckerServer/projects";	
		}
		else{
			 ProjectFolderPath = "C:\\Baton\\projects";
		}
		File desDir = new File(ProjectFolderPath);
		File[] listdesFiles = desDir.listFiles();
		int flag =0;
		for (File taskFile: listdesFiles) {
			String filename = taskFile.getName();
			if((filename.contains(largeTaskId) || filename.contains("296163103_gxf"))) {
				flag ++;
				SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ProjectFolderPath);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value of flag : "+flag, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y154. ", 1);
		/**Remove the imported Testplan VR_A_0718.xml**/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Global Test Plan With all check enable", token);
		
		/**Make Checker Server Primary Again**/
//		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
//		HashMap<String, String> variable = new HashMap<String, String>();
//		variable.put(Localchecker, "Primary");
//		Checkers.accessCheckers().changesCheckerPriority(variable);
		
		HashMap<String, Integer> checkerIds = RestApiCaller.accessRestApiCaller().getListOfAllCheckers(token);
		JSONArray checkerIDs = new JSONArray(checkerIds.values());
		RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(checkerIDs, "primary", token);
	}
}

