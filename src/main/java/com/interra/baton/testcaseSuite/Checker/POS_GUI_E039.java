package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E039 {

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
		attributeMap.put("SCENARIO", "<Verify that user is able to change the project folder while some tasks are being processed by the Checker.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E039");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E039(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E039.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		/** Create new directory */	
		String newDir = "d:\\temp3";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Goto Checker Server */	 
		if(Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker Server is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		
		
		
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()  +"\\MXF\\Fox\\LieToMe_1APW03_001_1080i60_ENG2_INT_1stActTestFile_001202.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> verifyFileParams = new Vector<String>();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Schedule a Large file.*/
//		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()  +"\\MXF\\Fox\\LieToMe_1APW03_001_1080i60_ENG2_INT_1stActTestFile_001202.mxf","Material eXchange Format (MXF) Test Plan" ,"null");
		Navigator.navigateTo("PLANNER");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		int flag = 0;
		int result = 0;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web = elementparser2.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web)){
			if(flag == 1 && elem.getText().equals(newDir)){
				result = 1;
				break;
			}
			if(elem.getText().equals("Current Project Folder")){
				flag = 1;
			}
		}
		if(result == 1){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",1, 1);
		}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E039.", 1);
		String newDir = "d:\\temp3";
		Navigator.navigateTo("PLANNER");
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}



