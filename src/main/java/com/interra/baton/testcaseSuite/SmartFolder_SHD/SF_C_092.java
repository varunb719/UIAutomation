package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_092 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check if regex specified has matching folder in multiple smart folder");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_092");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_092(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_092", 1);
		String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_092_A");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path1);
		
		String path2 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_092_B");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path2);
		/** create 3 directory in first smart folder **/
		String strw123folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_A/strw123";
		String ajdf789folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_A/ajdf789";
		String Smart4321folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_A/smart4321";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(strw123folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(ajdf789folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Smart4321folder);
		/** copy some file into created folder */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", strw123folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/Do Not accept.mxf", ajdf789folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/LTA00000101.mxf", Smart4321folder);
		
		/** Create 3 sub folder in 2nd Smart Folder **/
		String strr321folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_B/strr321";
		String dirc334folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_B/dirc334";
		String picn879folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_B/picn879";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(strr321folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(dirc334folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(picn879folder);
		/** copy some file into created folder */
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/QC_TM_MXF_OP1a.mxf", strr321folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/258388d67.mxf", dirc334folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/Z0ICS9062605_01.mxf", picn879folder);
		
		String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		
		/** Register first Smart Folder **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path1);
		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is_in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path1,"Pre QC");
		/***   Now Add Post QC    ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{move});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path1,"Post QC");
		
		/** Register Second Smart Folder **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path2);
		/*** Adding the Pre QC condition   ***/
	    outermap= new TreeMap<String, TreeMap<String,String[]>>();
	    innemap  = new TreeMap<String, String[]>();
	    inneMap1 = new TreeMap<String, String[]>();
	    inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is_in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path2,"Pre QC");
		/***   Now Add Post QC    ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{move});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path2,"Post QC");
		
		/** Click on Global setting **/
		 Navigator.navigateTo("Global Settings");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Edit");
		 WebElement elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning");
		 elem.sendKeys("[a-p]{4}[7-9]{3}");
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");
		/***  Now Click on Resume watching  ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path1);
		list.add(path2);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		 /** check Do Not accept.mxf and LTA00000101.mxf is not scheduled **/
	    ArrayList<String> Tasklist= new ArrayList<String>();
		Tasklist=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : In Both the Smart folders Files should be picked only from 1 Smart folders and from rest 2 smart folders files should not be picked as per regex specified.", 1,"EQ",
				(Tasklist.size()==4 && Tasklist.contains("2232.mxf") && Tasklist.contains("LTA00000101.mxf") && Tasklist.contains("QC_TM_MXF_OP1a.mxf") && Tasklist.contains("258388d67.mxf")) ? 1:0,1);


}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_087 ..... ",
						1);
		/** Click on Global setting **/
		 Navigator.navigateTo("Global Settings");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Edit");
		 /** Check for Setting "Exclude folder from scanning" **/
			WebElement elem = SuiteUtility.accessSuiteUtility().getInputTag("excludedFolder");

			/** Now Specify Regular Expression as given in input  **/
			WebUtility.accessWebUtility().setElementText(elem, "");

			SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		 String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_A";
		 String path2=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_092_B";
		 File file = new File(path1);
			file.delete();
		File file1 = new File(path2);
			file1.delete();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

	}
}
