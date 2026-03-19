package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0635 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that when a File is being ran using a Smart Folder and the Email Template .......");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0635");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0635(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0635 ...",
				1);

		Alerts.accessAlerts().gotoEmailAlertTemplatePage();

//		Alerts.accessAlerts().addEmailAlertTemplate("POS_GUI_S0635");

		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP3/Err_Omkara.mp3", path);

		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/*** Adding the Pre QC condition ***/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Audio Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		/*** Alerts Details ***/
		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[] { Values.get("User") });
		inneMap4.put("E-mail Template:", new String[] { "Detailed Alert E-mail" });
		outermap1.put("File copy or move ends", inneMap4);

		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "MOVEPOSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Post QC");

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		// To delete the Email alert template.
		List<String> array = new ArrayList<String>();
		array.add("Detailed Alert E-mail");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		System.out.println("Data in mail is : " + data);
		if (data.get("Message") != null) {
			System.out.println("DAta in message is : " + data.get("Message"));
		}

		int flag = 0;
		if (data.get("Message").contains("Hello User,") && data.get("Message").contains(
				"The e-mail template associated with the smart folder has been deleted. Please restore or add a new e-mail template.")
				&& data.get("Message")
						.contains("You are requested to then set the smart folder with the new e-mail template.")) {
			flag = 1;
		}

		TLM.accessTLM().addReport(
				"[ REPORT | POS_GUI_S0635 ] :  Proper mail was successfully got when the email alert template was deleted  which was associated with smartfolder ... ",
				1, "EQ", flag, 1);

		/**
		 * Restore the alert template.
		 */
		Alerts.accessAlerts().restoreEmailAlertTemplates(array);
		Browser.getBrowserInstance().delay(8);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		System.out.println("After restore Data in mail is : " + data);
		if (data.get("Message") != null) {
			System.out.println("After restore DAta in message is : " + data.get("Message"));
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0635", 1);
		SmartFolder.accessSmartFolder().deleteSmartFolder();
	}
}