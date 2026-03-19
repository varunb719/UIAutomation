package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_087 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Support to exclude folder from Scanning has been added in smart folder global settings");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_087");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_087(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_087.", 1);

		/** Register a Folder as Smart Folder **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/** Go to Folder | Smart Folder | Global Settings Page **/
		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		/** Click on Edit button **/
		CommonUtility.getDisplayedElement("IGNORE_PATTERN_EDIT").click();

		/** Check for Setting "Exclude folder from scanning" **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getInputTag("excludedFolder");

		/** Now Specify Regular Expression as given in input  **/
		WebUtility.accessWebUtility().setElementText(elem, "[a-p]{4}[7-9]{3}");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");

		/** Now Go to Registered Smart folder Location **/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innermap= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1= new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2= new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("QC", new String[]{"ALLFORMATTESTPLAN_NEW"});
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		/** And Create 3 folders with name as strw123,ajdf789,aika888 **/
		File Folder1 = new File(path+"/strw123");
		File Folder2 = new File(path+"/ajdf789");
		File Folder3 = new File(path+"/aika888");
		if(Folder1.isDirectory() && Folder2.isDirectory() && Folder3.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is already exist.", 1);
		}else{
			Folder1.mkdir();
			Folder2.mkdir();
			Folder3.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
		}

		/** Place Some Files in All the folders **/
		String filePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MP3/ABC.mxf", Folder1.toString());
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MXF/10 minutes.mxf", Folder2.toString());
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/smallStream/small.mp3", Folder3.toString());

		/** Wait for Files to get picked **/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		
		list.clear();
		Browser.getBrowserInstance().delay(30);
		list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		
		if(list.size()==1 && list.get(0).equals("ABC.mxf")){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] :  As Per input Folders Having name in between a to p of "
					+ "length 4 and having 3 digit from 7-9 would be ignored and files from these folders wont be picked for"
					+ " scheduling thus Files from only strw12 folder should be picked for scheduling", 1, "EQ",
					1, 1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] :  As Per input Folders Having name in between a to p of "
					+ "length 4 and having 3 digit from 7-9 would be ignored and files from these folders wont be picked for"
					+ " scheduling thus Files from only strw12 folder should be picked for scheduling", 1, "EQ",
					0, 1);
		}

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_087", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		/** Go to Folder | Smart Folder | Global Settings Page **/
		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		/** Click on Edit button **/
		CommonUtility.getDisplayedElement("IGNORE_PATTERN_EDIT").click();;

		/** Check for Setting "Exclude folder from scanning" **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getInputTag("excludedFolder");

		/** Now Specify Regular Expression as given in input  **/
		WebUtility.accessWebUtility().setElementText(elem, "");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");

	}

}
