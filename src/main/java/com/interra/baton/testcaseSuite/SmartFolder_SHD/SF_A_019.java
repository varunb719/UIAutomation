package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_019 {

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
						"<Verify that user can set any folder as Smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_019,SF_A_020");
		attributeMap.put("SVN_REVISION", "66225");
	}

	public SF_A_019(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_019 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		
//		map = new TreeMap<String, String>();
//		map.put("Location *",SuiteUtility.accessSuiteUtility().getSharedLocationPath());
//		map.put("Login *","media");
//	    map.put("Password *","CMmzG^t6HUhw");
//	    ContentLoc.accessContentLoc().registerContentLoaction(
//				"UNC/CIFS/Samba", map, 1);	
		
		String pathSF = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"play_3";
		
		/**
		 * Register Smart Folder
		 */
	     map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ pathSF });
		map1.put("Name:",new String[]{ "SmartFolderPlay_4"});
		map1.put("Description:", new String[]{"SmartFolderPlay_4 without Settings"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
        String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
        System.out.println("The toaster message is   "+s);
		
		//Go to Smart Folder
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		//To validate the Register of Smart Folder
		Browser.getBrowserInstance().delay(5);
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
	      	  String[] path=map1.get("Path");
		  for (WebElement elem : l){
    Table objTable = new Table(elem);
		       if(objTable.getTextOfCell(0, pathName).equals(path[0])){
		    	   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : user can set any folder as Smart folder....... ", 1, "EQ", 1, 1); 	   
		       return;
		       }
	    
		  }
		
		  this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : user can set any folder as Smart folder....... ", 1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_019 ..... ",
						1);

		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
	}

}
