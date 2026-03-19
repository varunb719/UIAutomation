package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class SF_C_079 {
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
		attributeMap.put("SCENARIO","<Verify working of 'Execute Post QC' button even though Post QC Action executes properly>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_C_079");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_079(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_079 . ", 1);
		
		/**** Goto Baton Hidden settings page > Baton settings. ****/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
//		Home.accessHome().batonLogin("admin", "admin", 1);
		
		
		
		/**** Enable setting "Allow option to execute post qc actions anytime". ****/
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", check);
		
		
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
		
		/**** Register a smart folder having post-qc actions. ****/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String playout = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		String quartine = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(playout);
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
		
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innerMap3= new TreeMap<String, String[]>();
		innerMap3.put("PDF", new String[]{playout,"Detailed Report"});
		outermap.put("Copy Report", innerMap3);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		
		/**** Schedule a stream through smart folder . ****/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		/**** Let post-qc action get complete. ****/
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
        
		/**** Open Report preview of the stream. ****/
		MonitorTask.accessMonitorTask().getReportPreviewClick("ABC.mxf");
		Browser.getBrowserInstance().delay(3);
		WebElement action = MonitorTaskOR.getDisplayedElement("ACTION_DETAILS");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on action detail. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(action), 1);
		Browser.getBrowserInstance().delay(2);
		WebElement qc_action = MonitorTaskOR.getDisplayedElement("EXECUTE_POST_QC");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Button for 'Execute Post QC Actions' should be shown in 'Report Preview'.", 1, "EQ",
				(qc_action!=null)?1:0, 1);
		Browser.getBrowserInstance().delay(1);
		WebElement cancel = MonitorTaskOR.getDisplayedElement("CANCEL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Closed POP UP", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(cancel), 1);
		
		/**** Deleting file after post QC action ***/
		File file = new File(quartine+"/ABC.mxf");
		if(file.exists()){
			file.delete();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful and deleted", 1, "EQ", 1, 1);
		}
		else
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful and deleted", 1, "EQ", 0, 1);
		
		file = new File(playout+"/ABC.pdf");
		if(file.exists()){
			file.delete();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report operation Successful and deleted", 1, "EQ", 1, 1);
		}
		else
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report operation Successful and deleted", 1, "EQ", 0, 1);
		
		/*** copying file for post qc action ****/
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MP3/ABC.mxf", path);
		
		/**** Open VR of the stream. ****/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("ABC.mxf");
		
		/**** Click on "Execute Post QC Actions" button present at top of VR. ****/
		WebElement QC = VerificationReportOR.getDisplayedElement("EXECUTE_POST_QC");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Button works properly.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(QC), 1);
		
		/**** Goto "Task Action Detail". ****/
		WebElement task_action = VerificationReportOR.getElement("TASK_ACTION");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on task action detail button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(task_action), 1);
		
		int flag = 0;
		List<WebElement> loc_m = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='move']//following::td[1]"));
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='move']//following::img[2]"))){
			if(elem.getAttribute("progress").contains("100") && loc_m.get(0).getText().contains(quartine)){
				flag++;
			}
		}
		List<WebElement> loc_c = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='copy report']//following::td[1]"));
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='copy report']//following::img[2]"))){
			if(elem.getAttribute("progress").contains("100") && loc_c.get(0).getText().contains(playout)){
				flag++;
			}
		}
		
		System.out.println(flag);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Move , copy reports operation is shown as completed."
				+ "Also move , copy reports operation gets complete for given stream.", 1, "EQ", flag, 2);
		
		Browser.getBrowserInstance().delay(60);
		file = new File(quartine+"/ABC.mxf");
		if(file.exists()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful again", 1, "EQ", 1, 1);
		}
		else
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Stream Move operation Successful again", 1, "EQ", 0, 1);
		
		file = new File(playout+"/ABC.pdf");
		if(file.exists()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report operation Successful again", 1, "EQ", 1, 1);
		}
		else
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Copy Report operation Successful again", 1, "EQ", 0, 1);
					
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_079 ..... ",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String playout = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		String quartine = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(playout);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(quartine);
		
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
//		Home.accessHome().batonLogin("admin", "admin", 1);
		
		/**** Enable setting "Allow option to execute post qc actions anytime". ****/
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", check);
		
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
