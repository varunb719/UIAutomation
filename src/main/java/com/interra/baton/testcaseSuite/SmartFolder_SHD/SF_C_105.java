package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_105 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Setting \"Consider Folder as package\" has been added in smart folder settings to "
				+ "Post Qc all the files of a folder And Post QC the whole Package without leaving and file and folder at smart folder level even if files are not related or referenced file with Master files");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_105");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_105(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_105.", 1);
		
		/*** Register a Folder as Smart folder with Pre QC as Content Type is IMF with Action as QC with Test plan ***/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String move = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innermap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("Content", new String[]{"Content Type","is in","Interoperable Master Format"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("QC", new String[]{"ALLFORMATTESTPLAN_NEW"});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		/*** Add a Post QC for Verifcation result as Fail with post Qc action as Move to destination ***/
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innermap= new TreeMap<String, String[]>();
		innerMap1= new TreeMap<String, String[]>();
		innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PostQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Move", new String[]{move});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		/*** Now go to Smart folder setting page ***/
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
		
		/*** check for Setting "Consider Folder as Package" ***/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");
		
		/*** Now Enable the setting and Specify the Name of master File, In this Case Mention the PKL file name of IMF ***/
		try{
			WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Consider folder as package");

			if(!elem.isSelected()){
				JavascriptExecutor exc = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
				exc.executeScript("arguments[0].click();", elem);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Enable the setting \"Consider Folder as Package\"", 1, "EQ",
						elem.isSelected()?1:0, 1);
			}
		}catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Enable the setting \"Consider Folder as Package\"\n"+e.getMessage().toString(), 1, "EQ",
					0, 1);
		}
		
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputTag("editmainfileregex"), "dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml");
		
		/*** Now Save the settings ***/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		
		/*** Start the Smart folder Scanning ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		/*** Now copy a IMF package file ***/
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\IMFStreams\\GIC_IMF_Registry_YUV422_videorg_20140114", path);
		
		/*** Wait for Verification to Happen and Post Qc to start ***/
		list.clear();
		Browser.getBrowserInstance().delay(30);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/*** check when Post QC is compelted ***/
		int count = 0;
		while(count<70){

			List<String> originlist= new ArrayList<String>();
			List<String> movelist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(move),"(.*)", "pattern");
			if(originlist.size()==0){
				if(movelist.size()==6 && movelist.contains("dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml")){
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : All Files whether they are referenced or not should be moved with the Package folder."
									+ " .. ", 1, "EQ", 1, 1);
					return;
				}

			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : All Files whether they are referenced or not should be moved with the Package folder."
						+ " .. ", 1, "EQ", 0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_105", 1);
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String move = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_1";

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}
