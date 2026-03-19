package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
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
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_C_071 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Copy report are workig fine if rename action is specified first.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_071");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_071(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_071 . ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		
		/** Register Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		
		Response smartFolder = null;
		JSONObject responseobj;
		String SFId ;
		
        try {
			smartFolder = SmartFolder.accessSmartFolder().registerSFUsingRESTAPI(path, "SF_C_071" , "SmartFolder REST API");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        responseobj = new JSONObject(smartFolder.getBody().asString());
		// Smart Folder ID
		SFId = responseobj.getString("id");
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("Content", new String[]{"content_type","is_in","MXF"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[]{"Material eXchange Format (MXF) Test Plan","normal", "1", ""});
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", token);
		
		TreeMap<String, String[]> innerMap3 = new TreeMap<String, String[]>();
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	 	innermap= new TreeMap<String, String[]>();
	 	innerMap1= new TreeMap<String, String[]>();
	 	innerMap2= new TreeMap<String, String[]>();
	 	innerMap3= new TreeMap<String, String[]>();
	 	innermap.put("Filter Name", new String[]{"PostQC"});
	 	outermap.put("Basic Information", innermap);
	 	innerMap1.put("qc", new String[]{"verification_result","is_in","Failure"});	
	 	outermap.put("Criteria selection:", innerMap1);
	 	
//	 	String templateId = Configuration.accessConfiguration().getReportTemplateID();
	 	
	 	innerMap2.put("rename", new String[] {"%FileName%_%FileExt%___%DateTime%"});
	 	TreeMap<String, String[]> innerMap_copyReport= new TreeMap<String, String[]>();
	 	
	 	innerMap_copyReport.put("pdf", new String[]{"withFile","Detailed Report"});
	 	innerMap_copyReport.put("xml", new String[]{"withFile", "Detailed Report"});
	 	innerMap_copyReport.put("bvr", new String[]{"withFile","Detailed Report"});
	 	innerMap_copyReport.put("xls", new String[]{"withFile", "Detailed Report"});
	 	innerMap_copyReport.put("json", new String[]{"withFile", "Detailed Report"});
	 	innerMap_copyReport.put("copy report", new String[]{"withFile", "Detailed Report"});
	 	outermap.put("Perform this action", innerMap_copyReport);
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap,SFId,"Post QC", token);
		
		
		
		/* Resume watching Smart Folder */
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);		
		
		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, token);
		
		 ArrayList<String> list=new ArrayList<String>();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.contains("2232.mxf") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
   		.addReport("MESS :file has been scheduled...", 1,"EQ",0,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
		
//	       int count = 0;
//			while(count<30){
//				
//				List<String> sourcelist= new ArrayList<String>();
//				List<String> copylist= new ArrayList<String>();
//				sourcelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
//				copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)", "pattern");
//				System.out.println("The value of the original list is   "+sourcelist  + "The size of the original list is   "+sourcelist.size());
//				System.out.println("The value of the defaultlist list is   "+copylist  + "The size of the defaultlist list is   "+copylist.size());
//				
//				if(copylist.size()== 1 && sourcelist.size()==1 ){
//			    		this.objBrowser.objTLM.addReport(
//			      				" [ REPORT | Smart Folder ] :MESS : Copy Operation is working fine for Smart Folder......"
//			      						 + " .. ", 1, "EQ", 1, 1);
//			    		break;
//				}
//				else{
//		    		count+=1;
//		    		Browser.getBrowserInstance().delay(10);
//		    	}
//			    }
//		List<String> files= new ArrayList<String>();
//		files = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)", "pattern");
//		Boolean isFileNameCorrectCopyLocation = validateFileNameFormat(files.get(0));
//		
//		files= new ArrayList<String>();
//		files = SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
//		Boolean isFileNameCorrect_SourceLocation = validateFileNameFormat(files.get(0));
//		
//		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Rename action is working fine and file is getting copied after Rename.. ", 1, "EQ", files.size()==1 && isFileNameCorrectCopyLocation==true && isFileNameCorrect_SourceLocation ==true ?1:0, 1);
		
	}
	
	public static boolean validateFileNameFormat(String fileName) {
        // Regular expression to extract the date and time portion
		Pattern pattern = Pattern.compile(".*_{3}(\\d{8}-\\d{2}-\\d{2}-\\d{2})$");
        Matcher matcher = pattern.matcher(fileName);

        if (matcher.find()) {
            String dateTime = matcher.group(1);
            
            // Check if the dateTime part is in the expected format "yyyyMMdd-HH-mm-ss"
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd-HH-mm-ss");
            sdf.setLenient(false); // Ensures strict parsing of the date

            try {
                // Validate the extracted dateTime
                sdf.parse(dateTime);
                return true; // Return true if the format is correct
            } catch (ParseException e) {
                return false; // Return false if the date and time format is incorrect
            }
        }

        // Return false if the date-time portion is not found or does not match the expected format
        return false;
    }
	
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_071 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}

}
