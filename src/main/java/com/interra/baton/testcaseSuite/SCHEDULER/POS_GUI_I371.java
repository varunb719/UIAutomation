package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.sun.jna.platform.FileUtils;

public class POS_GUI_I371 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify if the Master package and other referred package are placed at separate locations than the Supplemental package");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I371");
		attributeMap.put("SVN_REVISION","95678");
	}

	public POS_GUI_I371 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I371", 1);
		ArrayList<String> list = new ArrayList<String>();
		list.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_I371");
		/***   Clean Project Directory.  ***/ 
		String oldDir = "C:"+File.separator+"Baton"+File.separator+"projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);
		
		/***  Prerequisiste : Place the VF2 and OV folders to some other location and register this content location in Baton.   ***/
		String Sata = SuiteUtility.accessSuiteUtility().get88Location();
		
		String Filepath1 = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Filepath1, path+File.separator+"IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");

		
		String Filepath2 = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2";
		SuiteUtility.accessSuiteUtility().directorycontentcopy(Filepath2, path+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		
		String file = Sata+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV\\PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml";
		
		ArrayList<String>assetList = new ArrayList<>();
		assetList.add(path+File.separator+"IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
		assetList.add(path+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
		
		Folders.accessFolders().verifyFileAddingAsset(file,assetList,"Material eXchange Format (MXF) Test Plan", "Verify");
		Browser.getBrowserInstance().delay(4);
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		String SharedLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath();

		String Result =SharedLocation+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"POS_GUI_I371"+File.separator+"IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2,"+
			       SharedLocation+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"POS_GUI_I371"+File.separator+"IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV";		        
		
		HashMap<String,String> data = new  HashMap<String,String>();
		String Path = "";
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("in-process")){
					System.out.println("in-process folder");
				}else{
					Path = oldDir + "\\" + name;
					data = Checkers.accessCheckers().getCheckercfgDetail(Path);
					System.out.println(data);
				}
			}
		}
		System.out.println(Result.replace(" ", ""));
		System.out.println(data.get("auxfilepath"));
		TLM.accessTLM().addReport(" REPORT | TestCases ] : auxfilepath reported correctly",1, "EQ", data.get("auxfilepath").contains(Result.replace(" ", ""))  ?1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I371.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_I371");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}
}
