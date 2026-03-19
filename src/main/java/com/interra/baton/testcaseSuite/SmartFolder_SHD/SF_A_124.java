package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_124 {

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
						"<Verify that Baton display the resolution in bracket both for pre-QC and post-QC tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_124");
		attributeMap
				.put("SVN_REVISION",
						"68261");
	}

	public SF_A_124(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_124 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
//		Home.accessHome().batonLogin("admin","admin", 1);
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	       
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	   int flag=0;
	    SmartFolder.accessSmartFolder().clickonAddFilter(path);
	  WebElement  SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	  SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Pre QC");
	  SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, "Video");
		SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, "Resolution");
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", SuiteBatonPopUp)){
			System.out.println("thwe element value is     "+elem.getAttribute("class"));
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("overSelect")&& elem.isDisplayed()){
				
						 WebUtility.accessWebUtility().clickElement(elem);
						 SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
						 for(WebElement e: ElementParser.accessParser().getListOfElements("label", ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj())){
								if(null!=e.getAttribute("title") && e.getAttribute("title").equals("SQCIF (128x96)"))
								{
									flag=1;
									this.objBrowser.objTLM.addReport(
						      				" [ REPORT | Smart Folder ] :MESS : SQCIF (128x96) is present in Pre QC....."
						      						 + " .. ", 1, "EQ", 1, 1);
									break;
								}
								}
			}
		}
		
		if(flag==0){
			this.objBrowser.objTLM.addReport(
      				" [ REPORT | Smart Folder ] :MESS : SQCIF (128x96) is present in Pre QC....."
      						 + " .. ", 1, "EQ", 0, 1);
		}
		//Now for Posrt Qc
		   SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		  SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Post QC");
		  SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup("Add Filter - Warning");
		  WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "doNothingButton");
		  SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, "Video");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, "Resolution");
			SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(WebElement elem: ElementParser.accessParser().getListOfElements("div", SuiteBatonPopUp)){
				if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("overSelect")&& elem.isDisplayed()){
					
							 WebUtility.accessWebUtility().clickElement(elem);
							 SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
							 for(WebElement e: ElementParser.accessParser().getListOfElements("label", ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj())){
									if(null!=e.getAttribute("title") && e.getAttribute("title").equals("SQCIF (128x96)"))
									{
										flag=1;
										this.objBrowser.objTLM.addReport(
							      				" [ REPORT | Smart Folder ] :MESS : SQCIF (128x96) is present in Post QC....."
							      						 + " .. ", 1, "EQ", 1, 1);
										break;
									}
									}
				}
			}
			
			if(flag==0){
				this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS : SQCIF (128x96) is present in Post QC....."
	      						 + " .. ", 1, "EQ", 0, 1);
			}
		
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_124 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
