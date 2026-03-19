package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_873 {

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
						"<Verify that the error is listed in Smart folder Post QC action and works fine...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_873");
		attributeMap
				.put("SVN_REVISION",
						"73889");
	}

	public SF_A_873(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_873 ..... ",
		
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
	    WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		//For clicking on label
		SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Post QC");
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup("Add Filter - Warning");
		for(WebElement elemet:ElementParser.accessParser().getListOfElements("input",SuiteBatonPopUp)){
			System.out.println("The value of the data dojo object is   "+elemet.getAttribute("data-dojo-attach-point"));
			if(null!=elemet.getAttribute("data-dojo-attach-point") && elemet.getAttribute("data-dojo-attach-point").equals("doNothingButton")){
				elemet.click();
				break;
			}
		}
		
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERCRITERIA").getElementObj())){
	    	if(element.getText().equals("QC Options")){
              element.click();
              break;
	    	}
	    }
		
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERSUBCRITERIA").getElementObj())){
	    	if(element.getText().equals("Errors")){
              element.click();
              break;
	    	}
	    }
		
		
		
		List<String> alloption=new ArrayList<String>();
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", SuiteBatonPopUp)){
			System.out.println("thwe element value is     "+elem.getAttribute("class"));
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("overSelect")&& elem.isDisplayed()){
				
				 WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				 break;
//				 SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
//				 for(WebElement e: ElementParser.accessParser().getListOfElements("label", ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj())){
//					 if(e.getAttribute("title")!=null ){
//						 alloption.add(e.getAttribute("title"));
//					 }
//				 }
				 }
				 }
	
		
		
		
		int compare =0;

		String xpath = "//label[@title='Loudness(ARIB)']";
		
		if(objBrowser.getDriverInstance().findElement(By.xpath(xpath)).isDisplayed()){
			compare=1;
		}
		
		this.objBrowser.objTLM
			.addReport("MESS :Cross Check Level Golden List With Displayed Level List..", 1,"EQ",compare,1);
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_873 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}catch(Exception e){
		
	}
	
	}
}
