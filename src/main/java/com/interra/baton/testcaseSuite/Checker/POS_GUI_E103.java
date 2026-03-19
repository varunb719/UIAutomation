package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E103 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Json file is NOT dumped for 3D videos with more than two views.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E103");
		attributeMap.put("SVN_REVISION", "69845");
	}

	public POS_GUI_E103(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E103.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump\\TestPlan\\3D file Testplan.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		}catch(Exception e){
			
		}
		Object object = null ;
		Vector para = new Vector();
		para.addElement("3D file Testplan");
		para.addElement("Copied 3D file Testplan103");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				System.out.println(e.getMessage());
				}
		/** Open 3D Test plan. **/
		Testplan.accessTestplan().openTestplan("Copied 3D file Testplan103");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("3DVideo Quality");
		/************************** Change Required checks***********************************/
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> View = new ArrayList<String>();
		ArrayList<String> Horizontal = new ArrayList<String>();
		View.add("Check");
		View.add("Log");
		Horizontal.add("Check");
		map.put("3D View Disparity", View);
		map.put("Horizontal Flip", Horizontal);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/*******************************************************************************************************/
		/** Save Changes */
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		/************************** Change Required checks***********************************/
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> CheckLabel4 = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> persists = new HashMap<String,String>();
		persists.put("more than", "5");
		CheckLabel4.put("Number Of Views", persists);
		data4.put("Check", CheckLabel4);
		Testplan.accessTestplan().editRestrictionPane("Number Of Views", data4);
		/** Save Changes */
		ElementParser sectionparser5 = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec5 = sectionparser5.getElementObj();
		List<WebElement> List5 = ElementParser.accessParser().getListOfElements("input", sec5);
		for(WebElement elem : List5){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
					}
				}catch(Exception e){}
			}
		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + 
				"\\MVCBitstreams\\Samsung\\BookArrival_3_qp26.264",
				"Copied 3D file Testplan103" ,"null");
		/** Wait for file completion. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Validate : Check file in Project folder. **/
		String oldDir = "C:\\batonSites\\CheckerServer\\projects";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("BookArrival_3")){
					File innerfiles = new File(oldDir +"\\" +name);
					if(innerfiles.isDirectory()){
						for(String finalname : innerfiles.list()){
							File requiredfiles = new File(oldDir +"\\" +name + "\\" + finalname);
							if(requiredfiles.isDirectory()){
								for(String requiredname : requiredfiles.list()){
									if(requiredname.contains("thumbnail") && requiredname.contains("json")){
										this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : "
												+ "Json file is dumped for 3D videos with two views.", 1, "EQ",0, 1);
										return;
										}
									}
								}
							}
						}
					}
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Json file is dumped for 3D videos with two views.", 1, "EQ",1, 1);
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E103.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied 3D file Testplan103");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("3D file Testplan");
	}
}



