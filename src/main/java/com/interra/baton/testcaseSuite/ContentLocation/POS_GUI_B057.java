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
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B057 {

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
		attributeMap.put("SCENARIO","<Verify that user is able to profile MXF reference file from FTP content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B057");
		attributeMap.put("SVN_REVISION","66567");
	}

	public POS_GUI_B057 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B057.",1);
		/** Register content locataion **/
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
		
		/** Copy file in FTP location.*/
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String FTPpath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(SharedPath+"\\MXFStreams\\Arte\\HD", FTPpath);

		Browser.getBrowserInstance().delay(5);

		/**  Schedule a file FTP location. */
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/watch_1" , new String []{"034755-143-A_1_H_0002143.mxf"});
		/**  Wait for completion of file.  */
		Profiler.accessProfiler().waitForTaskFinished();

		/**  Schedule a file from shared location. */
		Folders.accessFolders().profileTask(SharedPath+"\\MXFStreams\\Arte\\HD", new String []{"034755-143-A_1_H_0002143.mxf"});
		/**  Wait for completion of file.  */
		Profiler.accessProfiler().waitForTaskFinished();

		// TODO
		/** Validation : Comparison of xml file task reports. */

		List<String> path = new ArrayList<String>();
		String oldDir = "C:\\Baton\\projects";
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
//		TreeMap<String, TreeMap<String, String>> map1 = new TreeMap<String, TreeMap<String, String>>();
//		try {			
//			map1 = SuiteUtility.getXmlComparison(filename, comparfilename);
//			System.out.println("the size of map is   "
//					+ map1.get("originalfile").size());
//			System.out.println("the size of map is   "
//					+ map1.get("comparefile").size());
//
//			for (String name : map1.get("originalfile").keySet()) {
//
//				if (name.equals("Filepath=")) {
//					map1.get("originalfile").remove(name);
//					break;
//				}
//
//			}
//			for (String name : map1.get("comparefile").keySet()) {
//				if (name.equals("Filepath=")) {
//					map1.get("comparefile").remove(name);
//					break;
//				}
//
//			}
//
//			System.out.println(map1.get("originalfile").size());
//			System.out.println(map1.get("comparefile").size());
		
		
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
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_B057.",1);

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
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()
					+"\\WatchDump\\watch_1");
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private void waitforprofiletofinish()
	{
		int Exit = 0;
		int file = 0;
		int max = 0;
		do{
			Exit = 0;
			WebUtility.accessWebUtility().refreshBrowser();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				try{
					if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
						if(elem.getAttribute("src").contains("status_finished")
								|| elem.getAttribute("src").contains("status_aborted")
								|| elem.getAttribute("src").contains("status_cancelled")){
							file ++;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "+file+" Files get scheduled.",1);
						}else{
							Exit = 1;
							this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : Files is in Process State..",1);
							Browser.getBrowserInstance().delay(2);
							max ++;
							break;
						}
					}
				}catch(Exception e){
				}
			}
			if(Exit == 0){
				this.objBrowser.objTLM.addReport("[ API | waitForTaskFinished ] : "
						+ "All File ( "+ file +" ) get completed scheduled.",1);
			}
		}while(Exit == 1 || max >100) ;
	}

}

