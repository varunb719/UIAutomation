package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_091 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check when Mltiple regex are specified.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_091");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_091(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_091", 1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_091");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		/** create 3 subfolder in smart folder **/
		String strw123folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_091/strw123";
		String ajdf789folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_091/ajdf789";
		String Smart4321folder = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_091/smart4321";
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(strw123folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(ajdf789folder);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(Smart4321folder);
		
		/** copy some file into created folder */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/2232.mxf", strw123folder);
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/258388d67.mxf", ajdf789folder);
      
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/CustomerStreams1/MXF/LTA00000101.mxf", Smart4321folder);
		
		String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		/** Register Smart Folder **/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is_in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		/***   Now Add Post QC    ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("QC Options", new String[]{"Verification Result","is in","Failure"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{move});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		/** Click on Global setting **/
		 Navigator.navigateTo("Global Settings");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Edit");
		 WebElement input1 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning");
		 input1.sendKeys("[a-p]{4}[0-9]{3}");
		 SuiteUtility.accessSuiteUtility().clickOnPlusIcon("Exclude folder from scanning");
		 WebElement input2 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Exclude folder from scanning", 2);
		 input2.sendKeys("[a-t]{5}[1-9]{4}");
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");
		 /***  Now Click on Resume watching  ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	    /** check Do Not accept.mxf and LTA00000101.mxf is not scheduled **/
	    ArrayList<String> Tasklist= new ArrayList<String>();
		Tasklist=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Files should be picked only from one sub folder \"strw123\" as per regex specified in setting", 1,"EQ",(Tasklist.size()==1 && Tasklist.contains("2232.mxf")) ? 1:0,1);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_087 ..... ",
						1);
		/** Click on Global setting **/
		 Navigator.navigateTo("Global Settings");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Edit");
		 ArrayList<WebElement> minusIcon = CommonUtility.getListOfElements("MINUSICON");
			for(WebElement el : minusIcon) {
				if(el.isDisplayed()) {
					TLM.accessTLM().addReport("Clicking on Minus Button on Add Relative Paths POPUP", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
				}
			}
			WebElement elem = SuiteUtility.accessSuiteUtility().getInputTag("excludedFolder");

			/** Now Specify Regular Expression as given in input  **/
			WebUtility.accessWebUtility().setElementText(elem, "");

			SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Save");
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_091";
		 File file = new File(path);
			file.delete();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
