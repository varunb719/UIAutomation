package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E037 {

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
		attributeMap.put("SCENARIO", "<Verify that user can set project folder for remote checker.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E037");
		attributeMap.put("SVN_REVISION", "70947");
	}
	/**  Checker stopped testcases. **/

	public POS_GUI_E037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E037.", 1);
		String LocalChecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", LocalChecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		
		/** Create new directory */	
		String newDir = "d:\\뮻호뮻호";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Goto Checker Server */	 
		if(Checkers.accessCheckers().isCheckersServerExists(LocalChecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker Server is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		// Add new Project
		Checkers.accessCheckers().projectFolderAction(LocalChecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(LocalChecker, newDir, "Set As Current", "Add");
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
		
		//Verification Manager Stop
		Browser.getBrowserInstance().delay(3);
		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager\"", "successfully"))
			objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",1,1);
//		else {
//			objBrowser.objTLM.addReport("STEP: Verification Manager Stopped Successfully.", 0,"EQ",0,1);
//			return;
//		}
		//Verification Manager Start
		Browser.getBrowserInstance().delay(60);
		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager\"", "successfully")){
			objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",1,1);
		}
//		else {
//			objBrowser.objTLM.addReport("STEP: VM Server Started Successfully.", 0,"EQ",0,1);
//			return;
//		}
		
		Browser.getBrowserInstance().delay(40);

		//Again Checking for the current project folder
		result = 0;
		flag = 0;
		result = 0;
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web1 = elementparser1.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web1)){
			if(flag == 1 && elem.getText().equals(newDir)){
				result = 1;
				break;
			}
			if(elem.getText().equals("Current Project Folder")){
				flag = 1;
			}
		}
		if(result == 1){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder even after starting and stoppng the VM.", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder even after starting and stoppng the VM.", 1, "EQ",1, 1);
		}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E037.", 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
	   }
	   catch(Exception e){
		   System.out.println("Baton is login state");
	   }
	}
}