package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_172 {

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
						"<Verify that Baton shows all the registered smart folders in sorted order>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_172");
		attributeMap
				.put("SVN_REVISION",
						"73964");
	}

	public SF_A_172(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_172 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		String [] allPath={SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1",SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2"
				,SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2",SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1"};
		
	   
		String windowPath[]=new String[allPath.length];
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			for(int i=0;i<allPath.length;i++){
			
				String s=allPath[i].replace("/","\\");
				windowPath[i]=s;
			}
		}
		else{
			windowPath=allPath;
		}
		
		Arrays.sort(windowPath);
		for(String path:allPath){
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		}
		
		
		Browser.getBrowserInstance().delay(10);
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		
		Browser.getBrowserInstance().delay(10);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		String xpath = "//th[text()='Folder Path']";
		WebElement elemPath = this.objBrowser.getDriverInstance().findElement(By.xpath(xpath));
		this.objBrowser.objTLM.addReport("MESS : Home | Clicked on Folder Path Header Section to Soart The list", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elemPath)==1?1:0, 1);  
		
		  int pathName=-1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				pathName=objTable.getColIdxOfHeader("Folder Path");
				if ( pathName>0)
					break;
		  }
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
	      	  l.remove(0);
	      	  int flag=0;
		  for (WebElement elem : l){
      Table objTable = new Table(elem);
      if(objTable.getTextOfCell(0, pathName).equals(windowPath[0])){
  		
	       flag=1; 
                
	        	}
      if(objTable.getTextOfCell(0, pathName).equals(windowPath[1]) && flag==1){
    		
	       flag=2; 
               
	        	
      }
      
      if(objTable.getTextOfCell(0, pathName).equals(windowPath[2]) && flag==2){
	          		
	     	       flag=3; 
	                     
	     	        	}
      if(objTable.getTextOfCell(0, pathName).equals(windowPath[3]) && flag==3){
	     	         		
	     	    	       flag=4; 
	     	                    break;
	     	    	        	}
      
		  } 
		  
		  
		  this.objBrowser.objTLM.addReport(
    				" [ REPORT | Smart Folder ] :MESS :  Baton shows all the registered smart folders in sorted order...."
    						 + " .. ", 1, "EQ", flag, 4);
  		
	       
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_172 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}
		catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
