package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_142 {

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
						"<Verify that Baton shows all the choices of operational pattern, profile and level..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_142");
		attributeMap
				.put("SVN_REVISION",
						"73889");
	}

	public SF_A_142(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_142 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		List<String> operationPattern=new ArrayList<String>();
		operationPattern.add("OP-1a");operationPattern.add("OP-1b");operationPattern.add("OP-1c");
		operationPattern.add("OP-2a");operationPattern.add("OP-2b");operationPattern.add("OP-2c");operationPattern.add("OP-3a");
		operationPattern.add("OP-3b");operationPattern.add("OP-3c");operationPattern.add("OP Atom");operationPattern.add("unknown");
		List<String> level=new ArrayList<String>();
  level.add("1.0");level.add("1.1");level.add("1.2");level.add("1.3");level.add("2.0");level.add("2.1");level.add("2.2");level.add("3.0");level.add("3.1");level.add("3.2");
  level.add("4.0");level.add("4.1");
  level.add("4.2");level.add("5.0");level.add("5.1");level.add("1b");level.add("L0");level.add("L1");level.add("L2");level.add("L3");
  level.add("L4");level.add("L5");level.add("High");level.add("High 1440");level.add("Low");level.add("Main");level.add("Unknown Level");
  
		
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
	    	if(element.getText().equals("Content")){
              element.click();
              break;
	    	}
	    }
		
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERSUBCRITERIA").getElementObj())){
	    	if(element.getText().equals("Operational Pattern")){
              element.click();
              break;
	    	}
	    }
		
		
		
		List<String> alloption=new ArrayList<String>();
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", SuiteBatonPopUp)){
			System.out.println("thwe element value is     "+elem.getAttribute("class"));
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("overSelect")&& elem.isDisplayed()){
				
				 WebUtility.accessWebUtility().clickElement(elem);
				 SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
				 for(WebElement e: ElementParser.accessParser().getListOfElements("label", ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj())){
					 if(e.getAttribute("title")!=null ){
						 alloption.add(e.getAttribute("title"));
					 }
				 
				 
				 
				 
				 
				 }
				 }
				 }
	
		System.out.println("The value of All option is for operation Pattern is     " +alloption);
int compare=0;
		List<String> comparelist=new ArrayList<String>();
		comparelist=SuiteUtility.accessSuiteUtility().comparelist(operationPattern, alloption);
		System.out.println("Compare List id   "+comparelist);
		System.out.println("The size of the compare list is  "+comparelist.size());
		if(comparelist.size()==0){
			compare=1;
		}
		
		
		
		//Now for Profile  

		
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERCRITERIA").getElementObj())){
	    	if(element.getText().equals("Video")){
              element.click();
              break;
	    	}
	    }
		
		SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option",ElementParser.accessParser().processElementAsForm("SMARTFOLDERSUBCRITERIA").getElementObj())){
	    	if(element.getText().equals("Level")){
              element.click();
              break;
	    	}
	    }
		
		
		
		 alloption.clear();
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", SuiteBatonPopUp)){
			System.out.println("thwe element value is     "+elem.getAttribute("class"));
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("overSelect")&& elem.isDisplayed()){
				 WebUtility.accessWebUtility().clickElement(elem);
//				 WebUtility.accessWebUtility().SelectElement_MouseOverSmartFolder(elem);
				 SuiteBatonPopUp=SuiteUtility.accessSuiteUtility().getBatonPopup();
				 for(WebElement e: ElementParser.accessParser().getListOfElements("label", ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj())){
					 if(e.getAttribute("title")!=null ){
						 alloption.add(e.getAttribute("title"));
					 }
				 
				 
				 
				 
				 
				 }
				 }
				 }
		
		System.out.println("The level is allpoint is   "+alloption);
		
		comparelist=new ArrayList<String>();
		comparelist=SuiteUtility.accessSuiteUtility().comparelist(level, alloption);
		System.out.println("Compare List id   "+comparelist);
		System.out.println("The size of the compare list is  "+comparelist.size());
		if(comparelist.size()==0){
			compare=2;
		}
		
		
		
		
	    this.objBrowser.objTLM
			.addReport("MESS :Cross Check Level Golden List With Displayed Level List..", 1,"EQ",compare,2);
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_142 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}catch(Exception e){
		
	}
	
	}
}
