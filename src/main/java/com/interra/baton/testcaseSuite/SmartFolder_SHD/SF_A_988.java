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
public class SF_A_988 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify a column for 'Action Details' present in All Tasks page works properly for virtual smart folder.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_988");
		attributeMap.put("SVN_REVISION","95033");
	}

	public SF_A_988(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_988 ..... ",1);
		
		/***   Add Review Status in the current column from the configure columns.   ***/
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Actions Details");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_988");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String Move_SF_A_988 = SmartFolder.accessSmartFolder().getSmartFolderPath("Move_SF_A_988");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Move_SF_A_988);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MP4Streams"+File.separator+"Shakira.mp4", path);

		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		/*** Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();


		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF"});
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name",new String[]{"PREQC"} );
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF"});
		outermap.put("VirtualSmartFolder", innemap4);

		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[]{Move_SF_A_988});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		/***  After   adding Post QC Edit The Filter   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		outermap.put("VirtualSmartFolder", innemap4);
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{Move_SF_A_988,"Detailed Report"});
		inneMap5.put("XML", new String[]{Move_SF_A_988,"Detailed Report"});
		inneMap5.put("XLS", new String[]{Move_SF_A_988,"Detailed Report"});
		inneMap5.put("BVR", new String[]{Move_SF_A_988,"Detailed Report"});
		outermap.put("Copy Report", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		//

		map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name",new String[]{"PREQC"} );
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[]{"Virtual_SF"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");


		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if( list.contains("Shakira.mp4")){
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct files has been scheduled...............", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct files has been scheduled.....   "+ list+".................", 1,"EQ",0,1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/***  Validation Point ***/
		Browser.getBrowserInstance().delay(10);
		HashMap<Integer, ArrayList<String>> map2 = MonitorTask.accessMonitorTask().getActionDetailData("Shakira.mp4");
		int count1 = 0;
		System.out.println(map);
		for(Map.Entry<Integer, ArrayList<String>> entry : map2.entrySet()) {
			ArrayList<String> str = entry.getValue();
			for(String itr: str) {
				if(itr.equals("1") || itr.equals("qc") || itr.equals("Test plan: AllFormatTestPlan")) {
					count1++;
				}
				if(itr.equals("2") || itr.equals("copy") || itr.equals("To: "+Move_SF_A_988)) {
					count1++;
				}
				if(itr.equals("3") || itr.equals("copy report") || itr.equals("Copy bvr report to "+Move_SF_A_988)) {
					count1++;
				}
				if(itr.equals("4") || itr.equals("copy report") || itr.equals("Copy pdf report to "+Move_SF_A_988)) {
					count1++;
				}
				if(itr.equals("5") || itr.equals("copy report") || itr.equals("Copy xls report to "+Move_SF_A_988)) {
					count1++;
				}
				if(itr.equals("6") || itr.equals("copy report") || itr.equals("Copy xml report to "+Move_SF_A_988)) {
					count1++;
				}
			}

		}
		System.out.println(count1);
		TLM.accessTLM().addReport("[ SF_A_988 : Report Validation ] : Action details are shown properly ", 1, "EQ", count1, 30);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_988..... ", 1);
		/***  Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolder();
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF");
		}
		catch(Exception e){
		}
		String path1 = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_988");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path1);
		String Move_SF_A_988 = SmartFolder.accessSmartFolder().getSmartFolderPath("Move_SF_A_988");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(Move_SF_A_988);
		/**Restore Defaults for the Configure Column.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
	}
}
