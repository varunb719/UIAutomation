package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E102 {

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
		attributeMap.put("SCENARIO", "<Verify that Json file is dumped for 3D videos with two views.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E102");
		attributeMap.put("SVN_REVISION", "69845");
	}

	public POS_GUI_E102(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F102.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump\\TestPlan\\3D file Testplan.xml";
		try{
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		}catch(Exception e){

		}
		Object object = null ;
		Vector para = new Vector();
		para.addElement("3D file Testplan");
		para.addElement("Copied 3D file Testplan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		/** Open 3D Test plan. **/
		Testplan.accessTestplan().openTestplan("Copied 3D file Testplan");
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
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
				}
			}catch(Exception e){}
		}
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		/************************** Change Required checks***********************************/
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> Number = new ArrayList<String>();
		Number.add("Check");
		Number.add("Log");
		map.put("Number Of Views", Number);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		/*******************************************************************************************************/
		/** Save Changes */
		ElementParser sectionparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec1 = sectionparser1.getElementObj();
		List<WebElement> List3 = ElementParser.accessParser().getListOfElements("input", sec1);
		for(WebElement elem : List3){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
				}
			}catch(Exception e){}
		}

		/** Schedule the file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + 
				"\\MP4Streams\\SonyPlaystation\\3DStreams_VideoQuality\\SRC0001391582_CST_Resident_Evil_Afterlife_DE_EyesOutOfSync.MP4",
				"Copied 3D file Testplan" ,"null");
		/** Wait for file completion. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Validate : Check file in Project folder. **/
		String oldDir = "C:\\Baton\\projects";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("SRC0001391582_CST_Resident_Evil_Afterlife_DE_EyesOutOfSync")){
					File innerfiles = new File(oldDir +"\\" +name);
					if(innerfiles.isDirectory()){
						for(String finalname : innerfiles.list()){
							File requiredfiles = new File(oldDir +"\\" +name + "\\" + finalname);
							if(requiredfiles.isDirectory()){
								for(String requiredname : requiredfiles.list()){
									if(requiredname.contains("thumbnail") && requiredname.contains("json")){
										this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : "
												+ "Json file is dumped for 3D videos with two views.", 1, "EQ",1, 1);
										return;
									}
								}
							}
						}
					}
				}
			}
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Json file is dumped for 3D videos with two views.", 1, "EQ",0, 1);

	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E102.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied 3D file Testplan");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("3D file Testplan");
	}
}



