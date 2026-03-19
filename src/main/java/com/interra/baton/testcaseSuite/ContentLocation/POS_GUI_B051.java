package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B051 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that functionality of TaskLimit when TaskLimit is set as 5 for Standard FTP Server.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B051");
		attributeMap.put("SVN_REVISION","66567");
	}

	public POS_GUI_B051 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B051.",1);
		
		/**  Edit FTP location with Task Limit as 1.  */
		String IP = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", "ftp://btngui@" + IP);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "2");
        innermap.put("Password *", "btngui");
        innermap.put("Location Name *", "FTP Loc1");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		Browser.getBrowserInstance().delay(5);
		/** Set core per task */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
        checkerCore1.put("Allocated Cores", "4"); 
        checkerCore1.put("Cores per Task", "1");
        checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
        Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
        /** Schedule two files.  */
        
        String path=SuiteUtility.accessSuiteUtility().getFTPLocation()+"WatchDump/watch_1";
		String path1=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"\\WatchDump\\watch_1";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"\\GXFStreams\\F3Corse";
		
       SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()+"/SVC", path1);
       AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path2);	
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		verifyFileParams.clear();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path);	
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
  
      /*  Folders.accessFolders().scheduleTask(Path + "TestStreams/SVC",
        		"General eXchange Format (GXF) Test Plan" ,"Normal");*/
        /** Checking the task in progress */
      //  MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
		Navigator.navigateTo("Tasks in Progress");
		List<String> list1= new ArrayList<String>(); 
		int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		 
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
			  Table objTable = new Table(elem);  

			  for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
				  TLM.accessTLM().addReport(ele.getText(),1);
				  list1.add(ele.getText());
		  }
		  }
				
		  list1.remove(0);
		  list1.remove(1);
		list1=this.removeDuplicates(list1);
		System.out.println("LIST1 is " + list1);
		System.out.println(list1.size());
		if(list1.size()==2 || list1.size()==3){
			this.objBrowser.objTLM.addReport(" [REPORT | Setting] : Only 2 task has been scheduled.", 1, "EQ", 1, 1);
		} else{
			this.objBrowser.objTLM.addReport(" [REPORT | Setting] : Only 2 task has been scheduled.", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B051.",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		/** Set core per task to default 4*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
        checkerCore1.put("Allocated Cores", "4"); 
        checkerCore1.put("Cores per Task", "4");
        checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
        Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
        String path1=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"\\WatchDump\\watch_1";
        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1);
		
	}
	
	private ArrayList<String> removeDuplicates(List<String> list) {

		// Store unique items in result.
		ArrayList<String> result = new ArrayList<String>();

		// Record encountered Strings in HashSet.
		HashSet<String> set = new HashSet<>();

		// Loop over argument list.
		for (String item : list) {

		    // If String is not in set, add it to the list and the set.
		    if (!set.contains(item)) {
			result.add(item);
			set.add(item);
		    }
		}
		return result;
	    }
}
