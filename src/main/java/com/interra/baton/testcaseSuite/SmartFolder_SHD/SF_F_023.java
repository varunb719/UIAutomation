package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_023 {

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
		attributeMap.put("SCENARIO","Verify that Process option should not be present in Smart Folder Global settings page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_023");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_023(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_023 ..... ",
		
						1);
		
		
			
		Navigator.navigateTo("Global Settings");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addPreDefaultButton");
		 int flag=0;
		 String xpath = "//option[text()='Process']";
		 try{
				
				Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			}
			catch(Exception e){
				flag=1;
			}
			TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] :Process option should not be present in Smart Folder Global settings page for Add pre QC action.  ",1, "EQ", flag, 1);
			
		
		
		 xpath = "//input[@data-dojo-attach-point='cancelBtn']";
		
		 WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		 
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addPostDefaultButton");
			
		
			 xpath = "//option[text()='Process']";
			 flag=0;
			try{
				
				Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			}
			catch(Exception e){
				flag=1;
			}
			
			
			
				
				TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] :Process option should not be present in Smart Folder Global settings page for Add POST QC action.  ",1, "EQ", flag, 1);
				
			
			
			 xpath = "//input[@data-dojo-attach-point='cancelBtn']";
			
			 WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_023..... ",
						1);
		/**  Delete Task. */
			
	}
}
