package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PostgresUtil;

import io.restassured.response.Response;

public class SF_C_124 {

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
				"Verify that in case the task is deleted + PostQc is done + SF deleted then Scanrecord is deleted");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_124");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_124(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_124 ..... ",

				1);
		
		
//		Empty Scan Record Table.
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
		/** Register Smart Folder**/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_124");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_124_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		Response smartFolder = null;
		JSONObject responseobj;
		String SFId ;
		smartFolder = RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_C_124" , "SmartFolder REST API", null);
		responseobj = new JSONObject(smartFolder.getBody().asString());
		SFId = responseobj.getString("id");
		
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innermap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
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
		innerMap2.put("Move", new String[]{moveLocation});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		
		
		
		/*** Now Click on Resume watching */

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/example.mxf", path);
		list.clear();
		list.add("example.mxf");
		Boolean expected =  MonitorTask.accessMonitorTask().waitForExpectedFilesUsingAPI_For_SF(list);
		if (!expected) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The Expected file " + list + " has not come with in timelimit.", 1, "EQ", 0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 int count = 0;
		 int flag = 0;
			while(count<30){
				
				List<String> sourcelist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				sourcelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+sourcelist  + "The size of the original list is   "+sourcelist.size());
				System.out.println("The value of the defaultlist list is   "+movelist  + "The size of the defaultlist list is   "+movelist.size());
				
				if(movelist.size()== 1 && sourcelist.size()==0 ){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine for Smart Folder......"
			      						 + " .. ", 1, "EQ", 1, 1);
			    		flag=1;
			    		break;
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			if(flag==0) {
				this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine for Smart Folder......"
	      						 + " .. ", 1, "EQ", 0, 1);
				return;
				
			}
		Browser.getBrowserInstance().delay(5);
		RestApiCaller.accessRestApiCaller().deleteSmartFolder(SFId, null);
//		String [] sfpath = new String[1];
//		sfpath[0] = path;
//		SmartFolder.accessSmartFolder().deleteSmartFolder(sfpath, 0);

		Browser.getBrowserInstance().delay(5);
		List<List<Object>> rows_smartfolders_scanrecord = null;
		try {
			rows_smartfolders_scanrecord = PostgresUtil.accessPostgresUtil().fetchAllRows("smartfolders_scanrecord");
			this.objBrowser.objTLM.addReport(
					" [SmartFolder] : No Scan Records of file available after Not deleting the file>> POST QC Done >> Smart Folder is deleted.", 1,
					"EQ", rows_smartfolders_scanrecord.size() == 1 ? 1 : 0, 1);

		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [Exception : SmartFolder] : Exception Occured while validating the scan records post deletionn of smart folder.",
					1, "EQ", 0, 1);
			e.printStackTrace();
		}
		PostgresUtil.accessPostgresUtil().close_Connection();

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_124 ..... ", 1);
		PostgresUtil.accessPostgresUtil().close_Connection();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_124");
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_124_moveLocation");

	}

}
