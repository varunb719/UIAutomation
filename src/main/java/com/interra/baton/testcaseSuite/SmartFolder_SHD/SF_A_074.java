package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_074 {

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
						"<Verify that user can cancel select a destination folder when user choose the option �Copy� in post QC filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_074");
		attributeMap
				.put("SVN_REVISION",
						"66418");
	}

	public SF_A_074(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_074 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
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
		  inneMap2.put("Copy", new String[]{});
		  outermap.put("Perform this action", inneMap2);
		  this.objBrowser.setAPIStepMark(11);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  WebElement element=SuiteUtility.accessSuiteUtility().getBatonPopup();
		  for(WebElement elemet:ElementParser.accessParser().getListOfElements("input", element)){
			  System.out.println("The Value under the Test is  "+elemet.getAttribute("data-dojo-attach-point"));
			  if(null!=elemet.getAttribute("data-dojo-attach-point") && elemet.getAttribute("data-dojo-attach-point").equals("browseBtn")){
				  TLM.accessTLM()
					.addReport(
							" [ Folders | Click on Browser Button ] : "
									+ "Clicking done on the Browser Button while Adding location values in the Smart Folder .. ",
							1,
							"EQ",
							WebUtility.accessWebUtility().clickElement(elemet) == 1 ? 1 : 0, 1);
				  break;
			  }
		  }
		  
		  
		  
		  WebElement SuiteBatonPopUpLocation = SuiteUtility.accessSuiteUtility()
					.getBatonPopup("Select a folder");
		  for(WebElement ele:ElementParser.accessParser().getListOfElements("span", SuiteBatonPopUpLocation)){
			  System.out.println("The Value under the Test of location   "+ele.getAttribute("data-dojo-attach-point"));
			  if(null!=ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").equals("closeButtonNode")){
				  TLM.accessTLM()
					.addReport(
							" [ Folders | Click on Browser Button ] : "
									+ "Clicking done on the Close Button of the Pop up while Adding location values in the Smart Folder .. ",
							1,
							"EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				  break;
			  }
		  }
		  
		  WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility()
					.getBatonPopup();
			TLM.accessTLM()
					.addReport(
							" [ Folders | Click on Add Button ] : "
									+ "Clicking done on the Add Button while Adding All the values in the Smart Folder .. ",
							1,
							"EQ",
							WebUtility.accessWebUtility().selectPopupFormButton(
									SuiteBatonPopUp, "saveBtn") == 1 ? 1 : 0, 1);
			
			
		
			WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
			String s=this.getToolTipMessage(webelement);
			int flag=0;
			System.out.println("The Value of the String is     "+s);
			if(s.equals("Folder location can't be blank")){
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
		    	 if(e.getText().trim().equals("Folder location can't be blank")){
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_074 ..... ",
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
