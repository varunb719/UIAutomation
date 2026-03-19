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

public class SF_F_039 {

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
		attributeMap.put("SCENARIO","Verify that in orignal Smart Folder , QC action can be combined only with Process");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_039");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_039(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_039 ..... ",
		
						1);
		
		
			
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		
		
		/**
	     * Adding the Pre QC condition
	     */
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_39"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		
		  			innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_39"});
				   outermap.put("VirtualSmartFolder", innemap4);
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
				  innemap4= new TreeMap<String, String[]>();
				  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_39"});
				  outermap.put("VirtualSmartFolder", innemap4);
				  innemap.put("Filter Name",new String[]{"POSTQC"});
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Copy",new String[]{movelocation});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
				  
				  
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
		 
//				    Again opening Post QC filter of the smart folder to verify plus button
				    
					  Navigator.navigateTo("Smart Folders");
				   SmartFolder.accessSmartFolder().openSmartFolder(path);
				    
				String xpath = "//a[text()='PREQC']";
				int report = WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter PREQC",1, "EQ", report, 1);
				    
					
				SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
					
					
				WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PLUSICON_PERFORMTHESEACTION_ADVANCEMODE"));
				
				
				if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='in virtual smart folder ']//preceding::select[1]//option")).size()>1){
					
					TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Verify that in orignal Smart Folder , QC action can be combined only with Process",1, "EQ", 0, 1);
					
				}
				else{
					
					TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Verify that in orignal Smart Folder , QC action can be combined only with Process",1, "EQ", 1, 1);
					
				}
				
				
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_039..... ",
						1);
		/**  Delete Task. */
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}
		catch(Exception e){
			
		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_39");
	}
}
