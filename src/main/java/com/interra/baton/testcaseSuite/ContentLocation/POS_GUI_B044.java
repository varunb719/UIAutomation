package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B044 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to add �SeaChange BML FTP Server� as FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B044");
		attributeMap.put("SVN_REVISION","66567");
	}
	/**  Checker stopped testcases. **/
	public POS_GUI_B044 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B044.",1);
		
////		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))
////			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",1,1);
////		else {
////			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",0,1);
////			return;
////		}
//		
////		String oldDir = "C:\\batonSites\\CheckerServer\\projects";
//		String oldDir = "C:\\Baton\\projects";
//		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
//		
////		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"", "successfully")){
////			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",1,1);
////		}
////		else {
////			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",0,1);
////			return;
////		}
////		Browser.getBrowserInstance().delay(120);
//
//		
//		String IP = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
//		map = new TreeMap<String, String>();
//		map.put("Address *", "ftp://btngui@"+IP);
//		Browser.getBrowserInstance().delay(5);
//		
//		/** Edit Content Location. */
//		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
//        TreeMap < String, String> innermap =new TreeMap<String,String>();
//        innermap.put("Location Name *", "FTP SeaChangeBML");
//        innermap.put("Server Type *", "SeachangeBML");
//		outermap.put(map.get("Address *"), innermap);
//		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
//		
//		/**  Schedule a file FTP location. */
//		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
//		Folders.accessFolders().scheduleTask(Path + "TestStreams/GXFStreams/Profile.gxf",
//				"General eXchange Format (GXF) Test Plan" ,"null");
//		Browser.getBrowserInstance().delay(10);
//		/**  Wait for completion of file.  */
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
//		
//		/**  Schedule a file from shared location. */
//		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
//		Folders.accessFolders().scheduleTask(SharedPath + "\\GXFStreams\\Profile.gxf",
//				"General eXchange Format (GXF) Test Plan" ,"null");
//		/**  Wait for completion of file.  */
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
//
//		/** Validation : Comparison of xml file task reports. */
//		WebUtility.accessWebUtility().refreshBrowser();
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		List<String> path = new ArrayList<String>();
//		File file1 = new File(oldDir);
//
//		if (file1.isDirectory()) {
//			for (String name : file1.list()) {
//				if (name.contains("Profile")) {
//					path.add(oldDir + "\\" + name);
//				}
//			}
//		}
//		
//		String filename = path.get(0) + "\\" + "TaskReport2.xml";
//		String comparfilename = path.get(1) + "\\" + "TaskReport2.xml";
//
//		objBrowser.objTLM.addReport(filename,1);
//		objBrowser.objTLM.addReport(comparfilename,1);
//		TreeMap<String, TreeMap<String, String>> map1 = new TreeMap<String, TreeMap<String, String>>();
//		try {			
//			map1 = SuiteUtility.getXmlComparison(filename, comparfilename);
//			System.out.println("the size of map is   "
//					+ map1.get("originalfile").size());
//			System.out.println("the size of map is   "
//					+ map1.get("comparefile").size());
//
//			for (String name : map1.get("originalfile").keySet()) {
//				System.out.println(map1.keySet());
//				if (name.contains("Filepath")) {
//					map1.get("originalfile").remove(name);
//					break;
//				}
//
//			}
//			for (String name : map1.get("comparefile").keySet()) {
//				System.out.println(map1.keySet());
//				if (name.equalsIgnoreCase("Filepath=")) {
//					map1.get("comparefile").remove(name);
//					break;
//				}
//			}	
//			
//			for (String name : map1.get("originalfile").keySet()) {
//				if (name.equalsIgnoreCase("EncodedDuration=")) {
//					map1.get("originalfile").remove(name);
//					break;
//				}
//
//			}
//			for (String name : map1.get("comparefile").keySet()) {
//				if (name.equalsIgnoreCase("EncodedDuration=")) {
//					map1.get("comparefile").remove(name);
//					break;
//				}
//
//			}			
//
//			System.out.println(map1.get("originalfile").size());
//			System.out.println(map1.get("comparefile").size());
//
//			if (map1.get("comparefile").size() == 0
//					&& map1.get("originalfile").size() == 0) {
//				{
//					objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Values in xml file is same for both",	1, "EQ", 1, 1);
//				}
//			} else {
//				objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Value difference been appearing in xml files "+ map1, 1, "EQ", 0, 1);
//			}
//		} catch (Exception e) {
//			objBrowser.objTLM.addReport(" [ REPORT | Exception ] : Null value is been appearing in xml file(s) "+ map1, 1, "EQ", 0, 1);
//		}
		
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B044.",1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}

}
