package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_995 {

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
		attributeMap.put("SCENARIO","Verify a column for 'Action Details' present in All Tasks page works properly for smart folder actions like QC, Move, Copy Report . -if file name and destination named in unicode characters.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_995");
		attributeMap.put("SVN_REVISION","94959");
	}

	public SF_A_995(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_995 ..... ",1);
		
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Actions Details");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_995");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String Move_SF_A_995_Unicode = SmartFolder.accessSmartFolder().getSmartFolderPath("ÙªÜªÓªãªÓ");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Move_SF_A_995_Unicode);
		String filePath = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"UniCodeSVC"+File.separator+"ÙªÜªÓªãªÓ.264",path);
		
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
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

		/***   Now Add Post QC    ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{Move_SF_A_995_Unicode});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");

		/***  After   adDding Post QC Edit The Filter   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[]{Move_SF_A_995_Unicode,"Detailed Report"});
		inneMap5.put("XML", new String[]{Move_SF_A_995_Unicode,"Detailed Report"});
		inneMap5.put("XLS", new String[]{Move_SF_A_995_Unicode,"Detailed Report"});
		inneMap5.put("BVR", new String[]{Move_SF_A_995_Unicode,"Detailed Report"});
		outermap.put("Copy Report", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");

		/***  Now Click on Resume watching  ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		Browser.getBrowserInstance().delay(30);
		
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("ÙªÜªÓªãªÓ.264")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/***  Validation Point ***/
		Browser.getBrowserInstance().delay(10);
		HashMap<Integer, ArrayList<String>> map2 = MonitorTask.accessMonitorTask().getActionDetailData("ÙªÜªÓªãªÓ.264");
		int count1 = 0;
		System.out.println(map);
		for(Map.Entry<Integer, ArrayList<String>> entry : map2.entrySet()) {
			ArrayList<String> str = entry.getValue();
			for(String itr: str) {
				if(itr.equals("1") || itr.equals("qc") || itr.equals("Test plan: Audio Test Plan")) {
					count1++;
				}
				if(itr.equals("2") || itr.equals("move") || itr.equals("To: "+Move_SF_A_995_Unicode)) {
					count1++;
				}
				if(itr.equals("3") || itr.equals("copy report") || itr.equals("Copy bvr report to "+Move_SF_A_995_Unicode)) {
					count1++;
				}
				if(itr.equals("4") || itr.equals("copy report") || itr.equals("Copy pdf report to "+Move_SF_A_995_Unicode)) {
					count1++;
				}
				if(itr.equals("5") || itr.equals("copy report") || itr.equals("Copy xls report to "+Move_SF_A_995_Unicode)) {
					count1++;
				}
				if(itr.equals("6") || itr.equals("copy report") || itr.equals("Copy xml report to "+Move_SF_A_995_Unicode)) {
					count1++;
				}
			}
			
		}
		TLM.accessTLM().addReport("[Report : Validation ] Action details are shown properly ", 1, "EQ", count1, 30);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_995 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/***    Delete Task.    ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_995");
		String Move_SF_A_995_Unicode = SmartFolder.accessSmartFolder().getSmartFolderPath("���������������");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(Move_SF_A_995_Unicode);
		
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Actions Details");
		AddRemove.put("Remove", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
		
	}
}

