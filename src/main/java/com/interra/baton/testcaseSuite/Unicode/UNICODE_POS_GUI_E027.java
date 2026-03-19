package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class UNICODE_POS_GUI_E027 {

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
		attributeMap.put("SCENARIO", "<Verify that Baton dump the project "
				+ "report inside newly defined unicode project folder if the newly defined project folder is set as default project folder>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_E027");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public UNICODE_POS_GUI_E027 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_E027.",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Create new directory */	
		String  newDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			newDir = "d:\\뮻호뮻호";
		}
		else{
			newDir = "/Volumes/뮻호뮻호";
		}
		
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
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",0, 1);
		}
		//UNICODE_POS_GUI_E027
		//Verify that Baton dump the project report inside newly defined project folder if the newly defined project folder is set as default project folder.
		// Schedule a file
				Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/GeneratedStreams/AACSSR22050/cow2.aac","Video Test Plan" ,"null");
				// 
				MonitorTask.accessMonitorTask().waitForTaskFinished();
				 flag =0;
				File file1 = new File(newDir);
				if(file1.isDirectory()){
					for(String name : file1.list()){
						if(name.contains("cow2")){
							flag =1;
							break;
						}
					}
				}
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : User is able to change the defualt folder path ", 1, "EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_E027", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String  newDir = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			newDir = "d:\\뮻호뮻호";
		}
		else{
			newDir = "/Volumes/뮻호뮻호";
		}
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
	}

}

