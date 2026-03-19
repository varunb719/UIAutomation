package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_987 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify a column for \"Action Details\" present in All Tasks page works properly for smart folder actions like QC, Copy, Correct , Execute Script.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_987");
		attributeMap.put("SVN_REVISION","95029");

	}

	public SF_A_987(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_987 ..... ",1);

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_987");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation_SF_A987 = SmartFolder.accessSmartFolder().getSmartFolderPath("moveLocation_SF_A987");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation_SF_A987);
		/***   Add Review Status in the current column from the configure columns.   ***/
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Actions Details");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",  new String[]{path});
		map.put("Name:", new String[]{ "SmartFolderAutomation"});

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MP3"+File.separator+"Main Hoon Don.mp3",path);
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Audio Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		String executablePath = null;
		String scriptPath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
			scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump/Script/Script.py";
		}
		else{
			executablePath = "/Applications/Baton/python/Python"; 
			scriptPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/Script/ABCD.py";
		}

		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostName"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{moveLocation_SF_A987});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		/*** After   adding Post QC Edit The Filter   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap6 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{moveLocation_SF_A987,"Detailed Report"});
		inneMap5.put("XML", new String[]{moveLocation_SF_A987,"Detailed Report"});
		inneMap5.put("XLS", new String[]{moveLocation_SF_A987,"Detailed Report"});
		inneMap5.put("BVR", new String[]{moveLocation_SF_A987,"Detailed Report"});
		outermap.put("Copy Report", inneMap5);
		inneMap6.put("Execute Script", new String[]{"Asynchronous",executablePath,scriptPath});
		outermap.put("Perform these actions", inneMap6);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");

		/*** Now Click on Resume watching   ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		
		Browser.getBrowserInstance().delay(30);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("Main Hoon Don.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", moveLocation_SF_A987+"/Main Hoon Don");
		
		/***  Validation Point ***/
		Browser.getBrowserInstance().delay(10);
		HashMap<Integer, ArrayList<String>> map2 = MonitorTask.accessMonitorTask().getActionDetailData("Main Hoon Don.mp3");
		int count1 = 0;
		for(Map.Entry<Integer, ArrayList<String>> entry : map2.entrySet()) {
			ArrayList<String> str = entry.getValue();
			for(String itr: str) {
				if(itr.equals("1") || itr.equals("qc") || itr.equals("Test plan: Audio Test Plan")) {
					count1++;
				}
				if(itr.equals("2") || itr.equals("move") || itr.equals("To: "+moveLocation_SF_A987)) {
					count1++;
				}
				if(itr.equals("3") || itr.equals("copy report") || itr.equals("Copy bvr report to "+moveLocation_SF_A987)) {
					count1++;
				}
				if(itr.equals("4") || itr.equals("copy report") || itr.equals("Copy pdf report to "+moveLocation_SF_A987)) {
					count1++;
				}
				if(itr.equals("5") || itr.equals("copy report") || itr.equals("Copy xls report to "+moveLocation_SF_A987)) {
					count1++;
				}
				if(itr.equals("6") || itr.equals("copy report") || itr.equals("Copy xml report to "+moveLocation_SF_A987)) {
					count1++;
				}
				if(itr.equals("7") || itr.equals("executescript") ) {
					count1++;
				}

			}

		}
		TLM.accessTLM().addReport("[Report : Validation ] Action details are shown properly ", 1, "EQ", count1, 32);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_987 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/***  Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String moveLocation_SF_A987 = SmartFolder.accessSmartFolder().getSmartFolderPath("moveLocation_SF_A987");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation_SF_A987);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_987");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		/**Restore Defaults for the Configure Column.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
	}
}
