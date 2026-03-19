package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_092 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify on one content location: Verify that Baton shows the activity log of smart folder.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_092");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase       
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_092");
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/temp92";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyLocation);	
		
		/** copy some file into created folder */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", path);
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
		inneMap2.put("Copy", new String[]{copyLocation});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		/***  Now Click on Resume watching  ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(10);
		/** Wait for Task finished */
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /** check 2232.mxf file is scheduled **/
		 ArrayList<String> Tasklist= new ArrayList<String>();
		 Tasklist=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is  Scheduled by smartFolder folder .......", 1,"EQ",(Tasklist.contains("2232.mxf")) ? 1:0,1);
	     
	     /* check PostQC filter */
	     int count = 0;
	     while(count<70){
	 		List<String> originlist= new ArrayList<String>();
	 		List<String> filelist= new ArrayList<String>();
	 		originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)", "pattern");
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
	     /*check Activity Log */
	     Navigator.navigateTo("Smart Folders");
		SmartFolder.accessSmartFolder().NavigateToSFActivityLogs(path);
			
			Browser.getBrowserInstance().delay(10);
			String xpath = "//div[@data-dojo-attach-point = 'logswindow']";
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));			
			String text = elem.getText();
			int textCount = 0;
			if(text!=null && text.contains("copy completed")){
				textCount = 1;
			}
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : All logs are displayed .......", 1,"EQ",textCount,1);
	   
	     
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_092 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\SF_A_092");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\temp92");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}


}
