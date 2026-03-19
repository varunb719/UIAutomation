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
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_C_066 {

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
		attributeMap.put("SCENARIO","Verify that if Rename is specified as action in Default Pre/Post QC filter then File should be renamed as per Naming Convention");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_066");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_066(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_066 . ", 1);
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
		
		smartFolder = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().registerSFUsingRESTAPI(path, "SF_C_066" , "SmartFolder REST API", token);
		
		
        responseobj = new JSONObject(smartFolder.getBody().asString());
		// Smart Folder ID
		SFId = responseobj.getString("id");
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"content_type","is_in","MXF"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("qc", new String[]{"QuickTime MP4 Test Plan","normal", "4", ""});
		outermap.put("Perform this action", inneMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", token);
		
		outermap=new TreeMap<String, TreeMap<String,String[]>>();
		inneMap1= new TreeMap<String, String[]>();
		inneMap1.put("rename", new String[] {"%FileName%_%FileExt%___%DateTime%"});
		outermap.put("Perform these actions:", inneMap1);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostDefaultAction_RestAPI(outermap,SFId,"pre", token);
		
		
		/* Resume watching Smart Folder */
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/Profile.gxf",path);		
		
		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, token);
		
		
		Browser.getBrowserInstance().delay(90);
		
		List<String> files= new ArrayList<String>();
		files = SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		Boolean isFileNameCorrect = validateFileNameFormat(files.get(0));
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Rename Filter is working Fine Default PREQC filter.. ", 1, "EQ", files.size()==1 && isFileNameCorrect==true?1:0, 1);
		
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

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_066 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}

}
