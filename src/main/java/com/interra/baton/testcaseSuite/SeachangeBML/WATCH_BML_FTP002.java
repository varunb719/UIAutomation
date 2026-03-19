package com.interra.baton.testcaseSuite.SeachangeBML;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class WATCH_BML_FTP002 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to schedule streams from FTP content location properly when user provides the following parameters while registering FTP content location");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "WATCH_BML_FTP002, WATCH_BML_FTP003");
		attributeMap.put("SVN_REVISION", "72300");
	}

	public WATCH_BML_FTP002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for WATCH_BML_FTP002 ..... ", 1);
		/** Register a FTP Location */
		map = new TreeMap<String, String>();
		map.put("Address *", SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");

		TreeMap<String, TreeMap<String, String>> outermap = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap = new TreeMap<String, String>();
		innermap.put("Server Type *", "SeachangeBML");
		outermap.put("ftp://btngui@" + map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);

		// To register the feeds
		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().scheduleTask(Path + "TestStreams/WebVTT1/output7_6_4.vtt", "Video Test Plan", "null");

		// To register with shared location.
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		Folders.accessFolders().scheduleTask(Path1 + "/BatonDump/TestStreams/WebVTT1/output7_6_4.vtt", "Video Test Plan", "null");

		Browser.getBrowserInstance().delay(7);
		List<String> path = new ArrayList<String>();
		String oldDir = "C:\\batonSites\\CheckerServer\\projects";
		File file1 = new File(oldDir);

		if (file1.isDirectory()) {
			for (String name : file1.list()) {
				if (name.contains("output7_6_4")) {
					path.add(oldDir + "\\" + name);
				}
			}
		}

		String filename = path.get(0) + "\\" + "TaskReport2.xml";
		String comparfilename = path.get(1) + "\\" + "TaskReport2.xml";

		TreeMap<String, TreeMap<String, String>> map1 = new TreeMap<String, TreeMap<String, String>>();
		try {
			map1 = SuiteUtility.getXmlComparison(filename, comparfilename);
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
			if (map1.get("comparefile").size() == 0 && map1.get("originalfile").size() == 0) {
				objBrowser.objTLM.addReport(" [ REPORT | TESTCASE ] : Values in xml file is same for both", 1, "EQ", 1,
						1);
			} else {
				objBrowser.objTLM.addReport(
						" [ REPORT | TESTCASE ] : Value difference been appearing in xml files " + map1, 1, "EQ", 0, 1);
			}
		} catch (Exception e) {
			objBrowser.objTLM.addReport(" [ REPORT | Exception ] : Null value is been appearing in xml file(s) " + map1,
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for WATCH_BML_FTP002 ..... ", 1);
		// To edit the server back to standard type.
		TreeMap<String, TreeMap<String, String>> outermap = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap = new TreeMap<String, String>();
		innermap.put("Server Type *", "Standard");
		outermap.put("ftp://btngui@" + map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Baton.Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
