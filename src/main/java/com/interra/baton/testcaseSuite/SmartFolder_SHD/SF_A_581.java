package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_581 {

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
						"<Verify that new user created E-mail templates are diaplyed in Smart folder Alerts.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_581");
		attributeMap
				.put("SVN_REVISION",
						"72929");
	}

	public SF_A_581(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_581 ..... ",
		
						1);

Alerts.accessAlerts().addEmailAlertTemplate("SF_A_581");
		
		
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	   
		  List<String> childelemt=new ArrayList<String>();
		  SmartFolder.accessSmartFolder().clickonAddFilter(path);
		  WebElement SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup();
			//For clicking on label
		  SmartFolder.accessSmartFolder().clickonLabel(SuiteBatonPopUp, "Pre QC");
		  WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "configureBtn");
		  SuiteBatonPopUp= SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Alert Details");
		  for(WebElement elem:ElementParser.accessParser().getListOfElements("select",SuiteBatonPopUp)){
			  if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("emailbox")){
				  
				  List<WebElement> weblist=new ArrayList<WebElement>();
				  weblist=ElementParser.accessParser().getListOfChildElements(elem);
				  for(WebElement e:weblist){
					  childelemt.add(e.getText());
				  }
			  }
		  }
		 
		  
		System.out.println("The list of the element  "+childelemt);
		if(childelemt.contains("SF_A_581")){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Verify that a field E-mail template is displayed and all the registered E-mail templates  are being displayed in the drop down........................"
	  						 + " .. ", 1, "EQ", 1, 1);
		return;
		}
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Verify that a field E-mail template is displayed and all the registered E-mail templates  are being displayed in the drop down...................."
  						 + " .. ", 1, "EQ", 0, 1);
		
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_581 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}catch(Exception e){
				
			}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		List<String> array = new ArrayList<String>();
		array.add("SF_A_581");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
	
	}

}
