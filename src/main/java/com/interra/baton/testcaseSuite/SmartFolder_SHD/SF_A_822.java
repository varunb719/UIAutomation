package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_822 {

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
						"<Verify that Baton should report an Error while specifying Move location in smart folder Pre QC And Post QC filter if location don't have write access..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_822");
		attributeMap
				.put("SVN_REVISION",
						"66418");
	}

	public SF_A_822(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_822 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
	    String noreadwritepermissionlocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/NO_READ_WRITE_PERMISSION";
	    
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"MovePREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{noreadwritepermissionlocation});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  WebElement element=SuiteUtility.accessSuiteUtility().getBatonPopup();
			
			
		
		WebElement webelement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s=this.getToolTipMessage(webelement);
		int flag=0;
		System.out.println("The Value of the String is     "+s);
		if(s.equals("Selected location does not have write permission")){
			flag+=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] :Check that baton displays error if filter name is not specified............."
						 + " .. ", 1, "EQ",flag, 1);
	
	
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
		    	 if(e.getText().trim().equals("Selected location does not have write permission")){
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_822 ..... ",
						1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}catch(Exception e){
				
			}
	}

}
