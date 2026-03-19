package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_E_009 {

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
						"Check that drop down of cores per task in SF does not shows more than the allowed cores limit.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_009");
		attributeMap
				.put("SVN_REVISION",
						"72853");
		attributeMap.put("Edition", "NotSL8");
	}

	public SF_E_009(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_008, SF_E_009 ..... ",
		
						1);
		
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		  //Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		  Checkers.accessCheckers().editCheckerCoreUsingAPI(checkerCoreMap);
		
		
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
	    
	    //Now changing the allocated Core 
	  
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
//		Browser.getBrowserInstance().delay(5);
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
	    
	    SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(path);
//		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		outerloop:
//		for(WebElement element:ElementParser.accessParser().getListOfElements("div",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("settingsicon") &&null!=element.getAttribute("data-dojo-attach-point")
//					&& element.getAttribute("data-dojo-attach-point").equals("settingsBtn")){
//				TLM.accessTLM()
//				.addReport(
//						" [ REPORT | Testcase ] : Clicking done on  Setting Page  of "
//								 + " Smart folder  .. ",
//						1,
//						"EQ",
//						WebUtility.accessWebUtility()
//								.clickElement(element) == 1 ? 1 : 0, 1);
//            break outerloop;
//			}
//		}
		WebElement element1 = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element1).build().perform();
		
		
      Browser.getBrowserInstance().delay(1);
//      WebElement editelement=ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
//      outerloop:
//  		for(WebElement element:ElementParser.accessParser().getListOfElements("button",editelement)){
//  			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("editBtnEnabled") &&null!=element.getAttribute("data-dojo-attach-point")
//  					&& element.getAttribute("data-dojo-attach-point").equals("editSettingsButton")){
//  				TLM.accessTLM()
//  				.addReport(
//  						" [ REPORT | editSetting ] : Clicking done on  Edit Setting Button    "
//  								 + " Smart folder  .. ",
//  						1,
//  						"EQ",
//  						WebUtility.accessWebUtility()
//  								.clickElement(element) == 1 ? 1 : 0, 1);
//              break outerloop;
//  			}
//  		}
	    
      /**SF_E_009 - Check that drop down of cores per task in SF does not shows more than the allowed cores limit.*/
      
      WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));
      
      ArrayList<WebElement> optionslist = new ArrayList<>(); 
      WebElement editelement=ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
       for(WebElement elem:ElementParser.accessParser().getListOfElements("select",editelement)){
    	   if(null!=elem.getAttribute("data-dojo-attach-point") &&elem.getAttribute("data-dojo-attach-point").equals("editcorespertask")){
    		   for(WebElement inner:ElementParser.accessParser().getListOfElements("option",elem)){
    			   optionslist.add(inner);
    		   }
    	   }
       }
	    
       this.objBrowser.objTLM
		.addReport(" [Report::MonitorTask] : drop down of cores per task in SF does not shows more than the allowed cores limit. .......", 1,"EQ",optionslist.size()==2?1:0,1);
	    
	    
	   
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_009 ..... ",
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
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		//Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		 Checkers.accessCheckers().editCheckerCoreUsingAPI(checkerCoreMap);
		
	
	
	}
}
