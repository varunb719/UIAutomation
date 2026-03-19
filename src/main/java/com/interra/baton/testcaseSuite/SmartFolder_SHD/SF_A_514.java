package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_514 {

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
						"<Verify that if user deletes all the pre-QC and post QC filters, then the message �No filter is configured� would appear again and the smart folder icon would get changed..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_514");
		attributeMap
				.put("SVN_REVISION",
						"67516");
	}

	public SF_A_514(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_514 ..... ",
		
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
	    
	    TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		 
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Audio", new String[]{"Number of Audio tracks","is","4"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Delete", new String[]{});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		   
		   
		   SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		   SmartFolder.accessSmartFolder().openSmartFolder(path);
		   Browser.getBrowserInstance().delay(10);
		   ElementParser elementparser = ElementParser.accessParser().processElementAsForm("PREFILTERSLIST");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow("File Name", null) != -1){
					objTable.getCellInstance(0, 0).click();
					break;
				
				}
			}
			elementparser = ElementParser.accessParser().processElementAsForm("POSTQCFILTERLIST");
			wb = elementparser.getElementObj();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow("Number of Audio tracks", null) != -1){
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
		   
	    SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_514 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
	}
}
