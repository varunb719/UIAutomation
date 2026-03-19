package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I343 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	private WebDriver driver;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that simple pattern (*, ?) working properly for Smart folder.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I343");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I343(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I343.", 1);
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator + "BatonDump" + File.separator + "WatchDump" + File.separator + "watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path2);
		/** Goto Folder Page. **/
		Navigator.navigateTo("FOLDERS");
		/** Add Pattern. **/
		String toaster = null;
		Folders.accessFolders().addPatternExtension("AB?.mxf","Pattern");
		toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(toaster.contains("Error: Pattern already exists"))
			SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Add New Pattern");
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1";
		String filePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + File.separator +"BatonDump"+File.separator+ "TestStreams" 
				+ File.separator + "MP3" + File.separator + "ABC.mxf", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + File.separator +"BatonDump"+File.separator+ "TestStreams" 
				+ File.separator + "MP3" + File.separator + "abc.h264", path);
		//	    BatonDump\TestStreams\MP3\ABC.mxf
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		/** Change the Smart folder to Advance mode **/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"Test"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Global Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		/** Now Click on Resume watching **/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		if(list.size() == 1 && list.contains("abc.h264") && !list.contains("ABC.mxf")){
			this.objBrowser.objTLM.addReport("MESS : Only one file has been scheduled...", 1,"EQ",1,1);
		} else {
			this.objBrowser.objTLM.addReport("MESS : Only one file has been scheduled...", 1,"EQ",0,1);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I343.", 1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/** Delete Pattern **/
		ArrayList<String> list= new ArrayList<String>();
		list.add("AB?.mxf");
		Folders.accessFolders().deleteIgnoredFiles(list);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator + "BatonDump" + File.separator + "WatchDump" + File.separator + "watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}