package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_289 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can manually submit the files from a sub- folder placed inside the smart folder and obey all the pre-QC and post-QC criteria.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_289");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_289(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase       
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_289");
		String subfolder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_289/temp289";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(subfolder);	
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";	
		
		/** copy some file into created folder */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", subfolder);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/LTA00000101.mxf", subfolder);
		/** Register Smart Folder **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		/***   Now Add Post QC    ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{moveLocation});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
        /** Explore the file for verify */
		Folders.accessFolders().searchFilePathUsingBreadCrumb(subfolder + "/2232.mxf");
		/** Click on Verify */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Verify");
		/** Click on Apply existing */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Apply Existing");
		/** check file is scheduled or not **/
		Navigator.navigateTo("Tasks");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** check LTA00000101.mxf file is not scheduled **/
		 ArrayList<String> Tasklist= new ArrayList<String>();
		 Tasklist=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is  Scheduled by smartFolder folder .......", 1,"EQ",(!Tasklist.contains("LTA00000101.mxf")) ? 1:0,1);
		
		  int count = 0;
		     while(count<70){
		 		List<String> originlist= new ArrayList<String>();
		 		List<String> filelist= new ArrayList<String>();
		 		originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
		 		filelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		 		System.out.println("The Original; list is   "+originlist+"   and the size is   "+originlist.size());
		 		if(originlist.size() ==1 && filelist.size() ==1){
		 			this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
		      						 + " .. ", 1, "EQ", 1, 1);
		 			return;
		 			
		 		}
		 		else{
		 	   		count+=1;
		 	   		Browser.getBrowserInstance().delay(10);
		 	   	}
		     }


	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_289 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\SF_A_289");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\quar_2");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}


}
