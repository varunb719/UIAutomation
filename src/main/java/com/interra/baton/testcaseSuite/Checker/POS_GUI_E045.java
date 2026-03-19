package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that the number of Cores used by a task is shown "
				+ "in the Tasks | Tasks in progress page.For MG number of cores assigned  in "
				+ "MG settings will be shown>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E045");
		attributeMap.put("SVN_REVISION", "64587");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E045 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E045.",1);
		HashMap<String, String> chekerDetails_Map = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		System.out.println(chekerDetails_Map);

		Object id = chekerDetails_Map.get("id");
		Object total_cores = chekerDetails_Map.get("total_cores");
				
		
		int ID = RestApiCaller.accessRestApiCaller().getIdOfChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		System.out.println(ID);
		
		Integer[] corePerTaskArr = {2,1};
		for (Integer assignedCore : corePerTaskArr) {
			RestApiCaller.accessRestApiCaller().updateCoresofGivenID(ID,(Integer)total_cores, assignedCore, null);
			// Schedule the stream
			String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Video Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(Path +File.separator+"H264"+File.separator+"Allegro_REORDERING_CABAC_01_DEMO_L40_HD150times.26l");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
						1);
				return;
				}
			Browser.getBrowserInstance().delay(12);
			Navigator.navigateTo("Tasks in Progress");
			Browser.getBrowserInstance().delay(3);
			String coareval = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[contains(@class, 'field-Cores')]")).getText();
			if(Integer.parseInt(coareval) == assignedCore) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : number of Cores used by a task is shown in the Tasks", 1, "EQ",  1 , 1);
			}else {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : number of Cores used by a task is shown in the Tasks", 1, "EQ",  0, 1);
			}
		}
	}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E045.", 1);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
