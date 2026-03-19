package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_C_007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int flag = 0;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton shows following options under the Actions tab- Move- Copy- Do Nothing- QC In pre-QC filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_007, SF_C_010");
		attributeMap
				.put("SVN_REVISION",
						"72929");
	}

	public SF_C_007(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_007, SF_C_010 ..... ",
		
						1);
		/*Register Smart Folder*/
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{"SmartFolderAutomation"});
	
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
	    WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		//For clicking on label
		SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Pre QC");
		List<String> allelement=new ArrayList<String>();
		WebElement move = null;
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for(WebElement element:ElementParser.accessParser().getListOfElements("select", SuiteBatonPopUp)){
	     if(element.getAttribute("data-dojo-attach-point")!=null && element.getAttribute("data-dojo-attach-point").equals("actiontypeselect")){
	    	 List<WebElement> list= new ArrayList<WebElement>();
	    	 list=ElementParser.accessParser().getListOfChildElements(element);
	    	 for(WebElement e:list){
	    		 if(e.getText().equals("Move")){
	    			 move = e;
	    		 }
	    		 allelement.add(e.getText().trim());
	    	 }
	     }
	    }
	    
	    if(allelement.contains("QC")&& allelement.contains("Profile")&& allelement.contains("Move")
	    		&& allelement.contains("Copy")
	    		&& allelement.contains("Execute Script")
	    		&& allelement.contains("Delete")
	    		&& allelement.contains("Do Nothing")
	    	){
	    	flag = 1 ;
	    }
	    
	    this.objBrowser.objTLM
		.addReport("MESS :Action combo box is showing the correct options...", 1,"EQ",flag,1);
	    
	    move.click();
	    
	    SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopupNew();
	    for(WebElement elem : SuiteBatonPopUp.findElements(By.tagName("input")))
		{		
		if (null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("browseBtn")) {
						TLM.accessTLM().addReport(
								" [ REPORT | Testcase ] : Clicked on the browse button  ", 1, "EQ",
								WebUtilityNew.accessWebUtilityNew().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
			
		}
	    
	    
	    SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopupNew("Select a folder");
	    for(WebElement elem : SuiteBatonPopUp.findElements(By.tagName("input")))
		{		
		if (null!=elem.getAttribute("value") && elem.getAttribute("value").equals("Cancel")) {
						TLM.accessTLM().addReport(
								" [ REPORT | Testcase ] : Clicked on the Cancel button  ", 1, "EQ",
								WebUtilityNew.accessWebUtilityNew().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
			
		}
	    
	    Browser.getBrowserInstance().delay(5);
	    SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopupNew("Select a folder");
	    
	    TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Clicked on the browse button  ", 1, "EQ",
				SuiteBatonPopUp==null ? 1 : 0, 1);
	    
	    
	    
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_007 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}catch(Exception e){
		
	}
	
	}
}
