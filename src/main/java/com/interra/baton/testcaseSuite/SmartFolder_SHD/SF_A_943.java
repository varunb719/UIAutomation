package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_943 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton shows 'alert event', 'task result' and 'task status' in the subject of Alert e- mail for Smart Folder alert.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_943");
		attributeMap.put("SVN_REVISION", "94803");
	}

	public SF_A_943(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_943.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/** Navigate to Email alerts Template **/
		Navigator.navigateTo("E-mail Alert Templates");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/** Copy Detailed Alert Email template */
		Alerts.accessAlerts().copyEmailAlertTemplate("Detailed Alert E-mail", "Copy Detailed Template", "OK");
		/** Edit Report Template created above **/
		List<String> Subject = new ArrayList<String>();
		Subject.add("Task alert with report details");
		Subject.add("event");
		Subject.add("result");
		Subject.add("status");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		List<String> Description = new ArrayList<String>();
		Description.add("This is copied Detailed Alert Email Template.");
		List<String> Template = new ArrayList<String>();
		Template.add("Baton Default Report");
		HashMap<String, List<String>> data1 = new HashMap<String, List<String>>();
		data1.put("Subject", Subject);
		data1.put("Description", Description);
		data1.put("Report Template", Template);
		data1.put("Attachments", Attachments);
		Alerts.accessAlerts().editEmailAlertTemplate("Copy Detailed Template", data1);
		/*** Register Smart Folder **/
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_2"+File.separator+"watch_943");
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_2"+File.separator+"watch_943";
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/**Clean Email Queue.**/
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**Initiate All Listeners**/
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		String path1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_2"+File.separator+"watch_943";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		/** Change the Smart folder to Advance mode **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/** Adding the Pre QC condition with Alerts**/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "Pre QC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		String LocalIp = SuiteUtility.accessSuiteUtility().localChecker();
		inneMap4.put("Send an E-mail Alert:", new String[] { Values.get("User") });
		inneMap4.put("E-mail Template:", new String[] { "Copy Detailed Template" });
		inneMap4.put("Send a TCP Alert:", new String[] { LocalIp, "1729" });
		inneMap4.put("Send a UDP Alert:", new String[] { LocalIp, "1234" });
		inneMap4.put("Send an HTTP Alert:", new String[] { "http://" + LocalIp + ":8088" });
		outermap1.put("Task is completed", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Pre QC");
		/** Now Click on Resume watching **/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up files which have been added in meantime");
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/**Copy the required file in the Smart Folder created above**/
		SuiteUtility.accessSuiteUtility().filecopy(filePath + File.separator + "MP4Streams" + File.separator + "logo.mp4", path1);
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.isEmpty()) {
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .", 1,"EQ", 0, 1);
			return;
		}
		/**Wait for task to be completed.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(10);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		/**Validation of mail received.**/
		if (data.get("Subject").trim().contains("Finished") && data.get("Subject").trim().contains("Failure")
				&& data.get("Subject").trim().contains("Completed")
				&& data.get("Subject").trim().contains("Task alert")) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 1, 1);
		}
		else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 0, 1);
		}
		/** Get data from HTTP. */
		Browser.getBrowserInstance().delay(10);
		HashMap<String, String> http = new HashMap<String, String>();
		HashMap<String, String> tcp = new HashMap<String, String>();
		HashMap<String, String> udp = new HashMap<String, String>();
		/**Validation of listeners data received**/
		/** Get data from TCP. */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if (tcp.get("eventName").trim().equalsIgnoreCase("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/** Get data from UDP. */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if (udp.get("eventName").trim().equalsIgnoreCase("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/** Get data from HTTP. */
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");

			if (http.get("eventName").trim().equalsIgnoreCase("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_943. ", 1);
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Delete the smartfolder created above */
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolder();
		} catch (Exception e) {

		}
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Delete the above created Report Template**/
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Detailed Template");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		/**Delete the folder created above**/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_2"+File.separator+"watch_943";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		File file = new File(path);
		Browser.getBrowserInstance().delay(2);
		file.delete();
	}

}