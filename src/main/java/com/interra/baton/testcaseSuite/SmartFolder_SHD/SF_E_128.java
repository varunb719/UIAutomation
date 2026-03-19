package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_E_128 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check if CPL file is scheduled manually and post QC operation is defined, all related files are moved to destination.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_128");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public SF_E_128(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_128.", 1);
		
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement("xml");
		try{
				AdminBaton.execute("Setup.Settings.IgnoredFiles.deleteIgnoredFileExtension",SharedStream );
		}catch(Exception e){
			System.out.println("Not deleted");
		}
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_128";
		String moveLocation1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_128_Move1";
		String moveLocation2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_128_Move2";

		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation1);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation2);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/** Copy file in smart folder. **/
		String streampath = SuiteUtility.accessSuiteUtility().get88Location()+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV\\";

		SuiteUtility.accessSuiteUtility().directorycontentcopy(streampath, path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "Interoperable Master Format" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Success" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation1 });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC1" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Failure" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation2 });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(120);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		
		if (list.size() == 1 && list.contains("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct files has been scheduled.....   " + list + ".................", 1,
					"EQ", 0, 1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(20);
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> listAfterMove = new ArrayList<String>();
			listAfterMove = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation2), "(.*)", "pattern");
			List<String> listAfterMove1 = new ArrayList<String>();
			listAfterMove1 = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation1), "(.*)", "pattern");
			if (originlist.size() == 0 && listAfterMove.size() == 8 && listAfterMove1.size() == 0) {
				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : MOVE Operation is working fine....." + " .. ", 1, "EQ", flag, 1);

		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		ArrayList<String> nodelist = new ArrayList<String>(); 
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
 		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
 			System.out.println(elem.getText());
 			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
 				nodelist.add(elem.getText().trim());
 				}
 			}
 		if(nodelist.toString().equals("[Content, Container, Interoperable Master Format, urn:uuid:bdd94c2b-3e9b-4017-bc28-933cb3fc1685, Container, MXF, MXF (ID=1) IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01.mxf, Source Package ID = 1, Motion JPEG2000 Video, urn:uuid:8a4dc79e-3e93-4fe9-bdde-0e68f3a63485, Container, MXF, MXF (ID=1) IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01_en_51_A.mxf, Source Package ID = 1, BWF Audio (ID=2) urn:uuid:8a4dc79e-3e93-4fe9-bdde-0e68f3a63485, urn:uuid:249d19c7-ee13-4ba0-af1b-a57951ae7ba9, Container, MXF, MXF (ID=1) IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01_en_20_B.mxf, Source Package ID = 1, BWF Audio (ID=2) urn:uuid:249d19c7-ee13-4ba0-af1b-a57951ae7ba9]")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : All nodes are present int VR",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Baton analyze the ultravilot Stream from FTP location.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_128.", 1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_128";
		String moveLocation1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_128_Move1";
		String moveLocation2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_128_Move2";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation1);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation2);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
	}
}