package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_081 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify working of 'Execute Post QC' button if some post qc actions are already in queue or running state .>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_C_081");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_081(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_081 . ", 1);
		
		/**** Goto Baton Hidden settings page > Baton settings. ****/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
//		try{
//			Home.accessHome().batonLogin("admin","admin", 1);
//		}
//		catch(Exception e){
//			System.out.println("Baton is login state");
//		}
		
		/**** Enable setting "Allow option to execute post qc actions anytime". ****/
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		if(check.isSelected()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already checked ", 1, "EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box to enable ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}
		
		WebElement click = CommonUtility.getElement("SAVE");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(click), 1);
		
		WebUtility.accessWebUtility().navigateToPage("#Folders", 1);
		
		/**** Register a smart folder :- ****/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String quartine = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";		
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(quartine);
		
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MP3/ABC.mxf", path);
				
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
		/**
	     * Adding the Pre QC condition
	     */
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innermap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("QC", new String[]{"Audio Test Plan"});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		/**
		 * Now Add Post QC
		 */
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innermap= new TreeMap<String, String[]>();
		innerMap1= new TreeMap<String, String[]>();
		innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Move", new String[]{quartine});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		/**** Schedule a stream through smart folder . ****/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		list.clear();
		Browser.getBrowserInstance().delay(30);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
        if(list.size()==1 && list.get(0).equals("ABC.mxf")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
        	 return;
        }
		
		/**** Deleting file after post QC action ***/
		File file = new File(quartine+"/ABC.mxf");
		if(file.exists()){
			file.delete();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful and deleted", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful and deleted", 1, "EQ", 0, 1);
		}

		/*** copying file for post qc action ****/
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MP3/ABC.mxf", path);
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("ABC.mxf");
		
		/**** While post-qc actions are still in running state , click on "Execute Post QC Actions" button present at top of VR. ****/
		WebElement QC = VerificationReportOR.getDisplayedElement("EXECUTE_POST_QC");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Execute Post QC Actions button.(Started)", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(QC), 1);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Post-qc actions are still in running state, Clicked on Execute Post QC Actions button.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(QC), 1);
		
		Browser.getBrowserInstance().delay(0.5);
		
		int flag = 0;
		String str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);
		if(str.contains("'POSTQC' filter passed successfully and started executing Post-QC action.")){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message should be given 'Actions are in running state for this task'.", 1, "EQ",
				flag, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_081 ..... ",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String playout = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		String quartine = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(playout);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(quartine);
		
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		if(check.isSelected()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box.", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already unchecked ", 1, "EQ",1,1);
		}
		
		WebElement click = CommonUtility.getElement("SAVE");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(click), 1);
	}
}
