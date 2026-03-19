package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_917 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on one content location: Verify that shortcuts can be verified through 'Default Actions' of Smart Folder");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_917");
		attributeMap.put("SVN_REVISION","95167");
	}

	public SF_A_917(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_917 .....",1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_917");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		
		/*** Copy shortcut file from local to Shared  the shortcut file is being created from SAS storage***/
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "ShortCutsFile" + File.separator + "Err_Omkara - Shortcut.lnk";
		SuiteUtility.accessSuiteUtility().filecopy(filePath, path);
		String copyReport_SF_A_917 = SmartFolder.accessSmartFolder().getSmartFolderPath("copyReport_SF_A_917");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport_SF_A_917);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/*** Now Adding the Default Pre QC  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		outermap=new TreeMap<String, TreeMap<String,String[]>>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap1.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Pre QC");

		/*** Adding Default PostQC Action ***/
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap1.put("Move", new String[]{copyReport_SF_A_917});
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Post QC");
		/*** Now Click on Resume watching    ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("Err_Omkara.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = MonitorTask.accessMonitorTask().getScheduledTask("Err_Omkara.mp3");
		TLM.accessTLM().addReport("[SF_A_917 ]: Original file is scheduled instead of Shortcut file ", 1, "EQ", flag, 1);
		String file = copyReport_SF_A_917+File.separator+"Err_Omkara - Shortcut.lnk";
		File f = new File(file); 
		TLM.accessTLM().addReport("[SF_A_917 ]: Shortcut is being copy instead of original file at UNC Location", 1, "EQ", f.exists()?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_917 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/***  Delete Task.   ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "WatchDump"+File.separator+"SF_A_917";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String copyReport_SF_A_917 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"copyReport_SF_A_917";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport_SF_A_917);
	}
}