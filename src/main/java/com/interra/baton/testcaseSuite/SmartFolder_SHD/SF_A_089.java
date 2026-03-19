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

public class SF_A_089 {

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
						"<Verify that Baton show the error message if filter name is not defined for post qc filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_089");
		attributeMap
				.put("SVN_REVISION",
						"72055");
	}

	public SF_A_089(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_089 ..... ",
		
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
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "doNothingButton");
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
	   for(WebElement element:ElementParser.accessParser().getListOfElements("option",SuiteBatonPopUp)){
		   System.out.println("The value under the Text is the option i s    "+element.getText());
           if(element.getText().trim().equals("File Properties")){
        	   element.click();
           }
		   
		   
	   }
		
		
		
		
		for(WebElement element:ElementParser.accessParser().getListOfElements("select", SuiteBatonPopUp)){
	     if(element.getAttribute("data-dojo-attach-point")!=null && element.getAttribute("data-dojo-attach-point").equals("actiontypeselect")){
	    	 List<WebElement> list= new ArrayList<WebElement>();
	    	 list=ElementParser.accessParser().getListOfChildElements(element);
	    	 for(WebElement e:list){
                 if(e.getText().trim().equals("Do Nothing")){
                	 e.click();
                	 break;
                 }
	    	 }
	     }
	    }
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "saveBtn");
		SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s=getToolTipMessage(SuiteBatonPopUp);
		if(s.equals("Filter name can't be blank")){
			this.objBrowser.objTLM
    		.addReport("MESS :Check that baton displays error if filter name is not specified..", 1,"EQ",1,1);
	    	return;
		}
		this.objBrowser.objTLM
		.addReport("MESS :Check that baton displays error if filter name is not specified...", 1,"EQ",0,1);
	}
		
	
public String getToolTipMessage(WebElement wb){
		
	String returnMessage="Null";
	List<WebElement> List= new ArrayList<WebElement>();
	List=ElementParser.accessParser().getListOfElements(
			"span",wb);
	for(WebElement element:List){
	    if(null!=element.getAttribute("class") && element.getAttribute("class").contains("tooltiperrorspan") && element.isDisplayed() ){ 	
	    element.click();
	    WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
	    
	     List=ElementParser.accessParser().getListOfElements(
	 			"div",webelement);
	     for(WebElement e: List){
	    	 if(e.getText().trim().equals("Filter name can't be blank")){
	    		 returnMessage=e.getText();
                   return returnMessage;	    		 
	    	 }
	     }
	    }
		}
		return returnMessage;
	}
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_089 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}catch(Exception e){
		
	}
	
	}
}
