package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A022 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that smart folder registered from shared content location would be case sensitive.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A022");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A022(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A022 ..... ", 1);

		//To register the smart folder.
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\Smart_upgrade";
		TreeMap<String, String[]> sf_map= new TreeMap<String, String[]>();
		sf_map.put("Path",new String[]{path});
		sf_map.put("Name:",new String[]{ "POS_GUI_A022"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(sf_map);
		
		//To check if the smart folder is registered successfully.
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		int flag = 0 , flag1 = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("ALL", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(elm.getText().contains("POS_GUI_A022")){
				flag = 1;
			}
			if(elm.getText().contains(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\Smart_upgrade")){
				flag1 = 1;
			}
		}
	
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A022 ] : Smart folder registered successfully and path shown as mixed of small and capital ........ ", 1, "EQ", (flag ==1 && flag1 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A022 ..... ", 1);
		String path[] = {SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "\\BatonDump\\WatchDump\\Smart_upgrade" };
		SmartFolder.accessSmartFolder().deleteSmartFolder(path, 1);

	}
}