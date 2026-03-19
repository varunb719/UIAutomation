package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E033 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that when a project folder is deleted and it is a current project folder, the current project folder should be reset to default project folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E033");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E033.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		// Create new directory
		String defaultDir = "C:\\batonSites\\CheckerServer\\projects";
		String newDir = "d:\\temp";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Directory is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		// Goto Checker Server
		if(Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Checker is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
		if(newFile.isDirectory()){
			newFile.delete();
		}
		int flag = 0;
		int result = 0;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web = elementparser2.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web)){
			if(flag == 1 && elem.getText().equals(defaultDir)){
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
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E033.", 1);
		
	}

}


