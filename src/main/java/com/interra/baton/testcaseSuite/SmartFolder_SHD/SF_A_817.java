package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_817 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that  remaining actions happens , if Move operation fails. -with Copy operation.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_817");
		attributeMap.put("SVN_REVISION","71438");
	}

	public SF_A_817(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_817 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		TLM.accessTLM().addReport("Clicking on navigation bar", 1 , "EQ" ,
				 WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BatonNavigationBar")),1); 
		int report;
		 try{
				WebElement loc = FolderOR.getElement("INPUT_BatonNavigationBar");
				String[] path1 = map.get("Path");
				
				loc.sendKeys(path1[0]);
				loc.sendKeys(Keys.ENTER);
				report=1;
				}
				catch(Exception e){
					
					report=0;
				}
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1, "EQ", report , 1);
		
		
		TLM.accessTLM().addReport("Clicked on check box", 1 , "EQ" ,
						 WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("TestStreams")),1);
		
		
		if(FolderOR.getElement("BTN_RegisterAsSmartFolder").getAttribute("class").equals("regFolderDisabled testplanBtnDisabled")){
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Register smart folder button becomes deactivated when you select folder in Tabular form", 1, "EQ", 1 , 1);
		}
		
		else{
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Register smart folder button becomes deactivated when you select folder in Tabular form", 1, "EQ", 0, 1);	
		}
			       
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_817 ..... ",
						1);
	}

}
