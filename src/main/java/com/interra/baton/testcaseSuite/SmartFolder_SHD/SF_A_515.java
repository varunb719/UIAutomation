package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_515 {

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
						"<Verify that user is able to register two smart folders with same name from different content locations.'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_515,SF_B_040,SF_B_041");
		attributeMap
				.put("SVN_REVISION",
						"73054");
	}

	public SF_A_515(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_515 ..... ",
		
						1);
		//Now registering a hardcode value of the machine Concorde for the the test purpose
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		JSONObject obj = new JSONObject();
		obj.put("locName", "shared118");
		obj.put("login", "media");
		obj.put("password", "CMmzG^t6HUhw");
		obj.put("location", new File("\\\\192.168.4.126\\BatonGuiAutomation_SHARED").toString());
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try{
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}

		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
	    
	    
		//After Registering the location registering the smart folder hardcoded 
		String path1="//192.168.4.126/BatonGuiAutomation_SHARED/BatonDump/WatchDump/watch_1";
		 map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path1});
		map.put("Name:",new String[]{ "SmartFolderAutomationSecond"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		
		Browser.getBrowserInstance().delay(10);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		//To Check in Master need to do it as 
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("upButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Up button in header Section", 1);   
			}
		}
		
			if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path=path.replaceAll("/", "\\\\");
				
			}
				if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
					path1=path1.replaceAll("/", "\\\\");
				}
		
	    int flag=0;
		int fileName = -1;
		  int pathName=-1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("Name");
				pathName=objTable.getColIdxOfHeader("Folder Path");
				if (fileName > 0 && pathName>0)
					break;
		  }
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
	      	  l.remove(0);
		  for (WebElement elem : l){
    Table objTable = new Table(elem);
		       if(objTable.getTextOfCell(0, pathName).equals(path)){
		  flag=1;
		       }
		       
		       
	}
		 fileName = -1;
		 pathName=-1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
					fileName = objTable.getColIdxOfHeader("Name");
					pathName=objTable.getColIdxOfHeader("Folder Path");
					if (fileName > 0 && pathName>0)
						break;
			  }
		      	  l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		      	  l.remove(0);
			  for (WebElement elem : l){
	    Table objTable = new Table(elem);
			       if(objTable.getTextOfCell(0, pathName).equals(path1)){
			  flag=2;
			       }
			       
			       
		}	
	    
			  this.objBrowser.objTLM
				.addReport(" [Report::SmartFolderRegister] : Verify that user is able to register two smart folders with same name from different content locations .. .......", 1,"EQ",flag,2);  
			  
			  
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_515 ..... ",
						1);
		/**  Delete Task. */
		 
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		}
		catch(Exception e){
			
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String [] contentloc={"//192.168.4.126/BatonGuiAutomation_SHARED"};
		ContentLoc.accessContentLoc().deleteConLocation(contentloc, 1);
	
	}
}
