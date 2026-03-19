package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_A_028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that icon gets changes when user unset some folder from Smart folder..>");
		attributeMap.put("JIRA_ID", "BTN-8758");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_028");
		attributeMap
				.put("SVN_REVISION",
						"73314");
	}

	public SF_A_028(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_028 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2");
                web.sendKeys(Keys.ENTER);
		break;
			}	        
		}	      
		 int flag = 0;
		   
		
		 Browser.getBrowserInstance().delay(5);
		 outerloop:  
		 for(WebElement element:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
		    	if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dijitInline dijitIcon dijitTreeIcon dijitFolderClosedSmart")){
		    		flag+=1;
		   break outerloop;
		    		
		    	}
		    }
				
		 this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : Icon of the folder get changed when user register the folder as smart folder...... ", 1, "EQ", flag, 1);
		
	
	//Now delete a smart Folder
		 try{
				SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
				}
				catch(Exception e){
					
				}
		 Folders.accessFolders().gotoFoldersPage();
			Browser.getBrowserInstance().delay(5);
			 list = new ArrayList<WebElement>();
			list = ElementParser.accessParser().getListOfElements("input",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
			for (WebElement web : list) {
				if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
					web.clear();
					web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2");
	                web.sendKeys(Keys.ENTER);
			break;
				}	        
			}	      
			flag = 0;
			   
			
			 Browser.getBrowserInstance().delay(5);
			 for(WebElement element:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			    	if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dijitInline dijitIcon dijitTreeIcon dijitFolderClosed")){
			    		flag=0;
			   
			    		
			    	}
			    }
					
			 this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : Icon of the folder get changed when user register the folder as smart folder...... ", 1, "EQ", flag, 0);
			
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_028 ..... ",
						1);
			
	}

}
