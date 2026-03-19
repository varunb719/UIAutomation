package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_029 {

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
						"<Verify that user cannot add same folder as smart folder twice.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_029");
		attributeMap
				.put("SVN_REVISION",
						"66225");
	}

	public SF_A_029(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_029 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		
		map = new TreeMap<String, String>();
		map.put("Location *",SuiteUtility.accessSuiteUtility().getSharedLocationPath());
		map.put("Login *","media");
	    map.put("Password *","CMmzG^t6HUhw");
//	    ContentLoc.accessContentLoc().registerContentLoaction(
//				"UNC/CIFS/Samba", map, 1);	
		
		/**
		 * Register Smart Folder
		 *
		 */
	     map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3"});
		map1.put("Name:",new String[]{ "SmartFolderplay_3"});
		map1.put("Description:", new String[]{"SmartFolderplay_3 without Settings"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
        String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
        System.out.println("The toaster message is   "+s);
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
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
		    	   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] :user can set any folder as Smart folder..... ", 1, "EQ", 1, 1); 	   
		           break;
		       }
	    
		  }
		
		  Folders.accessFolders().gotoFoldersPage();
		  Browser.getBrowserInstance().delay(5);
		  List<WebElement> list = new ArrayList<WebElement>();
//			list = ElementParser.accessParser().getListOfElements(
//					"input",
//					ElementParser.accessParser().processElementAsForm("BREADCRUM")
//							.getElementObj());
//			String[] s1=map1.get("Path");
//			for (WebElement web : list) {
//				if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
//					web.clear();
//					web.sendKeys(s1[0]);
//	                web.sendKeys(Keys.ENTER);
//	                this.objBrowser.objTLM
//	        		.addReport("ALB [Folders::scheduleTask] : Again Going to Play 4 Folder to check whether the Same folder .......", 1);
//			        break;
//				}
//			}	
		  
		  TLM.accessTLM().addReport("Clicking on navigation bar", 1 , "EQ" ,
					 WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BatonNavigationBar")),1); 
		  
		  
		  WebElement loc = FolderOR.getElement("INPUT_BatonNavigationBar");
			String[] path1 = map1.get("Path");
			loc.sendKeys(path1[0]);
//			loc.click();
			loc.sendKeys(Keys.ENTER);
	      
			
			Browser.getBrowserInstance().delay(3);
			
			list.clear();
			list=ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("SMARTFOLDERREGISTER").getElementObj());
			for(WebElement element:list){
				if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("RegisterBtn")  && element.getText().equals("Register as Smart Folder")){
					this.objBrowser.objTLM.addReport(" [Report |SmartFolder] :user cannot add same folder as smart folder twice...... ", 1, "EQ", 0, 1); 	
					return;
				}
			}
			this.objBrowser.objTLM.addReport(" [Report |SmartFolder] :user cannot add same folder as smart folder twice.... ", 1, "EQ", 1, 1); 	
			
		  
	}
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_029 ..... ",
						1);
       
		SmartFolder.accessSmartFolder().deleteSmartFolder( map1.get("Path"), 1);
		
		
	}

}
