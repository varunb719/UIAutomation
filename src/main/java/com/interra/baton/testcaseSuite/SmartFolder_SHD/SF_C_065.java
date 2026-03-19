package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_065 {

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
		attributeMap.put("SCENARIO","Verify that if Rename is specified as action in Post QC filter then File should be renamed as per Naming Convention");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_065");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_C_065(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_C_065 . ", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		
		/** Register Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		
		String sfID = SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		outermap.put("Perform this action", inneMap2);
		
		
//		outermap.put("Criteria selection:", inneMap1);
//		inneMap2.put("Rename", new String[] {"%FileName%_%DateTime%.%FileExt%"});
//		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	   innemap= new TreeMap<String, String[]>();
	   inneMap1= new TreeMap<String, String[]>();
	   inneMap2= new TreeMap<String, String[]>();
	   innemap.put("Filter Name", new String[]{"Test"});
	   outermap.put("Basic Information", innemap);
	   inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});	
	   outermap.put("Criteria selection:", inneMap1);
	   inneMap2.put("Rename", new String[] {"%FileName%_%DateTime%.%FileExt%"});
	   outermap.put("Perform this action", inneMap2);
	   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		
		/* Resume watching Smart Folder */
		
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);		
		
		SmartFolder.accessSmartFolder().smartFolderResumeWatchingUsingAPI(sfID);
		
		ArrayList<String> list = new ArrayList<String>();
		Browser.getBrowserInstance().delay(30);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		List<String> files= new ArrayList<String>();
		files = SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		Boolean isFileNameCorrect = validateFileNameFormat(files.get(0));
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Rename Filter is working Fine for POST QC Filter .. ", 1, "EQ", files.size()==1 && isFileNameCorrect==true?1:0, 1);
		
	}
	
	public static boolean validateFileNameFormat(String fileName) {
        // Regular expression to extract the date and time portion
        Pattern pattern = Pattern.compile("_(\\d{8}-\\d{2}-\\d{2}-\\d{2})\\.");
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

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_064 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}

}
