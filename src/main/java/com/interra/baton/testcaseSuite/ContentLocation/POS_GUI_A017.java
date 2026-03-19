package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_A017 {
//TODO: For FTP Content location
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
		attributeMap.put("SCENARIO", "<Verify that user can specify the task limit while registering the Shared content location.>");
		attributeMap.put("JIRA_ID", "BTN-23085");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A017");
		attributeMap.put("SVN_REVISION", "64227");
	}

	public POS_GUI_A017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A017 ..... ",
						1);
		/**Delete All Existing Tasks.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		  /**Remove the required content location if already exists**/
		try {
			String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() };
	 		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	 		Browser.getBrowserInstance().delay(8);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content Location dos not Exists initially. ", 1);
			Browser.getBrowserInstance().delay(4);
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		map = new TreeMap<String, String>();
		map.put("Location *", Path);
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		map.put("Task Limit", "5");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		Browser.getBrowserInstance().delay(5);
		
		/** Edit Content location. **/
		
		String location = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "2");
        innermap.put("Password", "B@70nQ@D#c17");
        innermap.put("Location Name *", "Shared LargeStream Location"); 
        outermap.put(location, innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		
		/**
		 * Setting allowed core limit=2 and core per task = 2 
		 */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
             		  HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		               checkerCore1.put("Allocated Cores", "4"); 
		               checkerCore1.put("Cores per Task", "1");
		               checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		 
		  Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	
	/**
	 * Scheduling a Task	  
	 */
		  /**Schedule two tasks**/
			Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/GXF/Foxtel/296163103.gxf";
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Global Test Plan With all check enable");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(Path);	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			} 

			Browser.getBrowserInstance().delay(5);
			/***Schedule another Task.**/
			Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/GXF/Foxtel/MH04927-promo.gxf";
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			verifyFileParams1.clear();
			verifyFileParams1.addElement("Global Test Plan With all check enable");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(Path);	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			} 

			Browser.getBrowserInstance().delay(5);
			/***Schedule another Task.**/
			Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/GXF/Foxtel/BLACKS+10%.gxf";
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			verifyFileParams1.clear();
			verifyFileParams1.addElement("Global Test Plan With all check enable");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(Path);	
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			} 

			Browser.getBrowserInstance().delay(5);
		  
		  /**  Validation : Go progress page and check number of files. */
			Browser.getBrowserInstance().delay(30);
			MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
			WebUtility.accessWebUtility().refreshBrowser();
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(5);
			
			int FileCol = -1;
			List<String> list = new ArrayList<String>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elem);
				FileCol = objTable.getColIdxOfHeader("File");
				if (FileCol > 0)
					break;
			}
			
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elemObj);
				try {
					list.add(objTable.getCellInstance(0, FileCol).getText()); 
					}catch(Exception e){}
			}
			
			list.remove(0);
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : List Obtained is : "+list, 1);
		if(list.size()==2){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Baton schedule 2 task should be scheduled simultaneously at a time ."
							 + " .. ", 1, "EQ", 1, 1);
			return;
		
		}
		else{
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] :  Baton schedule 2 task should be scheduled simultaneously at a time ."
						 + " .. ", 1, "EQ", 0, 1);
	}
		
		
		}
	/*******************
	 * Clean the State 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 *******************/
	public final void cleanState() throws XmlRpcException, IOException {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A017 ..... ",
						1);

		/**
		 * Checker Configuration
		 */
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		  HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
         checkerCore1.put("Allocated Cores", "4"); 
         checkerCore1.put("Cores per Task", "4");
         checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );

         Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
         /**Remove the above added content location**/
 		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() };
 		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		Browser.getBrowserInstance().delay(8);
         /***Delete All Tasks**/
 		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
 		try {
 			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
	}

}
