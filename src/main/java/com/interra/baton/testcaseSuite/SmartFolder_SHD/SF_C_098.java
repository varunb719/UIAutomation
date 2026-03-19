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
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_098 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check multiple values are specified in Exclude Folder from scanning specified at smart folder level.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_098");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_098(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_098", 1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_098");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		/** create 3 subfolder in smart folder **/
		String strw123folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_098/strw123";
		String asdf789folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_098/ajdf789";
		String Smart4321folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_098/smart4321";
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(strw123folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(asdf789folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Smart4321folder);
		/** copy some file into created folder */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", strw123folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/Do Not accept.mxf", asdf789folder);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/LTA00000101.mxf", Smart4321folder);

		String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		/** Register Smart Folder **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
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
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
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
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		 /** open settings in SmartFolder **/
		Navigator.navigateTo("Smart Folders");
	    SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
	    /** Click on edit button **/
	    SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
	    WebElement regexInput1 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning",1);
	    /** Pass regular expression in settings of smartFolder */
	    regexInput1.sendKeys("[a-p]{4}[7-9]{3}");
	    SuiteUtility.accessSuiteUtility().clickOnPlusIcon("Exclude folder from scanning");
	    WebElement regexInput2 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning",2);
	    regexInput2.sendKeys("[a-t]{5}[1-9]{4}");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		 /** check Do Not accept.mxf and LTA00000101.mxf is not scheduled **/
		 ArrayList<String> Tasklist= new ArrayList<String>();
		 Tasklist=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is  not Scheduled by ajdf789 and Smart4321 folder .......", 1,"EQ",(Tasklist.size()==1 && Tasklist.contains("2232.mxf")) ? 1:0,1);

}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_098 ..... ",1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	    String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_098");
		 System.out.println(path1);
		 SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path1);	
}
}
