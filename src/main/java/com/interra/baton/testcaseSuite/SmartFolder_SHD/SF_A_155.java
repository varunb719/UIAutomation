package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_155 {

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
						"<Verify that on registering the post-QC filter a alert section should have various type of alert event in the alert list:>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_155");
		attributeMap
				.put("SVN_REVISION",
						"66506");
	}

	public SF_A_155(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_155 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    SmartFolder.accessSmartFolder().clickonAddFilter(path);
	    List<String> alertelem=new ArrayList<String>();
		WebElement e=SuiteUtility.accessSuiteUtility().getBatonPopup();
		SmartFolder.accessSmartFolder().clickonLabel(e, "Post QC");
		WebElement ele=SuiteUtility.accessSuiteUtility().getBatonPopup("Add Filter - Warning");
		WebUtility.accessWebUtility().selectPopupFormButton(ele, "doNothingButton");
		SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", ElementParser.accessParser().processElementAsForm("ALERTLIST").getElementObj())){
			alertelem.add(element.getText());
		}
		System.out.println("The Size of the list is   "+alertelem.size());
		System.out.println("The list is    "+alertelem);
				
		if(alertelem.size()==11  && alertelem.contains("Filter matches") && alertelem.contains("File copy or move starts")
				&& alertelem.contains("File copy or move ends") && alertelem.contains("Report is copied")&& alertelem.contains("Correction Started")
				&& alertelem.contains("Correction Finished") && alertelem.contains("Script Execution Started") && alertelem.contains("Script Execution Completed")
				&& alertelem.contains("File Deleted") && alertelem.contains("Post QC Action Failed")
				){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : on registering the Post-QC filter,  alert list should have various type of alert in the alert list:...."
	  						 + " .. ", 1, "EQ", 1, 1);
			return;
		}
		
	    
	    
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : on registering the Post-QC filter,  alert list should have various type of alert in the alert list:...."
	  						 + " .. ", 1, "EQ", 0, 1);
		   
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_155 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	
	}

}
