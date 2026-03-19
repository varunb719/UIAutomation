package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PostgresUtil;

public class SF_A_438 {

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
		attributeMap
				.put("SCENARIO",
						"<Check that Encrypted HLS files are copy to the target folder when we schedule file through smart folder....>"+
						"Verify that scan record for reference files are cleaned up and scan record for parent file is retained when files are run from smartfolder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_438, SF_C_117");
		attributeMap
				.put("SVN_REVISION",
						"67405");
	}

	public SF_A_438(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_438, SF_C_117, SF_C_119 ..... ",
		
						1);
		
		
		String query = "DELETE FROM smartfolders_scanrecord";
		
		Object rowsaffected = PostgresUtil.accessPostgresUtil().runQuery(query);
		this.objBrowser.objTLM
		.addReport(" [SmartFolder] : Rows Have been successfully deleted. Number of Rows deleted are >>" + rowsaffected.toString()  , 1,"EQ",1,1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		
		 SuiteUtility.accessSuiteUtility().directorycontentcopy(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\HLS_Encrypted\\5.4\\F02003513____101332001", path);
		  List<String> originlist= new ArrayList<String>();
		  List<String>originalDirectory=new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		  System.out.println("The lenghth of the original list is   "+originlist.size());
		  File dir = new File(path);
		    File[] firstLevelFiles = dir.listFiles();
		    for(File afile:firstLevelFiles){
		    	if(afile.isDirectory()){
		    		originalDirectory.add(afile.getName());
		    	}
		    }
		System.out.println("The Value under the original list is   "+originalDirectory);
		
		
		
		
		
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","M3U8"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"MPEG-2 Transport Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type","is in","M3U8"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
	
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		Browser.getBrowserInstance().delay(600);
		list.clear();
		list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
if(list.contains("Thumbs.db") ){
	list.remove("Thumbs.db");
}
try{
	list.remove(".DS_Store");
}
catch(Exception e){
	
}
if(list.size()==1 && list.get(0).equals("F02003513____101332001_Layer4_vod_.m3u8") ){
  	 this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);
  	
 
  }
else{
this.objBrowser.objTLM
.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
}

MonitorTask.accessMonitorTask().waitForTaskFinished();
int count = 0;
int flag = 0;
	while(count<70){
		List<String> originlist2= new ArrayList<String>();
		List<String> originalDirectory1= new ArrayList<String>();
		originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
		System.out.println("The Original; list is   "+originlist2+"   and the size is   "+originlist2.size());
		
		if( originlist2.size()==originlist.size()){
			File dir1 = new File(moveLocation);
		    File[] firstLevelFiles1 = dir1.listFiles();
		    for(File afile:firstLevelFiles1){
		    	if(afile.isDirectory()){
		    		originalDirectory1.add(afile.getName());
		    	}
		    }
		    System.out.println("The value under the directory is     "+originalDirectory1  +"    size is  "+originalDirectory1.size());
		    if(originalDirectory.equals(originalDirectory1)){
		    
	    		this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
	      						 + " .. ", 1, "EQ", 1, 1);
	    		flag=1;
	    		break;
	    		
	    	}
		}
		
		else{
   		count+=1;
   		Browser.getBrowserInstance().delay(10);
   	}
	    }
	this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
						 + " .. ", 1, "EQ", flag==1?1:0, 1);
	
	List<List<Object>> rows_smartfolders_scanrecord = null;
	
		rows_smartfolders_scanrecord = PostgresUtil.accessPostgresUtil().fetchAllRows("smartfolders_scanrecord");
		if(rows_smartfolders_scanrecord.size()==1) {
			this.objBrowser.objTLM.addReport(" [SmartFolder] : Only One Row of Scan Record is available in the table smartfolders_scanrecord", 1,"EQ",1,1);
			List<Object> columns_smartfolders_scanrecord = null;
			columns_smartfolders_scanrecord = PostgresUtil.accessPostgresUtil().fetchColumn("smartfolders_scanrecord", "ref_files" );
			@SuppressWarnings("unchecked")
			Object first = columns_smartfolders_scanrecord.get(0);
		    String json;
		    json = first.toString();
		    JSONObject jsonObject_ref_file_SR = new JSONObject(json);
			this.objBrowser.objTLM.addReport(" [SmartFolder] : All the Reference file Data is present in the ref_files column in smartfolders_scanrecord table.", 1,"EQ",jsonObject_ref_file_SR.length()==464?1:0,1);
			
//			SF_C_119
			
			boolean isValid = validateJsonObjectStructure(jsonObject_ref_file_SR, path);
			this.objBrowser.objTLM.addReport(" [SmartFolder] : The reference file information is dumped in parent file scan record when files are run from smartfolders.", 1,"EQ",isValid?1:0,1);
		}
		else {
			this.objBrowser.objTLM.addReport(" [SmartFolder] : Only One Row of Scan Record is available in the table smartfolders_scanrecord", 1,"EQ",0,1);
		}
		
		PostgresUtil.accessPostgresUtil().close_Connection();
		
	}
	private boolean validateJsonObjectStructure(JSONObject jsonObject, String pathKeys) {
	    String[] requiredKeys = {"ignore", "fileSize", "isExternal", "lastModificationTime"};
	    int pathValidation = 0;
	    for (String pathKey : jsonObject.keySet()) {
	    	if(!pathKey.contains(pathKeys.replace("/", "\\"))) {
	    		pathValidation=1;
	    	}
	        Object value = jsonObject.get(pathKey);

	        // Each value must be a JSON object
	        if (!(value instanceof JSONObject)) {
	            System.out.println("❌ Value for key " + pathKey + " is not a JSON object");
	            return false;
	        }

	        JSONObject inner = (JSONObject) value;

	        // Check all required keys exist
	        for (String k : requiredKeys) {
	            if (!inner.has(k)) {
	                System.out.println("❌ Missing key '" + k + "' in " + pathKey);
	                return false;
	            }
	        }
	    }
	    if(pathValidation==1) {
	    	return false;
	    }

	    return true;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_438, SF_C_117, SF_C_119 ..... ",
						1);
		/**  Delete Task. */
		PostgresUtil.accessPostgresUtil().close_Connection();
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
