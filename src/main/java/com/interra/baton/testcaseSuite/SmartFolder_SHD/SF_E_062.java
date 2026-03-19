package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_062 {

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
		attributeMap.put("SCENARIO","Verify that on disabling Perform Atomic File Transfer In individual Smart folder files are not transferred in tmp mode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_062");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_E_062(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_062 ..... ",	1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		/** Navigate to textbox for 'Delete retained files older than' **/
		WebElement elem = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Perform atomic file transfer (First creates a temporary file at destination)");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 0);
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);
		
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_062");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copypath = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_062_Copy");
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
		   
		   
			String smartFolder_details = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().getSmartFolderDetails(SFId);
		   // Convert string to JSONObject
	        JSONObject jsonObject = new JSONObject(smartFolder_details);
	        // Navigate to "settings" and get the value of "atomic_transfer"
	        boolean atomicTransfer = jsonObject.getJSONObject("settings").getBoolean("atomic_transfer");
	        this.objBrowser.objTLM.addReport("[SmartFolder] : Setting 'Perform Atomic Transfer' is by default disabled in smart folder settings", 1,"EQ",atomicTransfer?0:1,1);
	        
	        org.json.JSONObject objSettings = new org.json.JSONObject();
			objSettings.put("atomic_transfer", false);
	        SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings,SFId,null );
		   
			ArrayList<String> list_resume=new ArrayList<String>();
			list_resume.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list_resume, "Pick up files which have been added in meantime");
			Browser.getBrowserInstance().delay(10);
			
			final long POLL_INTERVAL_MS = 5;      // small pause between polls
//		    final long DETECT_TMP_TIMEOUT_MS = 180000;  // wait max for tmp to appear
		    final long DETECT_FINAL_TIMEOUT_MS = 600000; // wait max for final file & tmp deletion
	        String expectedFinalName = "b00ym57w_1296955344_MPEG2_VirginMedia_1.mpg";   // final name after transfer
	        // possible tmp name patterns: "myfile.txt.tmp" or "myfile.tmp1" etc.
	        List<String> tmpSuffixCandidates = Arrays.asList(".tmp", ".tmp1");

	        boolean success = verifyNoTmpDuringCopy(copypath, expectedFinalName, tmpSuffixCandidates,
	                                         DETECT_FINAL_TIMEOUT_MS, POLL_INTERVAL_MS);

	        this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : File with .tmp1 extension is Not Found while copying the file, when setting 'Perform Atomic Transfer' is disable.", 1,"EQ",success?1:0,1);
		
        
	}
	
	/**
	 * Improved polling version:
	 * - Waits for final file to appear
	 * - Ensures no tmp-like files were ever seen while waiting
	 * - Once final appears, waits until the final file is stable (size unchanged across checks)
	 * - After stability, watches for a short post-detect grace period to ensure no tmp shows up
	 *
	 * detectFinalTimeoutMs : overall max time to wait for the final file to appear
	 * pollIntervalMs       : polling sleep between directory checks (you already use 5 ms)
	 *
	 * Notes: tweak STABILITY_CHECKS, STABILITY_INTERVAL_MS and POST_DETECT_GRACE_MS to suit your environment.
	 */
	public static boolean verifyNoTmpDuringCopy(String folderPath, String expectedFinalName,
	                                            List<String> tmpSuffixCandidates,
	                                            long detectFinalTimeoutMs, long pollIntervalMs) {
	    final int STABILITY_CHECKS = 3;           // how many consecutive equal-size checks
	    final long STABILITY_INTERVAL_MS = 2000;   // wait between size checks
	    final long POST_DETECT_GRACE_MS = 500;    // after stability, watch this additional time for tmp files

	    File folder = new File(folderPath);
	    if (!folder.isDirectory()) {
	        System.err.println("Folder does not exist: " + folderPath);
	        return false;
	    }

	    long start = System.currentTimeMillis();
	    File finalFile = new File(folder, expectedFinalName);

	    // Track if any tmp was ever seen — immediate fail if seen
	    while (System.currentTimeMillis() - start < detectFinalTimeoutMs) {
	        File[] files = folder.listFiles();
	        if (files != null) {
	            for (File f : files) {
	                String name = f.getName();
	                if (isTmpFileForTarget(name, expectedFinalName, tmpSuffixCandidates)) {
	                    System.err.println("❌ Detected temporary file (failure): " + name);
	                    Browser.getBrowserInstance().objTLM.addReport("❌ Detected temporary file (failure): " + name, 1);
	                    return false;
	                }
	            }
	        }

	        // If final file exists, do stability + post-detect checks before returning success
	        if (finalFile.exists()) {
	            Browser.getBrowserInstance().objTLM.addReport("Final file detected, starting stability checks: " + expectedFinalName, 1);

	            // 1) Ensure file is stable (size unchanged across STABILITY_CHECKS)
	            if (!isFileStable(finalFile, STABILITY_CHECKS, STABILITY_INTERVAL_MS)) {
	                // not stable yet — continue waiting until overall timeout
	                Browser.getBrowserInstance().objTLM.addReport("File not yet stable, continuing to wait: " + expectedFinalName, 1);
	                sleepSafe(pollIntervalMs);
	                continue;
	            }

	            Browser.getBrowserInstance().objTLM.addReport("File stable. Entering post-detect grace window to watch for tmp files: " + expectedFinalName, 1);

	            // 2) Post-detect grace window: ensure no tmp appears shortly after stability
	            long graceStart = System.currentTimeMillis();
	            while (System.currentTimeMillis() - graceStart < POST_DETECT_GRACE_MS) {
	                File[] afterFiles = folder.listFiles();
	                if (afterFiles != null) {
	                    for (File f : afterFiles) {
	                        String name = f.getName();
	                        if (isTmpFileForTarget(name, expectedFinalName, tmpSuffixCandidates)) {
	                            System.err.println("❌ Detected temporary file during post-detect grace (failure): " + name);
	                            Browser.getBrowserInstance().objTLM.addReport("❌ Detected temporary file during post-detect grace (failure): " + name, 1);
	                            return false;
	                        }
	                    }
	                }
	                sleepSafe(pollIntervalMs);
	            }

	            // passed stability and grace window; success
	            System.out.println("✅ Final file present, stable, and no tmp files seen: " + expectedFinalName);
	            Browser.getBrowserInstance().objTLM.addReport("✅ Final file present, stable, and no tmp files seen: " + expectedFinalName, 1);
	            return true;
	        }

	        sleepSafe(pollIntervalMs);
	    }

	    System.err.println("⚠️ Timed out waiting for final file (no tmp seen): " + expectedFinalName);
	    return false;
	}

	/**
	 * Check file size stability: returns true if file size did not change across 'checks' counts.
	 * If size changes, it restarts counting (we require 'checks' consecutive equal-size measurements).
	 */
	private static boolean isFileStable(File file, int checks, long intervalMs) {
	    if (!file.exists()) {
	        return false;
	    }

	    long prevSize = file.length();
	    int stableCount = 0;
	    long start = System.currentTimeMillis();
	    // We'll bound this to avoid blocking forever; but since caller uses overall timeout, it's ok.
	    while (stableCount < checks) {
	        try {
	            Thread.sleep(intervalMs);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	            return false;
	        }

	        long size = file.length();
	        if (size == prevSize) {
	            stableCount++;
	        } else {
	            // size changed: reset stability count and update prevSize
	            prevSize = size;
	            stableCount = 0;
	        }
	        // small safeguard: if file disappears during check, treat as unstable
	        if (!file.exists()) return false;
	    }
	    return true;
	}


	private static boolean isTmpFileForTarget(String name, String expectedFinalName, List<String> tmpSuffixCandidates) {
	    String base = stripExtension(expectedFinalName);

	    for (String suffix : tmpSuffixCandidates) {
	        if (name.equals(expectedFinalName + suffix) ||
	            name.equals(base + suffix) ||
	            (name.endsWith(suffix) && (name.startsWith(base) || name.startsWith(expectedFinalName)))) {
	            return true;
	        }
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
						" [ Testcase | cleanState ] : Execution initiated for SF_E_062 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_062_Copy");
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_E_062");
		
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(1);
		/** Navigate to textbox for 'Delete retained files older than' **/
		WebElement elem = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Perform atomic file transfer (First creates a temporary file at destination)");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 1);
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);
		
		
	}
}
