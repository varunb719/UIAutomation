package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_C_061 {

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
		attributeMap.put("SCENARIO","Verify that if setting \"Path of Original Package\" is enabled in Baton System settings and path is provided there and it's check box is disabled for a specific smart folder and no path is provided in smart folder setting (only check box related to this setting is disabled), then path specified at Baton system settings should not be used to identify the Original package when versioned package is scheduled from smart folder.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_061");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_061(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException *
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_061 . ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
//		/** Register Smart Folder**/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_61");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String final_path = path+File.separator+"Test";
		File innerfolder = new File(final_path);
		innerfolder.mkdir();
		
		String project_folder_path = Configuration.accessConfiguration().getInstallationDrive()+ File.separator + "Baton" + File.separator + "projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(project_folder_path);
		
		
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_61_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		
		SuiteUtility.accessSuiteUtility().directorycontentcopyToDirectory(filePath+"/JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2",final_path);
		SuiteUtility.accessSuiteUtility().directorycontentcopyToDirectory(filePath+"/JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1",path);
		SuiteUtility.accessSuiteUtility().directorycontentcopyToDirectory(filePath+"/JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV",path);
		
		
		ArrayList<String> sourceList=new ArrayList<String>();
		 sourceList=(ArrayList<String>) SuiteUtility.accessSuiteUtility().searchFiles(new File(final_path),"(.*)", "pattern");
		
		Response smartFolder = null;
		JSONObject responseobj;
		String SFId ;
		smartFolder = RestApiCaller.accessRestApiCaller().registerSmartFolder(final_path, "SF_C_061" , "SmartFolder REST API", null);
		responseobj = new JSONObject(smartFolder.getBody().asString());
		SFId = responseobj.getString("id");
		
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, final_path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Success","Failure" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, final_path, "Post QC");
		
//		Update System Settings.
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();

		// Root setting map
		HashMap<String, Object> dcpImfSettings = new HashMap<>();
		dcpImfSettings.put("name", "dcp_imf");

		// Value object
		HashMap<String, Object> dcpImfValue = new HashMap<>();
		dcpImfValue.put("ov_location_type", "relative");

		// List for ov_relative_locations
		List<String> ovRelativeLocations = new ArrayList<>();
		ovRelativeLocations.add("../..");

		dcpImfValue.put("ov_relative_locations", ovRelativeLocations);

		// Attach value to root setting
		dcpImfSettings.put("value", dcpImfValue);

		// Add to settings list
		settingsList.add(dcpImfSettings);

		// Debug print (optional)
		for (HashMap<String, Object> setting : settingsList) {
		    JSONObject settingsMap = new JSONObject(setting);
		    System.out.println("Formatted JSON:");
		    System.out.println(settingsMap.toString(2));
		}

		// Update system settings
		RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		
		
		JSONObject objSettings = new JSONObject();
		objSettings.put("delta_file_operation", true);
		objSettings.put("enable_ov_relative_locations", false);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings, SFId, null);
		
		SmartFolder.accessSmartFolder().smartFolderResumeWatchingUsingAPI(SFId);
		
		
		ArrayList<String> list = new ArrayList<String>();
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
        if(list.size()==1 && list.get(0).equals("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
        	 return;
        }
        
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        
        int count = 0;
		while(count<20){
			
			List<String> originlist= new ArrayList<String>();
			List<String> movelist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(final_path),"(.*)", "pattern");
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
			System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
			System.out.println("The value of the moveLocation list is   "+movelist  + "The size of the original list is   "+movelist.size());
			
			if(originlist.size()==0){
		    	if(movelist.size()==sourceList.size()){
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS :Only Expected Folder VF2 Moved to the Location."
		      						 + " .. ", 1, "EQ", 1, 1);
		    		break;
		    	}
		    	else{
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS :Only Expected Folder VF2 Moved to the Location."
		      						 + " .. ", 1, "EQ", 0, 1);
		    		break;
		    	}
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		
        
//      Check the Item in VR
        Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
        String xpath1 = "//span[contains(@class,'dijitTreeLabel') and contains(normalize-space(.), 'IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01.mxf')]";
        String xpath2 = "//span[contains(@class,'dijitTreeLabel') and contains(normalize-space(.), 'IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF_01_fr_51_A.mxf')]";
        String xpath3 = "//span[contains(@class,'dijitTreeLabel') and contains(normalize-space(.), 'IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF_01_fr_20_B.mxf')]";
        String xpath4 = "//span[contains(@class,'dijitTreeLabel') and contains(normalize-space(.), 'IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2_01_tt.mxf')]";
        int xpathgflag=0;
        if(
        	objBrowser.getDriverInstance().findElement(By.xpath(xpath1)).isDisplayed() &&
        	objBrowser.getDriverInstance().findElement(By.xpath(xpath2)).isDisplayed() &&
        	objBrowser.getDriverInstance().findElement(By.xpath(xpath3)).isDisplayed() &&
        	objBrowser.getDriverInstance().findElement(By.xpath(xpath4)).isDisplayed()) {
        	
        	xpathgflag++;
        	
        }
        this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : All expected Nodes are availabel in the UI. .......", 1,"EQ",xpathgflag==1?1:0,1);
        
        /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
        
//		Check the items in the checker.cfg
        Path checkers_cfg_path = Paths.get(project_folder_path);
        List<String> auxPaths = extractAuxFilePaths(checkers_cfg_path);
        boolean hasVF1 = false;
        boolean hasOV  = false;

        for (String pathinner : auxPaths) {
            if (pathinner.contains("_VF1")) hasVF1 = true;
            if (pathinner.contains("_OV"))  hasOV = true;
        }
        int flag =0;
        if (!hasVF1 || !hasOV) {
        	flag = 1;   
        }
		
        this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : The Aux File Paths are present in the Checker.cfg .......", 1,"EQ",flag==0?1:0,1);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_061 ..... ",
						1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}
			catch(Exception e){
				
			}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_61"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_61_moveLocation"));
		
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();

		// Root setting map
		HashMap<String, Object> dcpImfSettings = new HashMap<>();
		dcpImfSettings.put("name", "dcp_imf");

		// Value object
		HashMap<String, Object> dcpImfValue = new HashMap<>();
		dcpImfValue.put("ov_location_type", "relative");

		// List for ov_relative_locations
		List<String> ovRelativeLocations = new ArrayList<>();
		ovRelativeLocations.add("");

		dcpImfValue.put("ov_relative_locations", ovRelativeLocations);

		// Attach value to root setting
		dcpImfSettings.put("value", dcpImfValue);

		// Add to settings list
		settingsList.add(dcpImfSettings);

		// Debug print (optional)
		for (HashMap<String, Object> setting : settingsList) {
		    JSONObject settingsMap = new JSONObject(setting);
		    System.out.println("Formatted JSON:");
		    System.out.println(settingsMap.toString(2));
		}

		// Update system settings
		RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		
	}
	
	private static final Pattern AUX_PATH =
	        Pattern.compile("^auxfilepath\\s*=\\s*(.+)$", Pattern.CASE_INSENSITIVE);

	public static List<String> extractAuxFilePaths(Path parentDir) throws IOException {
	    List<String> result = new ArrayList<>();

	    try (DirectoryStream<Path> ds = Files.newDirectoryStream(parentDir)) {
	        for (Path sub : ds) {

	            if (!Files.isDirectory(sub)) continue;
	            if ("in-process".equalsIgnoreCase(sub.getFileName().toString())) continue;

	            Path cfg = sub.resolve("checker.cfg");
	            if (!Files.exists(cfg)) continue;

	            try (Stream<String> lines = Files.lines(cfg, StandardCharsets.UTF_8)) {
	                for (String line : (Iterable<String>) lines::iterator) {
	                    Matcher m = AUX_PATH.matcher(line.trim());
	                    if (m.matches()) {
	                        String value = m.group(1);

	                        Arrays.stream(value.split(","))
	                                .map(String::trim)
	                                .filter(s -> !s.isEmpty())
	                                .forEach(result::add);

	                        break; // only one auxfilepath per cfg
	                    }
	                }
	            }
	        }
	    }

	    return result;
	}
    public static String normalizeSlashes(String path) {
        if (path == null) return null;
        return path.replace("/", "\\");  // convert all / to \
    }
    
    public static String normalizeKey(String folderName) {
        int last = folderName.lastIndexOf("_");
        if (last == -1) return folderName;
        return folderName.substring(0, last);
    }

    // Normalize value also (in case the value contains dynamic part – usually it does NOT)
    public static String normalizeValue(String value) {
        int last = value.lastIndexOf("_");
        if (last == -1) return value;
        return value.substring(0, last);
    }


}
