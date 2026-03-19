package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_918 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that reference files can be scheduled through shortcuts via Smart Folders");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_918");
		attributeMap.put("SVN_REVISION","95189");
	}

	public SF_A_918 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_918 .....",1);
		ArrayList<String> list1= new ArrayList<String>();
		list1.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list1);
		/*** Register Smart Folder  ***/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_918");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copyReport_SF_A_918 = SmartFolder.accessSmartFolder().getSmartFolderPath("copyReport_SF_A_918");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport_SF_A_918);
		
		/*** Copy shortcut file from local to Shared  the shortcut file is being created from SAS storage***/
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "ShortCutsFile" + File.separator + "PKL_623e3f3d-ee7f-4729-9322-d6272bf349db.xml - Shortcut.lnk";
		SuiteUtility.accessSuiteUtility().filecopy(filePath, path);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/*** Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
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

		/***   Now Add Post QC   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{copyReport_SF_A_918});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		/*** Now Click on Resume watching    ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = MonitorTask.accessMonitorTask().getScheduledTask("BedtimeStories_TSR-1_F_EN-XX_US-GB_51_2K_DI_20080910_TDC");
		TLM.accessTLM().addReport("[SF_A_918 ]: Original file is scheduled instead of Shortcut file ", 1, "EQ", flag, 1);
		String file = copyReport_SF_A_918+File.separator+"PKL_623e3f3d-ee7f-4729-9322-d6272bf349db.xml - Shortcut.lnk";
		File f = new File(file); 
		TLM.accessTLM().addReport("[SF_A_918 ]: Shortcut is being copy instead of original file", 1, "EQ", f.exists()?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_918 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		Folders.accessFolders().addPatternExtension("xml", "Extension");
		/***  Delete Task.   ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_918");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String copyReport_SF_A_918 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"copyReport_SF_A_918";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport_SF_A_918);
	}
}