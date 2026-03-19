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

public class SF_C_072 {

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
		attributeMap.put("SCENARIO","Verify that rename action should be displayed in Filters in importing Smart folder.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_072");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_072(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_072 . ", 1);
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
		
		String smartFolder_Xml_dump_path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"SF_C_072";
		File file = new File(smartFolder_Xml_dump_path);
		file.mkdirs();
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(smartFolder_Xml_dump_path);
		
		
		Response smartFolder = null;
		JSONObject responseobj;
		String SFId ;
		
		smartFolder = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().registerSFUsingRESTAPI(path, "SF_C_072" , "SmartFolder REST API", null);
		
		
        responseobj = new JSONObject(smartFolder.getBody().asString());
		// Smart Folder ID
		SFId = responseobj.getString("id");
		
		String checker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> checker_data = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);
		  
		Object coresObj = checker_data.get("core_per_task");
		String cores = (coresObj != null) ? coresObj.toString() : "";
		
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"content_type","is_in","MXF"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("rename", new String[]{"%FileName%_%FileExt%___%DateTime%"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", null);
		
		
		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().exportSmartFolders(sfIds, smartFolder_Xml_dump_path+File.separator+"SF_C_072.xml", null);
		
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().deleteSmartFolder(SFId, null);
		
		
		/* Import Smart Folder */
	 	ArrayList<String> sfList = new ArrayList<String>();
	 	sfList.add(smartFolder_Xml_dump_path+File.separator+"SF_C_072.xml");
	 	
	 	JSONObject jsonObject = new JSONObject();
		jsonObject.put("uploaded_files", sfList);
		jsonObject.put("overwrite", false);
		jsonObject.put("action", "import");
		jsonObject.put("source", "");
	 	
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().importSmartFolders(jsonObject);
		
		/* Resume watching Smart Folder */
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);	
		
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);
		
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

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_072 ..... ", 1);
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
