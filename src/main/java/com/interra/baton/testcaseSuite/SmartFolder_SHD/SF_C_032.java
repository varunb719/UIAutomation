package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_C_032 {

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
						"<Verify that Baton shows following options under the Actions tab- Move- Copy- Do Nothing- QC In post-QC filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_032");
		attributeMap
				.put("SVN_REVISION",
						"72055");
	}

	public SF_C_032(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_032 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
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
	     * Click on Add Filter in Advance mode of the Smart Folder
	     */
	    SmartFolder.accessSmartFolder().clickonAddFilter(path);
	    WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		//For clicking on label
		SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Post QC");
		List<String> allelement=new ArrayList<String>();
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup("Add Filter - Warning");
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "doNothingButton");
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for(WebElement element:ElementParser.accessParser().getListOfElements("select", SuiteBatonPopUp)){
	     if(element.getAttribute("data-dojo-attach-point")!=null && element.getAttribute("data-dojo-attach-point").equals("actiontypeselect")){
	    	 List<WebElement> list= new ArrayList<WebElement>();
	    	 list=ElementParser.accessParser().getListOfChildElements(element);
	    	 for(WebElement e:list){
	    		 allelement.add(e.getText().trim());
	    	 }
	     }
	    }
	    
	    if(allelement.contains("Move")&& allelement.contains("Copy")&& allelement.contains("Copy Report")
	    		&& allelement.contains("Correct")
	    		&& allelement.contains("Execute Script")
	    		&& allelement.contains("Delete")
	    		&& allelement.contains("Do Nothing")
	    	){
	    	this.objBrowser.objTLM
    		.addReport("MESS :Action combo box is showing the correct options...", 1,"EQ",1,1);
	    	return;
	    }
	    this.objBrowser.objTLM
		.addReport("MESS :Action combo box is showing the correct options...", 1,"EQ",0,1);
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_032 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}catch(Exception e){
		
	}
	
	}
}
