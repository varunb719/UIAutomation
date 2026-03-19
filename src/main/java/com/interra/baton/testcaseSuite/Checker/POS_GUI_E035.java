package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E035 {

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
		attributeMap.put("SCENARIO", "<Verify that user cannot delete the default project folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E035");
		attributeMap.put("SVN_REVISION", "63741");
	}

	public POS_GUI_E035(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E035.", 1);
		/** Create new directory */	
		String newDir = "C:\\Baton\\projects";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			System.out.println("Already exist.");
		}else{
			newFile.mkdir();
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Popup");
		// TODO Pop up message
		int result = 0;
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("ALL",popup)) {
			if(elemObj.getText().trim().equals("Default project folder will not be deleted.")){
				result =1;
				break;
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : User cannot delete the default project folder",
				1, "EQ",result, 1);
		TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on Ok Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "doNothingButton") == 1 ? 1 : 0, 1);
		}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E035 ..... ", 1);
	}

}



