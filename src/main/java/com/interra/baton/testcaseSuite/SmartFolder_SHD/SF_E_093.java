package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_093 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"Verify that tool-tip message This setting is not applicable for reference file transfers should be shown for Don't overwrite the files at destination during file transfer");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_E_093");
		attributeMap
				.put("SVN_REVISION",
						"72734");
	}

	public SF_E_093(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_093 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	
	
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
			
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));
	
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
		
		String xpath = "//div[@title='This setting is not applicable for reference file transfers.']";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		if(elem.isDisplayed()){
			
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Tool tip with the given messgae is visible " , 1, "EQ", 1, 1);
			
		}
		else{
			
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Tool tip with the given messgae is visible" , 1, "EQ", 0, 1);
			
		}
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_088..... ",
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			
			}
			catch(Exception e){
				
			}
	}
}
