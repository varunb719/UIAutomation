package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.io.File;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0666 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that the Action details are displayed and cancel pending actions is not displayed in Action details of VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0666,VR_A_0665");
		attributeMap.put("SVN_REVISION", "73780");
	}

	public VR_A_0666(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump";

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0666.", 1);
		String source = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "TestStreams" + File.separator + "MXF";
		String copy_Location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "WatchDump" + File.separator + "watch_2";
		SuiteUtility.accessSuiteUtility().filecopy(source + "/10 minutes.mxf", path + "/watch_1");
		// Register a smart folder
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path + "/watch_1" });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		// Change the Smart folder to Advance mode //
//		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path + "/watch_1");
		// * Pre QC condition
		// */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> name = new TreeMap<String, String[]>();
		name.put("Filter Name", new String[] { "Filter_1" });
		TreeMap<String, String[]> criteria = new TreeMap<String, String[]>();
		TreeMap<String, String[]> action = new TreeMap<String, String[]>();
		criteria.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		action.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Basic Information", name); // Name of filter
		outermap.put("Criteria selection:", criteria);
		outermap.put("Perform this action", action);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path + "/watch_1", "Pre QC");
		/** PostQC condition **/
		criteria = new TreeMap<String, String[]>();
		action = new TreeMap<String, String[]>();
		name = new TreeMap<String, String[]>();
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		name.put("Filter Name", new String[] { "CopyPOSTQC" });
		outermap.put("Basic Information", name);
		criteria.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", criteria);
		action.put("Copy", new String[] { copy_Location });
		outermap.put("Perform this action", action);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path + "/watch_1", "Post QC");
		// Resume watching
		ArrayList<String> list = new ArrayList<String>();
		list.add(path + "/watch_1");
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if (list.isEmpty()) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		File f = new File(copy_Location);
		Browser.getBrowserInstance().delay(10);
		for (File file : f.listFiles()) {
			if (file.getName().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("PostQC operation complete", 1);
				break;
			}
		}
		// Access VR to validate qc action
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		// Open Task Action Details
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Task Actions Detail"))) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | TESTCASE ] : Clicked on task action detail  button" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/** Validate qc ,copy performed */
		WebElement Batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Actions Detail");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Batonpopup)) {
			if (elem.getText().contains("qc")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Qc text found ", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[Report| Testcase]: Qc text found ", 1, "EQ", 0, 1);
			}
			if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("copy"))) {
				TLM.accessTLM().addReport("[Report| Testcase]: Copy text found ", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[Report| Testcase]: Copy text found ", 1, "EQ", 0, 1);
			}

		}
		// Check cancel button not displayed
		int flag = 1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", Batonpopup)) {
			if (elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Cancel Pending Actions"))) {
				flag = 0;
				break;
			}
		}
		TLM.accessTLM().addReport("[Report| Testcase]: Cancel action not found ", 1, "EQ", flag == 0 ? 0 : 1, 1);
		// Check qc,copy are complete
		int count = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img", Batonpopup)) {
//			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("finished-success.png")) {
			//if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("/resource/image/dark/taskactions/progress_100.svg")) {
				if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("/taskactions/progress_100.svg")) {
					
				count += 1;
				if (count == 2) {
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[Reort |TESTCASE] :  Operations complete", 1, "EQ", count, 2);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0666.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path + "/watch_1");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
