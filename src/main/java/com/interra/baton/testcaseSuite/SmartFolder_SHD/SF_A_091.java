package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_091 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can specify two or more folders for copy operation in default action in post-QC filter.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_091");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_091(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase       
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_091");
		String temp1 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/temp1";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(temp1);	
		String temp2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/temp2";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(temp2);
		String temp3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/temp3";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(temp3);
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
		inneMap1.put("Content", new String[]{"Content Type","is_in","MP4 File"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[]{temp1});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		 /**
		   * Now Adding the Default PostQC
		   */
		 outermap=new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   inneMap1.put("Copy", new String[]{temp2});
		   outermap.put("Perform these actions:", inneMap1);
		   SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Post QC");
		   
         /* Go to registred smartfolder */
			SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders");
			Browser.getBrowserInstance().delay(5);
			SmartFolder.accessSmartFolder().openSmartFolder(path);
			Browser.getBrowserInstance().delay(5);
		/* Click on Default Action */
			SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Default Actions");
		/* click on PostQC */	
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//label[text()='Post QC']"));
			WebUtility.accessWebUtility().clickElement(elem);
		/* Click on plus icon */
			SuiteUtility.accessSuiteUtility().clickOnPlusIcon("1.");
		/* Select copy from dropdown */
			WebElement elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@data-dojo-attach-point='widgetstable']//tr[2]//select[@data-dojo-attach-point='actiontypeselect']"));
			WebUtility.accessWebUtility().clickElement(elem1);
		/* pass temp3 location */	
			WebElement elem2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@data-dojo-attach-point='widgetstable']//tr[2]//option[text()='Copy']"));
			if(elem2.isDisplayed()){
				WebUtility.accessWebUtility().clickElement(elem2);
			}
			
			 WebElement elem3 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@data-dojo-attach-point='widgetstable']//tr[2]//input[@data-dojo-attach-point='inputBox']"));
			if(elem3.isDisplayed()){
				WebUtility.accessWebUtility().clickElement(elem3);
				elem3.sendKeys(temp3);
			}
		/* click on save button */
			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addActionsButton");
		  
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
	 		List<String> originlist1= new ArrayList<String>();
	 		List<String> filelist= new ArrayList<String>();
	 		originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(temp2),"(.*)", "pattern");
	 		originlist1=SuiteUtility.accessSuiteUtility().searchFiles(new File(temp3),"(.*)", "pattern");
	 		filelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
	 		System.out.println("The Original; list is   "+originlist+"   and the size is   "+originlist.size());
	 		if(originlist.size() ==1 && filelist.size() ==1 &&originlist1.size() ==1){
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

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_078 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\SF_A_091");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\temp1");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\temp2");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\temp3");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
