package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton shows the message in the 'Task in Queue' page if some files are waiting to be profiled.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J045");
		attributeMap.put("SVN_REVISION","63128");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_J045 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J045.",1);
		
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		
		 ArrayList<String> list=new ArrayList<String>();
		 list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		 if(list.contains("296163103.gxf") ){
		  	 this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed.", 1,"EQ",1,1);
		  	 } else {
		  		 this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".", 1,"EQ",0,1);
		  		 }

		 String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +"/BatonDump/TestStreams/MP3";
		 /** To profile a file from the local folder **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams3 = new Vector();
		 verifyFileParams3.addElement(Path);
		 try {
			 AdminBaton.execute("Profiles.profileFolder", verifyFileParams3);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get profiled." + e2.getMessage(), 1, "EQ", 0,	1);
				 return;
				 }
		 MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
		 Browser.getBrowserInstance().delay(10);
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("li",
				 ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			 if(elem.getText().contains("waiting to be profiled. They will be profiled first. "
			 		+ "Tasks in queue will be processed after that only.")){
				 TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message 'None of (1) "
				 		+ "active checker(s) is connected. Tasks in queue won't be processed.�.", 1, "EQ",1, 1);
				 return;
				 }
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message "
		 		+ "'None of (1) active checker(s) is connected. Tasks in queue won't be processed.� ..........", 1, "EQ",1, 0);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J045.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}
}
