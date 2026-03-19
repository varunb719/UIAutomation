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

public class SF_F_030 {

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
		attributeMap.put("SCENARIO","Verify if smart folder global settings have Move/Delete actions , then process action should be restricted for smart folder linked to virtual smart folder.-for Pre-QC filter.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_030");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_030(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_030 ..... ",
		
						1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String passlocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
	
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_30"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	
		
		
		Navigator.navigateTo("Global Settings");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addPostDefaultButton");
		
		String xpath = "//option[text()='Move']";
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		
		
		int report = WebUtilityNew.accessWebUtilityNew().setElementText((SmartFolderOR.getElement("MOVEPLACEHOLDER_DEFAULTACTION")), passlocation);
		
		
		TLM.accessTLM().addReport(
				" [ REPORT | DefaultSmartFolder ] :Adding the Location for Move........ ", 1, "EQ", report, 1);
		
		
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(popup, "saveBtn");
		
				
				
				map= new TreeMap<String, String[]>();
				map.put("Path",new String[]{path});
				map.put("Name:",new String[]{ "SmartFolderAutomation"});
				
				SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
				  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
					   
					 
					  innemap.put("Filter Name",new String[]{"PREQC"} );
					  outermap.put("Basic Information", innemap);
					  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
					  outermap.put("Criteria selection:", inneMap1);
					  inneMap2.put("Process", new String[]{"Virtual_SF_30"});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
				
					  int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Could not create pre qc filter. Process can not accompany move/delete/rename.");
//				
//						if(SuiteUtility.accessSuiteUtility().verifyToastContent("Could not create pre qc filter. Process can not accompany move/delete/rename.")==1){
//							flag++;	
//							}
						this.objBrowser.objTLM.addReport(
				  				" [ REPORT | Smart Folder ] :MESS :Verify if smart folder global settings have Move/Delete actions , then process action should be restricted for smart folder linked to virtual smart folder.-for Pre-QC filter."
				  						 + " .. ", 1, "EQ", flag, 1);			  
					  
					  
					SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
						
					Navigator.navigateTo("Global Settings");
					
					SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("removePostDefaultButton");
					
						
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_030..... ",
						1);
		/**  Delete Task. */
		
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_30");
			}
			catch(Exception e){
				
			}
		SmartFolder.accessSmartFolder().deleteSmartFolder();
	}
}
