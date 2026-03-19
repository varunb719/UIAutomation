package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_938 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user should be able to rename the Smart Folder name in Unicode characters.>");
		attributeMap.put("JIRA_ID", "BTN-32350");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_938");
		attributeMap.put("SVN_REVISION","94803");
	}

	public SF_A_938(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_938.",1);
		/**Delete all previous smart folders**/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/*** Register Smart Folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		/**Change the Smart folder to Advance mode**/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/**Navigate back to TASKS Page**/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Now Click on More Option**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("threeverticaldots")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on More Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		/**Now Verify for Rename in options dropdown**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj())) {
			if(null != elem.getText() && elem.getText().contains("Rename")) {
				flag = 1;
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Rename Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Rename Option is present when Smart Folder is in Advanced Mode for ADMIN User. ", 1, "EQ", flag, 1);
		/**Enter the name and description for Rename**/
		WebElement popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("name")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking in the textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("Smart_뮻호뮻호");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name is set in Textbox. ", 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Clicking on OK Button**/
		popup= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("renameSf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Rename button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Verify name of Existing smart Folder.**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Folders/SmartFolders")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart folder name element found.", 1);
				if(elem.getText().trim().contains("Smart_뮻호뮻호")) {
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name has been updated. ", 1, "EQ", flag, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_938. ",1);
		Browser.getBrowserInstance().delay(5);
		
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}