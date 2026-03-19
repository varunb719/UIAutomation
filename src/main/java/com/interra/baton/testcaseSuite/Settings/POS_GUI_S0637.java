package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0637 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that for any Alert like Task Alert, System Alert, Test Plan Alert when the  the Email Template associated with it  gets deleted then an alert will be received on the Configured Email id saying 'The e-mail template associated  with the Alert 1 has been deleted.Please restore the e-mail template You are requested to then set the Alert 1 with the new e-mail template.'");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0637");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0637(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0637. ", 1);
		/**
		 * Delete all the tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		/**
		 * Get the mail details and clear the email queue.
		 */
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP3/Err_Omkara.mp3", path);

		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/**
		 * Change the Smart folder to Advance mode
		 */
		// SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Audio Test Plan" });
		outermap.put("Perform this action", inneMap2);

		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[] { Values.get("User") });
		inneMap4.put("E-mail Template:", new String[] { "Task Summary Alert E-mail" });
		outermap1.put("Task is completed", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Pre QC");
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		// To delete the Email alert template.
		List<String> array = new ArrayList<String>();
		array.add("Task Summary Alert E-mail");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		TLM.accessTLM().addReport("Data in mail is : " + data, 1);
		if (data.get("Message") != null) {
			TLM.accessTLM().addReport("DAta in message is : " + data.get("Message"), 1);
		}

		int flag = 0;
		if (data.get("Message").contains("Hello User,") && data.get("Message").contains(
				"The e-mail template associated with the smart folder has been deleted. Please restore or add a new e-mail template.")
				&& data.get("Message")
						.contains("You are requested to then set the smart folder with the new e-mail template.")) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				"[ REPORT | POS_GUI_S0637 ] :  Proper mail was successfully got when the email alert template was deleted  which was associated with smartfolder ... ",
				1, "EQ", flag, 1);
		/**
		 * Restore the alert template.
		 */
//		Alerts.accessAlerts().restoreEmailAlertTemplates(array);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0637", 1);
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		/**
		 * Restore the alert template.
		 */
		List<String> array = new ArrayList<String>();
		array.add("Task Summary Alert E-mail");
		Alerts.accessAlerts().restoreEmailAlertTemplates(array);
		/**
		 * Delete all the tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}