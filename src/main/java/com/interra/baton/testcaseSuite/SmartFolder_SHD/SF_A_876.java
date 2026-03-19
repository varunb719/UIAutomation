package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_876 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	TreeMap<String, String[]> map2;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Check resume/Suspend when 2 or more smart folders are present.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_876");
		attributeMap
				.put("SVN_REVISION",
						"66225");
	}

	public SF_A_876(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_876 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 */
	     map1= new TreeMap<String, String[]>();
		map1.put("Path",new String[]{ SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2"});
		map1.put("Name:",new String[]{ "SmartFolderwatch_2"});
		map1.put("Description:", new String[]{"SmartFolderwatch_2 without Settings"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
    
		 map2= new TreeMap<String, String[]>();
			map2.put("Path",new String[]{ SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3"});
			map2.put("Name:",new String[]{ "SmartFolderwatch_3"});
			map2.put("Description:", new String[]{"SmartFolderwatch_3 without Settings"});
		
			SmartFolder.accessSmartFolder().registerSmartFolder(map2);
		
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
        System.out.println("The toaster message is   "+s);
		//Click on Resume watching
        ArrayList<String> list= new ArrayList<String>();
        list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2");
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
	      	if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
	      		path[0]=path[0].replaceAll("/", "\\\\");
				System.out.println("The apath value is    "+path[0]);
			}
			else{
				System.out.println("Code is running in Mac");
			}
	      	
	      	
	      	String[] path1=map2.get("Path");
	      	if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
	      		path1[0]=path1[0].replaceAll("/", "\\\\");
				System.out.println("The apath value is    "+path1[0]);
			}
			else{
				System.out.println("Code is running in Mac");
			}
			
	      	  int count=0;
	      	 
		  for (WebElement elem : l){
    Table objTable = new Table(elem);
		       if(objTable.getTextOfCell(0, pathName).equals(path[0])){
		    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
		    		   System.out.println("The Value under that is   "+element.getAttribute("class"));
		    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("watchedicon")){
		    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that “scan status” when smart folder is “Idle” state and user click on “Resume Watching”....... ", 1, "EQ", 1, 1); 	   
		    		     count=1;
		    			   break;
		    		   }
		    	   }
		    	  
		       }
	    
		  }
		  for (WebElement elem : l){
			    Table objTable = new Table(elem);
					       if(objTable.getTextOfCell(0, pathName).equals(path1[0])){
					    	   for(WebElement element:ElementParser.accessParser().getListOfElements("span",objTable.getCellInstance(0, Status))){
					    		   System.out.println("The Value under that is   "+element.getAttribute("class"));
					    		   if(null!=element.getAttribute("class") && element.getAttribute("class").equals("notwatchedicon")){
					    			   this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : that “scan status” when smart folder is “Idle” state and user click on “Resume Watching”....... ", 1, "EQ", 1, 1); 	   
					    		     count+=1;
					    			   break;
					    		   }
					    	   }
					    	  
					       }
				    
					  }
		
		  this.objBrowser.objTLM.addReport(" [Report |SmartFolder] : Only Specific Smart folder should be changed”...... ", 1, "EQ", count, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_876 ..... ",
						1);
try{
	SmartFolder.accessSmartFolder().deleteSmartFolder();
}
	catch(Exception e){
		
	}
		
		
	}

}
