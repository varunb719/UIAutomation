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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B045 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to add Solaris FTP Server as "
				+ "SeaChange BML FTP Server as FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B045");
		attributeMap.put("SVN_REVISION","66567");
	}

	public POS_GUI_B045 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B045.",1);
		
		/**  Register a FTP location */
		String add = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		TreeMap<String, String> contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "FTPLocation2");
		contentLoc.put("Login *", "btngui");
		contentLoc.put("Password *", "btngui");
		contentLoc.put("Address *", add);
		contentLoc.put("Server Type *", "SeachangeBML");
		contentLoc.put("Port *", "21");
		Object returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("FTP", contentLoc, null);
		System.out.println(returnjson);
		Browser.getBrowserInstance().delay(5);
		String ContentLocPath = "ftp://btngui@"+add+"/BatonDump/TestStreams/GXFStreams/Profile.gxf";
		/**  Schedule a file FTP location. */
		Folders.accessFolders().scheduleTask(ContentLocPath ,"General eXchange Format (GXF) Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Schedule a file from shared location. */
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		System.out.println(SharedPath+ "\\GXFStreams\\trailer.gxf");
		Folders.accessFolders().scheduleTask(SharedPath + "\\GXFStreams\\Profile.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		// TODO
		/** Validation : Comparison of xml file task reports. */
		
		
		List<String> path = new ArrayList<String>();
		String oldDir = "C:\\Baton\\projects";
		File file1 = new File(oldDir);

		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("Profile") ) {
					path.add(oldDir + "\\" + name);
				}
			}
		}

		String filename = path.get(0) + "\\" + "TaskReport2.xml";
		String comparfilename = path.get(1) + "\\" + "TaskReport2.xml";

		objBrowser.objTLM.addReport(filename,1);
		objBrowser.objTLM.addReport(comparfilename,1);
		TreeMap<String, TreeMap<String, String>> map1 = new TreeMap<String, TreeMap<String, String>>();
		try {			
			map1 = SuiteUtility.getXmlComparison(filename, comparfilename);
			System.out.println("the size of map is   "
					+ map1.get("originalfile").size());
			System.out.println("the size of map is   "
					+ map1.get("comparefile").size());

			for (String name : map1.get("originalfile").keySet()) {

				if (name.contains("Filepath")) {
					map1.get("originalfile").remove(name);
					break;
				}

			}
			for (String name : map1.get("comparefile").keySet()) {
				if (name.contains("Filepath")) {
					map1.get("comparefile").remove(name);
					break;
				}

			}

			for (String name : map1.get("originalfile").keySet()) {

				if (name.contains("RefFilePath=")) {
					map1.get("originalfile").remove(name);
					break;
				}

			}
			for (String name : map1.get("comparefile").keySet()) {
				if (name.contains("RefFilePath=")) {
					map1.get("comparefile").remove(name);
					break;
				}

			}
			for (String name : map1.get("originalfile").keySet()) {

				if (name.contains("EncodedDuration=")) {
					map1.get("originalfile").remove(name);
					break;
					
				}

			}
			for (String name : map1.get("comparefile").keySet()) {

				if (name.contains("EncodedDuration=")) {
					map1.get("comparefile").remove(name);
					break;
					
				}

			}
			for (String name : map1.get("originalfile").keySet()) {

				if (name.contains("timecode=")) {
					map1.get("originalfile").remove(name);
					break;
					
				}

			}
			for (String name : map1.get("comparefile").keySet()) {

				if (name.contains("timecode=")) {
					map1.get("comparefile").remove(name);
					break;
					
				}

			}
			

			System.out.println(map1.get("originalfile").size());
			System.out.println(map1.get("comparefile").size());

			if (map1.get("comparefile").size() == 0 
					&& map1.get("originalfile").size() == 0) {
				{
					objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Values in xml file is same for both",	1, "EQ", 1, 1);
				}
			} else {
				objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Value difference been appearing in xml files "+ map1, 1, "EQ", 0, 1);
			}
		} catch (Exception e) {
			
		}
		
		
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B045.",1);
		// Delete The Local Content location
		String add = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", add);
		String [] contentLoc={"ftp://btngui@" + map.get("Address *")};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}

}
