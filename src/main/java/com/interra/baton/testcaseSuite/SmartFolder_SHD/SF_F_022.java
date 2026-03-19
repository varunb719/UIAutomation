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
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_022 {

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
		attributeMap.put("SCENARIO","Verify that user is not able to set Process action for smart folder having Delete action.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_F_022");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_022(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_022 ..... ",
		
						1);
		
		
			
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
	
		
	
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		 
		  TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		  	map= new TreeMap<String, String[]>();
			map.put("Path",new String[]{path});
			map.put("Name:",new String[]{ "SmartFolderAutomation"});
			
			SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		 
				   outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   innemap= new TreeMap<String, String[]>();
				   inneMap1= new TreeMap<String, String[]>();
				   inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"PREQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			
				  
				  
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  innemap= new TreeMap<String, String[]>();
				  inneMap1= new TreeMap<String, String[]>();
				  inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"POSTQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Delete", new String[]{});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
				  
				  	map= new TreeMap<String, String[]>();
					map.put("Name",new String[]{"Virtual_SF_022"});
					map.put("Description",new String[]{ "Virtual Smart Folder"});
				    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
				  
		 
//				    Again opening Post QC filter of the smart folder to verify plus button
				    
				   SmartFolder.accessSmartFolder().gotoSmartFolderPage(); 
				   SmartFolder.accessSmartFolder().openSmartFolder(path);
				    
				String xpath = "//a[text()='POSTQC']";
				int report = WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter POSTQC",1, "EQ", report, 1);
				    
					
				SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
					
					
				Boolean status  = SmartFolderOR.getElement("PLUSICON_PERFORMTHESEACTION_ADVANCEMODE").isDisplayed();
				
				
				TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : user is not able to set Process action for smart folder having Delete action. ",1, "EQ", status==true?0:1, 1);
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_022..... ",
						1);
		/**  Delete Task. */
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}
		catch(Exception e){
			
		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_022");
	}
}
