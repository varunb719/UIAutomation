package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W217 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"On fresh Baton setup verify that profiling of unicode HEVC stream is working fine as all the information at VR is published. And tester is able to generate correct HEVC testplan in unicode with profiled stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W217");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W217(Browser browser) {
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
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W217", 1);
		/**
		 * Copy Hevc file to local BatonDump Location in order to rename in
		 * unicode format.
		 */
		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
						+ File.separator + "BatonQA" + File.separator + "StreamsforPriorityRegression" + File.separator
						+ "v5.4" + File.separator + "HEVC" + File.separator
						+ "CREW_704x576_log2_diff_max_min_transform_block_size_+1.h265",
				SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "WatchDump" + File.separator
						+ "play_1");
		/**
		 * Rename the file to Unicode Format
		 */
		File oldFile = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "WatchDump" + File.separator
				+ "play_1" + File.separator+"CREW_704x576_log2_diff_max_min_transform_block_size_+1.h265");
		File newFile = new File(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "WatchDump" + File.separator
				+ "play_1" + File.separator + "renamed_뮻호뮻호1_hevc.h265");
		if (!newFile.exists()){
			boolean success = oldFile.renameTo(newFile);
			if(success) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is copied Successfully.", 1);
			}
			else {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is not copied Successfully.", 1);
			}
		}
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Schedule file for Profiling. **/
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() +File.separator+"WatchDump" + File.separator
				+ "play_1" + File.separator + "renamed_뮻호뮻호1_hevc.h265", new String[]{"ALL"});
//		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "WatchDump" + File.separator
//				+ "play_1" + File.separator + "renamed_뮻호뮻호1_hevc.h265", new String[]{"ALL"});
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/**
		 *Open the Verification Report.
		 */
		Map<String, ArrayList<String>> data = new HashMap<String, ArrayList<String>>();
		data = VerificationReport.accessVerificationReport().openVRInNewWindow("renamed_뮻호뮻호1_hevc.h265");
		int hevcnode =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").contains("treeitem") && elem.getText().contains("HEVC Video")) {
				hevcnode =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Related info for HEVC Video is found to be correct on the VR Report.", 1, "EQ", hevcnode, 1);
		Browser.getBrowserInstance().delay(2);
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Navigate back to Profile tab.
		 */
		Profiler.accessProfiler().gotoProfiler();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Checkbox for the selected file. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("renamed_뮻호뮻호1_hevc.h265")), 1);
		/**
		 * Click on Generate Test Plan.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").contains("generatebtn") && elem.getText().equals("Generate Test Plan")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Generate Test Plan.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Enter the Test Plan name.
		 */
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup == null) {
			TLM.accessTLM().addReport("[REPORT | ExecuteTestcase] : Popup to Enter Test plan name does not appear.", 1);
		} else {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("testplanname") && elem.getAttribute("type").equals("text")) {
					elem.click();
					elem.sendKeys("Unicode_W217_TestPlan");
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(4);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : TestPlan name is sent to the input field on popup.", 1);
					break;
				}
			}
			/**
			 * Click on Generate Button on Popup.
			 */
			Browser.getBrowserInstance().delay(2);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("generateTpButton") && elem.getText().contains("Generate")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Generate Button on Popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(3);
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Generate Button on Popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			}
		}

		Browser.getBrowserInstance().delay(3);
		WebElement confirmPopup =  SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(confirmPopup == null){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirmation Popup does not appeared. ", 1);
		} else {
			/**
			 * Click on 'Stay on this page' option on Popup
			 */
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", confirmPopup)) {
				if(null != elem.getAttribute("value") && null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("cancelButton") && elem.getAttribute("value").contains("Stay On This Page")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on 'Stay on this page' option on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}
		
		/**
		 * Click on Planner to navigate to the test plan created.
		 */
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().openTestplan("Unicode_W217_TestPlan");
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().openTestPlanTab("Video");
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("type") && null != elem.getAttribute("category") && elem.getAttribute("type").contains("HEVCVideo") && elem.getAttribute("category").contains("Format Specific") && elem.getText().contains("HEVC Video")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : HEVC Video is found under Format Specific category for this test plan. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W217", 1);
		/**Delete copied renamed File in local Dump location. **/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "WatchDump" + File.separator
				+ "play_1" + File.separator + "renamed_뮻호뮻호1_hevc.h265";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		File file = new File(path);
		if (file.exists()){
			TLM.accessTLM().addReport("File has not been deleted from local Dump. ", 1);
		}
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/**Remove Test plan created**/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Unicode_W217_TestPlan");
		ArrayList<String> list = new ArrayList<String>();
	}
}