package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_903 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that post-QC move / copy operation is working fine on audio channels criteria if the streams has more than one tracks.");
		attributeMap.put("JIRA_ID", "BTN-52395");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_903");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_903(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_903 ..... ",

				1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("SF_A_903");
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveSurround = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903_Surround");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveSurround);
		String moveStereo = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903_Setereo");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveStereo);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();

		SuiteUtility.accessSuiteUtility().filecopy(filePath
				+ "/Baton Customer/JIRA/Echostar technology/BTN-22054/Smart_HDi_issue/CUT_1bf22147-2997_Audio_6-2.MPG",
				path);
		
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_A_903", "SmartFolder REST API", null).getBody().asString()).optString("id", null);

		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "SF_A_903" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC_Surround" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[] { "Number of Channels", "greater than", "4" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveSurround });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC_Stereo" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[] { "Number of Channels", "less than", "5" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveStereo });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		

		/**
		 * Now Click on Resume watching
		 */

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("CUT_1bf22147-2997_Audio_6-2.MPG")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0,
					1);
			return;
		}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
	     int count = 0;
	     int flag=0;
			while(count<20){
				List<String> originlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				List<String> list_move_Surround= new ArrayList<String>();
				list_move_Surround=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveSurround),"(.*)", "pattern");
				List<String> list_move_Stereo= new ArrayList<String>();
				list_move_Stereo=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveStereo),"(.*)", "pattern");
				if(originlist.size()==0 && list_move_Surround.size()==1 && list_move_Stereo.size()==0){
			    	
			    		flag=1;
			    		break;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Move Action works properly on the basis of Audio Channels."
	  						 + " .. ", 1, "EQ", flag, 1);
     
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_406 ..... ", 1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("SF_A_903");
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903_Surround"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_903_Stereo"));
	}
}
