package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E025 {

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
		attributeMap.put("SCENARIO", "<Verify that user can change the project folder of the Checker server using GUI.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E025");
		attributeMap.put("SVN_REVISION", "63741");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E025.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Create new directory */	
		String newDir = "d:\\temp3";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/* Change  Checker Project */
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		/* Validation */
//		int flag = 0;
//		int result = 0;
//		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
//		WebElement web = elementparser2.getElementObj();
//		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web)){
//			if(flag == 1 && elem.getText().equals(newDir)){
//				result = 1;
//				break;
//			}
//			if(elem.getText().equals("Current Project Folder")){
//				flag = 1;
//			}
//		}
//		if(result == 1){
//			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",1, 1);
//		}else{
//			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",0, 1);
//		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E025.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String newDir = "d:\\temp3";
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "OK");
	}

}

