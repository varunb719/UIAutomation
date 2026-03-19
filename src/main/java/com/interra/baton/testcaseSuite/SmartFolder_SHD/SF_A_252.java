package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_252 {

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
						"<Verify that Baton shows the text applied in the order shown in both pre-QC and post-QC filter'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_252");
		attributeMap
				.put("SVN_REVISION",
						"73964");
	}

	public SF_A_252(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_252 ..... ",
		
						1);
		
		String path=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
			}
		else{
				path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
			}	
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
	     * No need to Ignore sub-folder as by default the parameter is OFF 
	     */
	    
	    
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");

		Browser.getBrowserInstance().delay(10);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("HEADER_SETTING")
								.getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(
							"dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport(
								"MESS : Home | Click on Right Side Drop Down button in header Section",
								1);
			}
		}
		// To Check in Master need to do it as
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("HEADER_SETTING")
								.getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(
							"upButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport(
								"MESS : Home | Click on Right Side Up button in header Section",
								1);
			}
		}
		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"span",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().equals(
					"Post QC Filters (Applied in the order shown)")) {
				element.click();
				break;
			}
		}
int flag=0;
		//now checking it again to validate the Test case ID 
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"span",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().equals(
					"Post QC Filters (Applied in the order shown)")) {
				flag=2;
			break;
			}
			
			if (element.getText().equals(
					"Pre QC Filters (Applied in the order shown)")) {
				flag=1;
			
			}
		}
		
		
this.objBrowser.objTLM
.addReport(" [Report::SmartFolder] : In the heading of filter name,  Baton would show the text <(applied in the order shown)>.", 1,"EQ",flag,2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_252 ..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
