package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BC08 {

	/***********************
	 * Testcase Attributes *
	 ***********************/
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify functionality of Task Limit -from SAN location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BC08");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_BC08(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BC08", 1);
		
		/*** Register SAN Content Location  ***/
		String SancontentLocArr =SuiteUtility.accessSuiteUtility().getXSANaddress();
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", SancontentLocArr);
		map.put("Task Limit", "2");
		if (ContentLoc.accessContentLoc().isContentLocationExists(SancontentLocArr, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

		
		/*** Delete all tasks initially    ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("SETUP");
		/** To allocate the cores... **/
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();

		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Scheduling Files. */
		String sanLoc1 = SuiteUtility.accessSuiteUtility().getXSANaddress() +File.separator + "LargeStream";
		String sanLoc2 = SuiteUtility.accessSuiteUtility().getXSANaddress() +File.separator + "MXF";
		String sanLoc3 = SuiteUtility.accessSuiteUtility().getXSANaddress() +File.separator + "MP3";
		File file1 = new File(sanLoc1);
		if(!file1.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Created First Folder at SAN Location. ", 1, "EQ", (file1.mkdirs() ==true)?1:0, 1);
		}
		File file2 = new File(sanLoc2);
		if(!file1.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Created Second Folder at SAN Location. ", 1, "EQ", (file2.mkdirs() ==true)?1:0, 1);
		}
		File file3 = new File(sanLoc3);
		if(!file1.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Created Third Folder at SAN Location. ", 1, "EQ", (file3.mkdirs() ==true)?1:0, 1);
		}
		
		String path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() +File.separator+"Baton Regression"+File.separator+"Oliver_Data"+
		               File.separator+"Data2"+File.separator+"LargeStreams"+File.separator+"MOV"+File.separator+
		                            "VideoHousePrime";
		String path2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +File.separator+"BatonDump"+File.separator+"TestStreams" +File.separator+"MXF"; 
		String path3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() +File.separator+"BatonDump"+File.separator+"TestStreams" +File.separator+"MP3"; 
		/**
		 * Copy Contents to san Locations created above.
		 */
		SuiteUtility.accessSuiteUtility().directorycontentcopy(path1, sanLoc1);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(path2, sanLoc2);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(path3, sanLoc3);
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(sanLoc1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : LargeStream File not get scheduled." + e2.getMessage(),
					1, "EQ", 0, 1);
			return;
		}
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan With all check enable");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("High");
		verifyFileParams2.addElement(sanLoc2);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : MXF File not get scheduled." + e2.getMessage(), 1, "EQ",
					0, 1);
			return;
		}
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("Global Test Plan With all check enable");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("High");
		verifyFileParams3.addElement(sanLoc3);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Mp3 File not get scheduled." + e2.getMessage(), 1,
					"EQ", 0, 1);
			return;
		}
		/** Checking the task in progress wait for 10 seconds */
		Browser.getBrowserInstance().delay(10);
		//MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks/Tasks/Progress");
		Navigator.navigateTo("Tasks in Progress");
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.isDisplayed() && elem.getAttribute("type").equals("checkbox")) {
				fileName++;
			}
		}
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Verification of number of files in task in progress
		 */
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Only two files get scheduled.", 1, "EQ", fileName, 2);
		/**
		 * Delete the directories created above.
		 */
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(sanLoc1);
		if(file1.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Deleting the First created SAN Location. ", 1);
			file1.delete();
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(sanLoc2);
		if(file2.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Deleting the Second created SAN Location. ", 1);
			file2.delete();
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(sanLoc3);
		if(file3.exists()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Deleting the Third created SAN Location. ", 1);
			file3.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BC08 ..... ", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Set core per task to default 4*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
        checkerCore1.put("Allocated Cores", "4"); 
        checkerCore1.put("Cores per Task", "4");
        checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
        Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}
}
