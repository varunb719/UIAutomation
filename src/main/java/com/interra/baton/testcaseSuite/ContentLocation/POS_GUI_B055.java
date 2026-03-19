package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_B055 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to schedule MXF reference file from FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B055");
		attributeMap.put("SVN_REVISION","66567");
	}
	/**  Checker stopped testcases. **/
	public POS_GUI_B055 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B055.",1);

		/**  Register a FTP Content location **/
		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "location");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");

		if (ContentLoc.accessContentLoc().isContentLocationExists("ftp://btngui@"+ map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

//		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server v1\"", "successfully"))
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",1,1);
//		else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0,"EQ",0,1);
//			return;
//		}

		/**  Delete All Files under Projects Folder. */
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
//		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server v1\"", "successfully")){
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",1,1);
//		}
//		else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0,"EQ",0,1);
//			return;
//		}
		Browser.getBrowserInstance().delay(120);

		try{
			Home.accessHome().batonLogin("admin", "admin", 1);
		}
		catch(Exception e)
		{
			System.out.println("Already Logged IN");
		}

		/** Copy file in FTP location.*/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FTPpath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"\\WatchDump\\watch_1";
		File file = new File(FTPpath);
		if(file.exists()){
			file.delete();
		}
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath+"\\MXFStreams\\Arte\\HD", FTPpath);

		Browser.getBrowserInstance().delay(60);

		/**  Schedule a file FTP location. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation()	+ "WatchDump/watch_1/034755-143-A_1_H_0002143.mxf");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}



		/*String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().scheduleTask(Path + "WatchDump/watch_1/034755-143-A_1_H_0002143.mxf", 
				"Material eXchange Format (MXF) Test Plan" ,"null");*/

		/**  Schedule a file from shared location. */

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SharedPath+"\\MXFStreams\\Arte\\HD\\034755-143-A_1_H_0002143.mxf");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}

		/*Folders.accessFolders().scheduleTask(SharedPath+"\\MXFStreams\\Arte\\HD\\034755-143-A_1_H_0002143.mxf",
				"Material eXchange Format (MXF) Test Plan" ,"null");*/
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/** Validation : Comparison of xml file task reports. */

		List<String> path = new ArrayList<String>();
		File file1 = new File(oldDir);

		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("034755-143-A_1_H_0002143")) {
					path.add(oldDir + "\\" + name);
				}
			}
		}

		String filename = path.get(0) + "\\" + "TaskReport2.xml";
		String comparfilename = path.get(1) + "\\" + "TaskReport2.xml";

		System.out.println(filename);
		System.out.println(comparfilename);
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
			objBrowser.objTLM.addReport(" [ REPORT | Exception ] : Null value is been appearing in xml file(s) "+ map1, 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B055.",1);

		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}

