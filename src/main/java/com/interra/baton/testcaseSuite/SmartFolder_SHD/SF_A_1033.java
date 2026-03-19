package com.interra.baton.testcaseSuite.SmartFolder_SHD;


import java.util.*;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_1033 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/* Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO","Check that 'Started At and Finished At' rows are displayed with time in Action details in Task page, Report Preview and Task Action Details in VR when files is scheduled from smart folder\r\n"
				+ "\r\n"
				+ "Re-run post qc");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_1033");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_1033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_1033 ..... ",1);

		/** register a smart folder**/
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String mov = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";	
		String mov1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(mov);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(mov1);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MP4Streams\\CCD_final.mp4", path);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Global Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path,"Pre QC");

		/**in Post qc with move operation and with all reports option**/ 

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innemap= new TreeMap<String, String[]>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{mov});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innerMap3= new TreeMap<String, String[]>();
		innerMap3.put("PDF", new String[] {"With File"});
		innerMap3.put("XML", new String[] {"With File"});
		innerMap3.put("XLS", new String[] {"With File"});
		innerMap3.put("BVR", new String[] {"With File"});
		innerMap3.put("JSON", new String[] {"With File"});
		outermap.put("Copy Report", innerMap3);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innemap= new TreeMap<String, String[]>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC1"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[]{"Verification Result","is in","Success"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{mov1});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innerMap3= new TreeMap<String, String[]>();
		innerMap3.put("PDF", new String[] {"With File"});
		innerMap3.put("XML", new String[] {"With File"});
		innerMap3.put("XLS", new String[] {"With File"});
		innerMap3.put("BVR", new String[] {"With File"});
		innerMap3.put("JSON", new String[] {"With File"});
		outermap.put("Copy Report", innerMap3);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC1");
		/**When move operation is going on navigate to report preview and cancel the remaining operation**/
		/**** Schedule a stream through smart folder . ****/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up files which have been added in meantime");

		/**** Let post-qc action get complete. ****/
		list.clear();
		//Browser.getBrowserInstance().delay(20);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.size()==1 && list.get(0).equals("CCD_final.mp4")){
			this.objBrowser.objTLM
			.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);

		}
		else{
			this.objBrowser.objTLM
			.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		int count = 0;
		while(count<30){

			List<String> originlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			List<String> movelist= new ArrayList<String>();
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(mov),"(.*)", "pattern");

			if(originlist.size()==0 &&  movelist.size()==1 ){
				if(movelist.contains("CCD_final.mp4")){
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS :Action defined in the first filter is working correctly................."
									+ " .. ", 1, "EQ", 1, 1);
					break;
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS :Action defined in the first filter is working correctly................."
									+ " .. ", 1, "EQ", 0, 1);
					return;
				}
			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		/**** Open Report preview of the stream. ****/
		//MonitorTask.accessMonitorTask().waitForTaskFinished();
		MonitorTask.accessMonitorTask().getReportPreviewClick("CCD_final.mp4");

		WebElement action = MonitorTaskOR.getDisplayedElement("ACTION_DETAILS");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on action detail. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(action), 1);
		Browser.getBrowserInstance().delay(80);
		/**Check Action details in Task page, Report Preview and Task Action Details**/
		WebElement elem=SuiteUtility.accessSuiteUtility().getTdText("move");
		WebElement e=elem.findElement(By.xpath(".//following::td[2]"));
		WebElement e1=elem.findElement(By.xpath(".//following::td[3]"));
		if(!e.getText().contains("---") || !e1.getText().contains("---")) {
			TLM.accessTLM().addReport("Started At and Finished At' rows should be displayed with time for move operation.", 1,"EQ",1,1);
		}
		else {
			TLM.accessTLM().addReport("Started At and Finished At' rows should be displayed with time for move operation.", 1,"EQ",0,1);
		}

		WebElement cancel = MonitorTaskOR.getDisplayedElement("CANCEL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Closed POP UP", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(cancel), 1);

		WebUtility.accessWebUtility().refreshBrowser();
		Map<String,ArrayList<String>> m=VerificationReport.accessVerificationReport().openVRInNewWindow("CCD_final.mp4");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Re-Run Post QC Actions");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(m);

		count = 0;
		while(count<30){

			List<String> originlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			List<String> movelist= new ArrayList<String>();
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(mov1),"(.*)", "pattern");

			if(originlist.size()==0 &&  movelist.size()==1 ){
				if(movelist.contains("CCD_final.mp4")){
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS :Action defined in the first filter is working correctly................."
									+ " .. ", 1, "EQ", 1, 1);
					break;
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS :Action defined in the first filter is working correctly................."
									+ " .. ", 1, "EQ", 0, 1);
					return;
				}
			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		MonitorTask.accessMonitorTask().getReportPreviewClick("CCD_final.mp4");

		WebElement action1 = MonitorTaskOR.getDisplayedElement("ACTION_DETAILS");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on action detail. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(action1), 1);
		Browser.getBrowserInstance().delay(3);
		WebElement arr=SuiteUtility.accessSuiteUtility().getTdText("To: " + SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1");
		WebElement arr1=arr.findElement(By.xpath(".//following::td[1]"));
		WebElement arr2=arr.findElement(By.xpath(".//following::td[2]"));
		if(!arr1.getText().contains("---") && !arr2.getText().contains("---")) {
			TLM.accessTLM().addReport("Started At and Finished At' rows should be displayed with time", 1,"EQ",1,1);	
		}
		else {
			TLM.accessTLM().addReport("Started At and Finished At' rows should be displayed with time", 1,"EQ",0,1);
		}


	}
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_1033 ..... ",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();


	}
}

