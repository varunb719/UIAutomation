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

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_055 {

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
		attributeMap.put("SCENARIO","Verify list of settings not present for Virtual Smart Folders.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_F_055");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_055(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_055 ..... ",
		
						1);
		
		
	
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_55"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
	    Navigator.navigateTo("Virtual Smart Folders");
	    SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_55");
	    
	    
	    WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		
		
		int report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));
		
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
		
		String xpath = "//th[normalize-space(text())='Ignore sub-folders']"; 
		String xpath1 = "//th[normalize-space(text())='Execute pre-qc action after the file is fully written']"; 
		String xpath2 = "//th[normalize-space(text())='Ignore subfolder scanning, if error occurs during scan of subfolder']"; 
		String xpath3 = "//th[normalize-space(text())='Maximum number of parallel content info runs']"; 
		String xpath4 = "//th[normalize-space(text())='Scan smart folder between']"; 
		
		
		int flag =0;
		
		if(objBrowser.getDriverInstance().findElements(By.xpath(xpath)).size()!=0
				|| objBrowser.getDriverInstance().findElements(By.xpath(xpath1)).size()!=0
				|| objBrowser.getDriverInstance().findElements(By.xpath(xpath2)).size()!=0
				|| objBrowser.getDriverInstance().findElements(By.xpath(xpath3)).size()!=0
				|| objBrowser.getDriverInstance().findElements(By.xpath(xpath4)).size()!=0){
			flag++;
		}
						this.objBrowser.objTLM.addReport(
				  				" [ REPORT | Smart Folder ] :MESS :The particular settings are not present in the virtual smart folder setting"
				  						 + " .. ", 1, "EQ", flag, 0);			  
					  
						
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_055..... ",
						1);
		/**  Delete Task. */
		
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_55");
			}
			catch(Exception e){
				
			}
		
	}
}
