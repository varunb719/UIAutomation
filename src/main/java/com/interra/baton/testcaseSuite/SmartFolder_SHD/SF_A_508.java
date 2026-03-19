package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_508 {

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
						"<Verify that if a test plan is associated with default action of a smart folder,then at the time of deleting that test plan, Baton shows a warning message containing the smart folder name....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_508");
		attributeMap
				.put("SVN_REVISION",
						"72996");
	}

	public SF_A_508(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_508 ..... ",
		
						1);
//		Testplan.accessTestplan().copyTestplan("QuickTime MP4 Test Plan","Copy of QuickTime MP4 Test Plan","OK");
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("QuickTime MP4 Test Plan", "Copy of QuickTime MP4 Test Plan");
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 
		 TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"External Essence","is","true"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Delete", new String[]{});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  /**
		   * Now Adding the Default Pre QC
		   */
		  
		   outermap=new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap1.put("QC", new String[]{"Copy of QuickTime MP4 Test Plan"});
		   outermap.put("Perform these actions:", inneMap1);
		   SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Pre QC");
		  
//		  Browser.getBrowserInstance().delay(2);
			SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
//			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(wb,"Copy of QuickTime MP4 Test Plan","CheckBox","ON","Backward");
			Testplan.accessTestplan().selectBasicAction("Delete");
			int flag=0;
			WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
			for(WebElement elem:ElementParser.accessParser().getListOfElements("div",webelementpop)){
				if(elem.getText().trim().equals("Are you sure that you want to delete 1 Test Plan(s) permanently?Associated Smart Folders and Test Plan alerts will be inactivated.")){
					flag=1;
					break;
				}
			}
			
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Correct alert is displayed on deleting the test plan ......................."
	  						 + " .. ", 1, "EQ", flag, 1);
		  
	
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_508 ..... ",
						1);
		/**  Delete Task. */
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){
			
		}
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copy of QuickTime MP4 Test Plan");
	}
}
