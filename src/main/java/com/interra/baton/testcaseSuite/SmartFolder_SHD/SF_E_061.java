package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_E_061 {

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
				.put("SCENARIO","Verify that on enabling Perform Atomic File Transfer In individual Smart folder files are transferred in tmp mode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_061");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_E_061(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_061 ..... ",	1);
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_061");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copypath = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_061_Copy");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copypath);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"General eXchange Format (GXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{copypath});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		   
		   String filePath = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		   SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4/RedBeeMedia/b00ym57w_1296955344_MPEG2_VirginMedia_1.mpg", path);
		   	ArrayList<String> list=new ArrayList<String>();
			org.json.JSONArray SFIds = null;
			list.add(path);
			SFIds =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			String SFId = SFIds.get(0).toString();
		   org.json.JSONObject objSettings = new org.json.JSONObject();
		   objSettings.put("atomic_transfer", true);
		   SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings,SFId,null );
		   
		   
			ArrayList<String> list_resume=new ArrayList<String>();
			list_resume.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list_resume, "Pick up files which have been added in meantime");
			Browser.getBrowserInstance().delay(10);
//	        long timeoutMillis = 180000; // wait max 5 seconds
//	        boolean found = waitForTmpFile(copypath, timeoutMillis);
//
//	        if (found) {
//	        	this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : File with .tmp1 extension is found.", 1,"EQ",1,1);
//	        } else {
//	        	this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : File with .tmp1 extension is found.", 1,"EQ",1,1);
//	        }
			
			final long POLL_INTERVAL_MS = 5;      // small pause between polls
		    final long DETECT_TMP_TIMEOUT_MS = 180000;  // wait max for tmp to appear
		    final long DETECT_FINAL_TIMEOUT_MS = 600000; // wait max for final file & tmp deletion
	        String expectedFinalName = "b00ym57w_1296955344_MPEG2_VirginMedia_1.mpg";   // final name after transfer
	        // possible tmp name patterns: "myfile.txt.tmp" or "myfile.tmp1" etc.
	        List<String> tmpSuffixCandidates = Arrays.asList(".tmp", ".tmp1");

	        boolean success = verifyFileMove(copypath, expectedFinalName, tmpSuffixCandidates,
	                                         DETECT_TMP_TIMEOUT_MS, DETECT_FINAL_TIMEOUT_MS, POLL_INTERVAL_MS);

	        this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : File with .tmp1 extension is found while copying the file", 1,"EQ",success?1:0,1);
		
        
	}
//	private boolean waitForTmpFile(String folderPath, long timeoutMillis) {
//        File folder = new File(folderPath);
//        long startTime = System.currentTimeMillis();
//
//        while (System.currentTimeMillis() - startTime < timeoutMillis) {
//            File[] files = folder.listFiles();
//            if (files != null) {
//                for (File file : files) {
//                    if (file.getName().endsWith(".tmp") || file.getName().endsWith(".tmp1")) {
//                        return true;
//                    }
//                }
//            }
//            try {
//                // micro pause to allow filesystem refresh — keeps CPU sane
//                Thread.sleep(5);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                return false;
//            }
//        }
//        return false;
//    }
	
	public static boolean verifyFileMove(String folderPath, String expectedFinalName, List<String> tmpSuffixCandidates,
			long detectTmpTimeoutMs, long detectFinalTimeoutMs, long pollIntervalMs) {
		File folder = new File(folderPath);
		if (!folder.isDirectory()) {
			System.err.println("Folder does not exist: " + folderPath);
			return false;
		}

// 1) Wait for tmp file
		String detectedTmpName = waitForTmpFile(folder, expectedFinalName, tmpSuffixCandidates, detectTmpTimeoutMs,
				pollIntervalMs);
		if (detectedTmpName == null) {
			System.err.println("Timed out waiting for a tmp file for: " + expectedFinalName);
			return false;
		}
		System.out.println("Detected tmp file: " + detectedTmpName);

// 2) Wait for final file to appear AND tmp to disappear
		boolean finalOk = waitForFinalAndTmpDeletion(folder, expectedFinalName, detectedTmpName, detectFinalTimeoutMs,
				pollIntervalMs);
		if (!finalOk) {
			System.err.println("Timed out waiting for final file presence OR tmp deletion for: " + expectedFinalName);
			return false;
		}

		System.out.println("Final file detected and tmp deleted for: " + expectedFinalName);
		return true;
	}

	/** Returns the tmp filename detected (exact name) or null if timeout. */
	private static String waitForTmpFile(File folder, String expectedFinalName, List<String> tmpSuffixCandidates,
			long timeoutMs, long pollIntervalMs) {
		long start = System.currentTimeMillis();
		while (System.currentTimeMillis() - start < timeoutMs) {
			File[] files = folder.listFiles();
			if (files != null) {
				for (File f : files) {
					String name = f.getName();
// check patterns like myfile.txt.tmp OR myfile.tmp1 OR myfile.tmp
					for (String suffix : tmpSuffixCandidates) {
						if (name.equals(expectedFinalName + suffix)
								|| name.equals(stripExtension(expectedFinalName) + suffix)) {
							return name;
						}
					}
// also allow any file that endsWith any tmp suffix (more generic)
					for (String suffix : tmpSuffixCandidates) {
						if (name.endsWith(suffix)) {
// Make sure it's probably our file: check base name prefix match
							if (name.startsWith(stripExtension(expectedFinalName))
									|| name.startsWith(expectedFinalName)) {
								return name;
							}
						}
					}
				}
			}
			sleepSafe(pollIntervalMs);
		}
		return null;
	}

	/**
	 * Waits until: - final file exists (expectedFinalName) - AND the earlier
	 * detected tmp file no longer exists Returns true if both conditions met within
	 * timeout; false otherwise.
	 */
	private static boolean waitForFinalAndTmpDeletion(File folder, String expectedFinalName, String detectedTmpName,
			long timeoutMs, long pollIntervalMs) {
		long start = System.currentTimeMillis();
		File finalFile = new File(folder, expectedFinalName);
		File tmpFile = new File(folder, detectedTmpName);

		while (System.currentTimeMillis() - start < timeoutMs) {
			boolean finalExists = finalFile.exists();
			boolean tmpExists = tmpFile.exists();

// If final exists and tmp does not exist -> success
			if (finalExists && !tmpExists) {
				return true;
			}

// If final exists AND tmp still exists, keep waiting (maybe rename happened differently)
// If final not exists and tmp not exists, it might have been moved or removed - continue waiting for final.
			sleepSafe(pollIntervalMs);
		}
		return false;
	}

	private static void sleepSafe(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/** Helper: remove extension (myfile.txt -> myfile) */
	private static String stripExtension(String filename) {
		int idx = filename.lastIndexOf('.');
		return (idx > 0) ? filename.substring(0, idx) : filename;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_353 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_061_Copy");
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_061");
	}
}
