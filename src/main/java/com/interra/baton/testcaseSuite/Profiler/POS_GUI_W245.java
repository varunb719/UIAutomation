package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W245 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if we scheduled unicode streams and dumped bvr files then filename.bvr files should be dumped in unicode name.");
		attributeMap.put("JIRA_ID", "BTN-36825");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W245");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W245(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W245", 1);
		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
						+ File.separator + "BatonQA" + File.separator + "StreamsforPriorityRegression" + File.separator
						+ "v5.4" + File.separator + "HEVC" + File.separator
						+ "CREW_704x576_log2_diff_max_min_transform_block_size_+1.h265",
				SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
						+ File.separator + "WatchDump" + File.separator + "play_1");
		/**
		 * Rename the file to Unicode Format
		 */
		File oldFile = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "WatchDump" + File.separator + "play_1" + File.separator
				+ "CREW_704x576_log2_diff_max_min_transform_block_size_+1.h265");
		File newFile = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "WatchDump" + File.separator + "play_1" + File.separator
				+ "renamed_뮻호뮻호1_hevc.h265");
		if (!newFile.exists()) {
			boolean success = oldFile.renameTo(newFile);
			if (success) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is copied Successfully.", 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is not copied Successfully.", 1);
			}
		}
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Home.accessHome().batonLogin("admin", "admin", 1);
		/** Schedule file for Profiling. **/
//		Folders.accessFolders()
//				.profileTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
//						+ File.separator + "WatchDump" + File.separator + "play_1" + File.separator
//						+ "renamed_뮻호뮻호1_hevc.h265", new String[] { "ALL" });
		
		RestApiCaller.accessRestApiCaller().createProfiles(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
						+ File.separator + "WatchDump" + File.separator + "play_1" + File.separator
						+ "renamed_뮻호뮻호1_hevc.h265", null);
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Clicking on three dots icon to select the BVR Report.
		 */
		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")) {
				elm.click();
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : Successfully clicked on the dots", 1);
				break;
			}
		}
		/**
		 * Click on BVR Report.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elem.isDisplayed() && elem.getText().contains("BVR Report")) {
				TLM.accessTLM().addReport("[REPORT |executeTestcase] : Clicked on BVR Report successfully. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		String filepath = Browser.getBrowserInstance().getDownloadFolderPath() + File.separator
				+ "renamed_뮻호뮻호1_hevc_h265.bvr";

		File file = new File(filepath);
		try {
			if (!file.exists()) {
				throw new FileNotFoundException();
			} else {
				flag++;
			}
		} catch (Exception e) {
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is downloaded with correct name . ", 1, "EQ", flag,
				1);

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(filepath);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W245", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String path = Browser.getBrowserInstance().getDownloadFolderPath()+ File.separator + "renamed_뮻호뮻호1_hevc.h265.bvr";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		File file = new File(path);
		if (file.exists()){
			TLM.accessTLM().addReport("File has not been deleted from local Dump. ", 1);
		}
	}
}