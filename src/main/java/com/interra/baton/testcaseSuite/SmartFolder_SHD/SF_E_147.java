package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.RestCall;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PureRest;
import com.interra.baton.testcaseSuite.Azure_Local.SmartFolder_AES3;

import io.restassured.response.Response;

public class SF_E_147 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if setting of “Analyze image sequence files as a package” is enabled ans export and then import the smart folder then files are scheduled accordingly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_147");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_E_147(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_E_147 . ", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		
		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_147");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_147_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		String smartFolder_Xml_dump_path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"SF_E_147";
		File file = new File(smartFolder_Xml_dump_path);
		file.mkdirs();
		String checker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> checker_data = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);
		  
		Object coresObj = checker_data.get("core_per_task");
		String cores = (coresObj != null) ? coresObj.toString() : "";
	
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_E_147", "SmartFolder REST API", null).getBody().asString()).optString("id", null);

		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		Response response_Filters = null;
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("Video", new String[]{"video_format","is_in","TiffVideo"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[]{"ALLFORMATTESTPLAN_NEW","normal", cores, ""});
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", null);
		if(response_Filters.getStatusCode()!=200) {
			TLM.accessTLM().addReport("[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "+ response_Filters.getBody().asString(), 1, "EQ", 0, 1);
			return;
		}
		
		TreeMap<String, String[]> innerMap3 = new TreeMap<String, String[]>();
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	 	innermap= new TreeMap<String, String[]>();
	 	innerMap1= new TreeMap<String, String[]>();
	 	innerMap2= new TreeMap<String, String[]>();
	 	innerMap3= new TreeMap<String, String[]>();
	 	innermap.put("Filter Name", new String[]{"PostQC"});
	 	outermap.put("Basic Information", innermap);
	 	innerMap1.put("Video", new String[]{"video_format","is_in","TiffVideo"});
	 	outermap.put("Criteria selection:", innerMap1);
	 	innerMap2.put("move", new String[]{moveLocation});
	 	outermap.put("Perform this action", innerMap2);
	 	response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap,SFId,"Post QC", null );
	 	if(response_Filters.getStatusCode()!=200) {
			TLM.accessTLM().addReport("[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "+ response_Filters.getBody().asString(), 1, "EQ", 0, 1);
			return;
		}
	 	
	 	JSONObject objSettings = new JSONObject();
	 	objSettings.put("image_sequence", true);
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings,SFId,null );
	 	
	 	JSONArray sfIDs = new JSONArray();
	 	sfIDs.put(SFId);
	 	/* Export Smart Folder */
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().exportSmartFolders(sfIDs,smartFolder_Xml_dump_path+File.separator+"SF_E_147.xml",null);
	 	
	 	/* Delete Smart Folder */
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().deleteSmartFolder(SFId,null);
	 	/* Import Smart Folder */
	 	ArrayList<String> sfList = new ArrayList<String>();
	 	sfList.add(smartFolder_Xml_dump_path+File.separator+"SF_E_147.xml");
	 	
	 	
	 	JSONObject jsonObject = new JSONObject();
		jsonObject.put("uploaded_files", sfList);
		jsonObject.put("overwrite", false);
		jsonObject.put("action", "import");
		jsonObject.put("source", "");
	 	
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().importSmartFolders(jsonObject);
		/* Resume watching Smart Folder */
		
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+File.separator+"Baton Regression"+File.separator+"BatonQA"+File.separator+"StreamsforPriorityRegression"+File.separator+"7.0"+File.separator+"TIFF"+File.separator+"Deluxe TIFF",path);
		
		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);
		
		 ArrayList<String> list=new ArrayList<String>();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.get(0).contains(".tiff") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
   		.addReport("MESS :file has been scheduled...", 1,"EQ",0,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       int flag = 0;
	       int count = 0;
			while(count<30){
				
				List<String> sourcelist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				sourcelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+sourcelist  + "The size of the original list is   "+sourcelist.size());
				System.out.println("The value of the defaultlist list is   "+movelist  + "The size of the defaultlist list is   "+movelist.size());
				
				if(movelist.size()== 16 && sourcelist.size()==0 ){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine for Smart Folder AFter Importing it......."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		flag++;
			    		break;
			    		
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			
			this.objBrowser.objTLM.addReport(
      				" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine when setting 'Analyze image sequence files as a package' is enabled and am smart folder is imported......."
      						 + " .. ", 1, "EQ", flag==1?1:0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_147 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_147"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_147_moveLocation"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"SF_E_147");
	}

}
