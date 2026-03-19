package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_510 {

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
						"<Verify that Baton shows the message �No filter is configured� if there is no pre-QC or post-QC filter associated with it...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_510");
		attributeMap
				.put("SVN_REVISION",
						"67516");
	}

	public SF_A_510(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_510 ..... ",
		
						1);
		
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
		
	    
	    SmartFolder.accessSmartFolder().gotoSmartFolderPage();
	    Browser.getBrowserInstance().delay(10);
//		for (WebElement element:ElementParser.accessParser().getListOfElements(
//				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
//			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
//				element.click();
//				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
//			}
//		}
		//To Check in Master need to do it as 
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("upButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Up button in header Section", 1);   
			}
		}
		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
		for(WebElement element: ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("Post QC Filters (Applied in the order shown)")){
				element.click();
				break;
			}
		}
		int flag=0;
		WebElement element= ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement e:ElementParser.accessParser().getListOfElements("div",element)){
			if(e.getText().equals("No filters found.")  && e.getAttribute("class")!=null && e.getAttribute("class").equals("dgrid-no-data")){
				flag+=1;
			}
		}
		
	    
	    if(flag==2){
		this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS :�No filter is configured� if there is no pre-QC or post-QC filter associated with it..."
							 + " .. ", 1, "EQ", 1, 1);
		return;
	    }
	    
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :�No filter is configured� if there is no pre-QC or post-QC filter associated with it..."
						 + " .. ", 1, "EQ", 0, 1);
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_510 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
	}
}
