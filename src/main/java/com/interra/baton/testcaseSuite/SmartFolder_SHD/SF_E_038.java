package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_E_038 {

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
						"<Verify that a new setting 'Scan smart Folder between' is added in smart folder. '.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_038");
		attributeMap
				.put("SVN_REVISION",
						"72853");
	}

	public SF_E_038(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_038 ..... ",
		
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
	    
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		Browser.getBrowserInstance().delay(5);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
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
//		
//      Browser.getBrowserInstance().delay(1);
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
		
		 WebElement element1 = SmartFolderOR.getElement("SMART_MENU");
			Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			actions.moveToElement(element1).build().perform();
			
			WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));
			
			  SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
	    int flag=0;
       WebElement editelement=ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
       for(WebElement elem:ElementParser.accessParser().getListOfElements("th",editelement)){
    	   if( elem.getText().equalsIgnoreCase("Scan smart folder between")){
    		   flag=1;
    		   break;
    		   
    	   }
       }
	    
       this.objBrowser.objTLM
		.addReport(" [Report::MonitorTask] : Scan smart folder between is added in settings option.. .......", 1,"EQ",flag,1);
	    
	    flag=0;
	    for(WebElement elem:ElementParser.accessParser().getListOfElements("label",editelement)){
	    	   if( elem.getText().trim().equalsIgnoreCase("From")){
	    		   flag=1;
	    		   break;
	    		   
	    	   }
	       }
	    this.objBrowser.objTLM
		.addReport(" [Report::MonitorTask] : From option is present Scan smart folder between is added in settings option.. .......", 1,"EQ",flag,1);
	    flag=0;
	    for(WebElement elem:ElementParser.accessParser().getListOfElements("label",editelement)){
	    	   if( elem.getText().trim().equalsIgnoreCase("To")){
	    		   flag=1;
	    		   break;
	    		   
	    	   }
	       }
	    this.objBrowser.objTLM
		.addReport(" [Report::MonitorTask] : To option is present Scan smart folder between is added in settings option.. .......", 1,"EQ",flag,1);
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_038 ..... ",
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
	
	
	}
}
