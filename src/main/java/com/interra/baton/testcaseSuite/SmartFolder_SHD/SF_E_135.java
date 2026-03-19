package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_135 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if Reference File are Present inside a Smart Folder and if Setting \"This folder contains "
				+ "only single file assets\" is enabled then Baton would schedule all files and would not check for any reference File");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_135");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_E_135(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_135.", 1);
		
		ArrayList<String> ext = new ArrayList<>();
		ext.add("xml");
		Folders.accessFolders().deleteIgnoredFileExtension(ext);
		/*** Register of folder as a smart folder with pre QC filter as file name matches as * with action as QC with Test plan ***/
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
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("QC", new String[]{"ALLFORMATTESTPLAN_NEW"});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		/*** Now Register a post QC filter with filter selection as filename matches * and Action type as move  ***/
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		innermap= new TreeMap<String, String[]>();
		innerMap1= new TreeMap<String, String[]>();
		innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PostQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Move", new String[]{move});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		/*** In smart folder settings enable the setting "this folder contains single file assests"  ***/
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");

		try{
			WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("This folder contains only single file assets");

			if(!elem.isSelected()){
				JavascriptExecutor exc = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
				exc.executeScript("arguments[0].click();", elem);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting \"This Folder contain Single File asset\" should "
						+ "be present in smart folder setting under advanced seting column and by Default this setting should be disabled\n", 1, "EQ",
						elem.isSelected()?1:0, 1);
			}
		}catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting \"This Folder contain Single File asset\" should "
					+ "be present in smart folder setting under advanced seting column and by Default this setting should be disabled\n"+e.getMessage().toString(), 1, "EQ",
					0, 1);
		}
		
		/*** Save the smart folder settings and resumed scanning of smart folder ***/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		/*** Now place one IMF Package File in smart folder ***/
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath + "\\Baton Regression\\Oliver_Data\\Data1\\"
				+ "TestStreams\\IMFStreams\\GIC_IMF_Registry_YUV422_videorg_20140114", path);
		
		/*** Wait for the file to get picked and come for Verification ***/
		list.clear();
		Browser.getBrowserInstance().delay(30);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All Files present in that Package should get scheduled.", 1, "EQ",
				list.size()==6?1:0, 1);
		
		/*** Check the Dbaton logs and check for the content info related information in logs ***/
		int flag = 0;
		File file1 = new File("C:\\Baton\\dbaton\\var\\logs\\baton.log");
		if (file1.isFile()) {
			BufferedReader br = null;
			try {
				String sCurrentLine;
				br = new BufferedReader(
						new FileReader(file1));
				while ((sCurrentLine = br.readLine()) != null) {
					{
						if(sCurrentLine.contains(("Skipping content info for "+path+"\\dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml").replace("/", "\\"))){
							flag=1;
							break;
						}
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Dbaton Log as Setting \"This folder contains only single file assets\" "
				+ "is enabled So Content info should not run for that File and in Logs Content info run Related info should not be present.", 1, "EQ",
				flag, 1);
		
		/*** Check once files verification is done and post QC action happened ***/
		int count = 0;
		while(count<70){

			List<String> originlist= new ArrayList<String>();
			List<String> movelist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(move),"(.*)", "pattern");
			if(originlist.size()==0){
				if(movelist.size()==6 && movelist.contains("8faaa7e7-451c-4a79-a5c6-5b168dea0b56_cpl.xml") && movelist.contains("ASSETMAP.xml") && movelist.contains("dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml")
						&& movelist.contains("IMF_Clip_J2K_Seq_2398_FullRg___2_wav.mxf") && movelist.contains("telescope_fullrg-SourceVideoClip1.mxf") && movelist.contains("VOLINDEX.xml")){
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : move operation is working fine....."
									+ " .. ", 1, "EQ", 1, 1);
					return;
				}

			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_135", 1);
		ArrayList<String> ext = new ArrayList<>();
		ext.add("xml");
		Folders.accessFolders().addIgnoredFileExtension(ext);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	}
}
