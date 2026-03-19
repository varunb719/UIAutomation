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

public class SF_A_042 {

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
						"<Verify that �scan status� when smart folder is �Being watched� state and user click on �Suspend Watching�.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_042");
		attributeMap
				.put("SVN_REVISION",
						"66225");
	}

	public SF_A_042(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_042 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		/**
		 * Register Smart Folder
		 */
	     map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"play_3"});
		map1.put("Name:",new String[]{ "SmartFolderPlay_4"});
		map1.put("Description:", new String[]{"SmartFolderPlay_4 without Settings"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
        String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
        System.out.println("The toaster message is   "+s);
		//Click on Resume watching
        ArrayList<String> list= new ArrayList<String>();
        list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3");
        SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up new files only" );
        
		//Go to Smart Folder
		
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		
		//To validate the Register of Smart Folder
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  int pathName=-1;
		  int Status=-1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("Name");
				pathName=objTable.getColIdxOfHeader("Folder Path");
				Status=objTable.getColIdxOfHeader("Status");
				if (fileName > 0 && pathName>0 && Status>0)
					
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
		    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
		    		   System.out.println("The Value under that is   "+element.getAttribute("class"));
		    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("watchedicon")){
		    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that �scan status� when smart folder is �Idle� state and user click on �Resume Watching�....... ", 1, "EQ", 1, 1); 	   
		    		       break;
		    		   }
		    	   }
		    	  
		       }
	    
		  }
		
		  
		  //Now Suspend watching
		  SmartFolder.accessSmartFolder().smartFolderSuspendWatching(list);
		  //Now Validating Again that it has stop watching 
		  
		  SmartFolder.accessSmartFolder().gotoSmartFolderPage();
			
			//To validate the Register of Smart Folder
			Browser.getBrowserInstance().delay(5);
			  fileName = -1;
			 pathName=-1;
			 Status=-1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
					fileName = objTable.getColIdxOfHeader("Name");
					pathName=objTable.getColIdxOfHeader("Folder Path");
					Status=objTable.getColIdxOfHeader("Status");
					if (fileName > 0 && pathName>0 && Status>0)
						
						break;
			  }
		      	   l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		      	  l.remove(0);
			  for (WebElement elem : l){
	    Table objTable = new Table(elem);
			       if(objTable.getTextOfCell(0, pathName).equals(path[0])){
			    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
			    		   System.out.println("The Value under that is   "+element.getAttribute("class"));
			    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("notwatchedicon")){
			    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that �scan status� when smart folder is �Being watched� state and user click on �Suspend Watching�...... ", 1, "EQ", 1, 1); 	   
			    		       return;
			    		   }
			    	   }
			    	  
			       }
		    
			  }
		  this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that �scan status� when smart folder is �Being watched� state and user click on �Suspend Watching�...... ", 1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_042 ..... ",
						1);

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		
	}

}
