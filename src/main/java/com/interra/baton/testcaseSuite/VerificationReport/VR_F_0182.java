package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0182 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that re-run post QC action is updated in the report's Task details tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0182, VR_F_0183, VR_A_0662");
		attributeMap.put("SVN_REVISION", "73780");
	}

	public VR_F_0182(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM
				.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0182, POS_GUI_R1076,POS_GUI_R1138", 1);

		/** To delete all the scheduled tasks. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		String moveLocation_whenPass = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/play_3";
		String moveLocation_whenfail = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/quar_3";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "CopyPREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQCPass" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Success" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation_whenPass });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQCFail" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Failure" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation_whenfail });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC 1");
		
		/**
		 * Now Click on Resume watching
		 */
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/2232.mxf", path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list.size() == 1 && list.get(0).equals("2232.mxf")) {
			this.objBrowser.objTLM.addReport(
					" [REPORT | TESTCASE] : File is scheduled through smart folder..................", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(" [REPORT | TESTCASE] : File is scheduled through smart folder......", 1,
					"EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0, flag = 0;

		while (count < 20) {

			List<String> originlist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation_whenfail), "(.*)",
					"pattern");
			if (originlist.size() == 0) {
				if (movelist.size() == 1 && movelist.contains("2232.mxf")) {
					flag = 1;
					break;
				}

			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : move operation is working fine....." + " .. ", 1, "EQ", flag, 1);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("2232.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(1);
		VerificationReport.accessVerificationReport().ReRunPostQCActions("OK");

		/** Verify That Post Qc action executed again **/

		int count_afterRerunPostQC = 0, flag_afterRerunPostQC = 0;

		while (count_afterRerunPostQC < 20) {

			List<String> quarlist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			quarlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation_whenfail), "(.*)",
					"pattern");
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation_whenPass), "(.*)",
					"pattern");
			if (quarlist.size() == 0) {
				if (movelist.size() == 1 && movelist.contains("2232.mxf")) {
					flag_afterRerunPostQC = 1;
					break;
				}
			} else {
				count_afterRerunPostQC += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : MOve operation is working fine after Re run of the post Qc actions through VR....."
						+ " .. ",
				1, "EQ", flag_afterRerunPostQC, 1);

		// Open Task Action Details
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Task Actions Detail"))) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Clicked on task action detail  button" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}

		}
		// Verify the MOve action in UI in Task Action details
		int flag_actiondetails = 0;
		WebElement Batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Actions Detail");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", Batonpopup)) {
			if (elem.getText() != null && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("move"))) {
				this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Move text is found" + " .. ", 1,
						"EQ", 1, 1);
				flag_actiondetails++;

			}

			if (flag_actiondetails == 1 && elem.getText() != null
					&& elem.getText().contains("play_3")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : File is moved to the correct location" + " .. ", 1, "EQ", 1,
						1);
				flag_actiondetails++;
				;

			}
			if (flag_actiondetails == 2 && elem.getAttribute("src") != null
					&& elem.getAttribute("src").contains("finished-success.png")) {

				flag_actiondetails++;
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : File is moved to the correct location successfully"
								+ " .. ",
						1, "EQ", 1, 1);
				break;
			}

		}

		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Re-run post QC action is updated in the report's Task Action details tab."
						+ " .. ", 1, "EQ", flag_actiondetails >= 2 ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		// Goto Task Page and Click on the report preview button
		MonitorTask.accessMonitorTask().getReportPreviewClick("2232.mxf");
		WebElement PreviewPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", PreviewPopUp)) {
			if (elem.getText() != null && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Action Details"))) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Clicked on Action Details Tab in Preview PopUp" + " .. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		int flag_actiondetails_ReportPreview = 0;
		WebElement Batonpopup_ReportPreview_ = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("All", Batonpopup_ReportPreview_)) {
			if (elem.getText() != null && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("move"))) {
				this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Move text is found" + " .. ", 1,
						"EQ", 1, 1);
				flag_actiondetails_ReportPreview++;

			}

			if (flag_actiondetails_ReportPreview == 1 && elem.getText() != null
					&& elem.getText().contains("play_3")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : File is moved to the correct location" + " .. ", 1, "EQ", 1,
						1);
				flag_actiondetails_ReportPreview++;
				;
			}
			if (flag_actiondetails_ReportPreview == 2 && elem.getAttribute("src") != null
					&& elem.getAttribute("src").contains("finished-success.png")) {

				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : File is moved to the correct location successfully"
								+ " .. ",
						1, "EQ", 1, 1);
				flag_actiondetails_ReportPreview++;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Re-run post QC action is updated in the report's Task Action details tab."
						+ " .. ", 1, "EQ", flag_actiondetails_ReportPreview >= 3 ? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0182, POS_GUI_R1076 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}