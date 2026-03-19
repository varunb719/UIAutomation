package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_C_027 {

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
						"<Verify that user can delete any Pre-QC filter..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_027, SF_A_521");
		attributeMap
				.put("SVN_REVISION",
						"66418");
	}

	public SF_C_027(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_027 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";   
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
	
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Copy", new String[]{moveLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		  SmartFolder.accessSmartFolder().openSmartFolder(path);
		  
		  
		  ElementParser elementparser = ElementParser.accessParser().processElementAsForm("PREFILTERSLIST");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow("File Name", null) != -1){
					objTable.getCellInstance(0, 0).click();
					break;
				
				}
			}
		 
		for(WebElement element:ElementParser.accessParser().getListOfElements("button",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("deleteFilterButton")){
				WebUtility.accessWebUtility().clickElement(element);
				break;
			}
		}
		
		 /*SF_A_521 - Start*/
		  
		  int result = SuiteUtility.accessSuiteUtility().verifyToastContent("Filters(s) deleted");
		  this.objBrowser.objTLM.addReport("MESS :Correct message appears when PREQC Filter is deleted ", 1,"EQ",result,1);
		  
		  /*SF_A_521 - End*/	
		
		
		elementparser = ElementParser.accessParser().processElementAsForm("PREFILTERSLIST");
		 wb = elementparser.getElementObj();
		 int flag = 0;
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			Table objTable = new Table(tableElem);
			if (objTable.getElementRow("File Name", null) == -1){
				objTable.getCellInstance(0, 0).click();
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is deleted ......"
		  						 + " .. ", 1, "EQ", 1, 1);
				flag=1;
				
			
			}
		}
		
		
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is deleted ......"
  						 + " .. ", 1, "EQ", flag, 1);
	}
		
	 
	
	
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_027 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){
			
		}
	
	}

}
