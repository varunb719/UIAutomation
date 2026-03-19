package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that checker is able to handle two tasks simultaneously.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E004");
		attributeMap.put("SVN_REVISION", "64587");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E004 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E004.",1);
		/** Setting allowed core limit = 2 and core per task = 1 */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "2"); 
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Scheduling a Task **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path + File.separator + "GXF" + File.separator + "Foxtel" + File.separator + "3737711.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		/**  Validation : Go progress page and check number of files. */
		Browser.getBrowserInstance().delay(10);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
			
		Browser.getBrowserInstance().delay(2);
			
		int FileCol = -1;
		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		Table objTable = new Table(elem);
		FileCol = objTable.getColIdxOfHeader("File");
		if (FileCol > 0)
			break;
		}
		
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				list.add(objTable.getCellInstance(0, FileCol).getText());
				}catch(Exception e){}
			}
			
			list.remove(0);
		if(list.size()==2){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Baton schedule 2 task should be scheduled simultaneously at a time ."
							 + " .. ", 1, "EQ", 1, 1);
			return;
		
		}
		else{
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] :  Baton schedule 2 task should be scheduled simultaneously at a time ."
						 + " .. ", 1, "EQ", 0, 1);
	}
		
		
		}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E004.", 1);
		/**
		 * Checker Configuration
		 */
		/** Setting allowed core limit = 2 and core per task = 1 */
		RestApiCaller.accessRestApiCaller().setCheckerUsesAtDefaultLimit(token);
//		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
//		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
//		checkerCore1.put("Allocated Cores", "2"); 
//		checkerCore1.put("Cores per Task", "1");
//		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
//		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
        SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
