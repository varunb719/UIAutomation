package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_117 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check Manual Scheduling of WAV Related Files once folder is registered as Smart folder and Related files settings are specified.Check MOV With MXF");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_117");
		attributeMap.put("SVN_REVISION", "94856");
	}

	public SF_E_117(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_117 ..... ",

				1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_117";

		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

//		String filePath = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
//		SuiteUtility.accessSuiteUtility().filecopy(
//				filePath + "/Baton/Baton Customer/JIRA/Globecast UK/BSP-971/Baton_Test_File_HEVC_VIDEO_with_STEREO.mov",
//				path);
//		SuiteUtility.accessSuiteUtility().filecopy(
//				filePath + "/Baton/Baton Customer/JIRA/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-BL.mxf", path);
//		SuiteUtility.accessSuiteUtility().filecopy(
//				filePath + "/Baton/Baton Customer/JIRA/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-BR.mxf", path);
//		SuiteUtility.accessSuiteUtility().filecopy(
//				filePath + "/Baton/Baton Customer/JIRA/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-C.mxf", path);
//		SuiteUtility.accessSuiteUtility().filecopy(
//				filePath + "/Baton/Baton Customer/JIRA/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-LFE.mxf", path);

		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/JiraStreamArchive/BSP/2018/Globecast UK/BSP-971/Baton_Test_File_HEVC_VIDEO_with_STEREO.mov",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/JiraStreamArchive/BSP/2018/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-BL.mxf",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/JiraStreamArchive/BSP/2018/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-BR.mxf",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/JiraStreamArchive/BSP/2018/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-C.mxf",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/JiraStreamArchive/BSP/2018/Globecast UK/BSP-971/Baton_Test_File_MONO-AUDIO-LFE.mxf",path);
		
		
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		
		
		Navigator.navigateTo("Smart Folders");
		SmartFolder.accessSmartFolder().NavigateToSmartFolderSettings(path);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");

		for (int i = 1; i <= 4; i++) {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Clicked on plus Icon of Related Setting ", 1,
					"EQ", WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getElement("PlusIconRelatedSetting")),
					1);
		}

		/* Enabling Media COntent CheckBox watching */

		for (int i = 1; i <= 4; i++) {

			String xpathMediaContentCheckBox = "//div[@class = 'auxFileSF']//tr[" + i
					+ "]//label[contains(text(), 'Media content')]";

			this.objBrowser.objTLM
					.addReport(" [Report::MonitorTask] : Enabling Media Content CheckBox ", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().clickElement(
									objBrowser.getDriverInstance().findElement(By.xpath(xpathMediaContentCheckBox))),
							1);
		}

		/* Setting Text in Related File text field */
		String[] relatedFiles = { "Baton_Test_File_MONO-AUDIO-BL.mxf", "Baton_Test_File_MONO-AUDIO-BR.mxf",
				"Baton_Test_File_MONO-AUDIO-C.mxf", "Baton_Test_File_MONO-AUDIO-LFE.mxf" };

		for (int i = 1; i <= 4; i++) {
			String xpathRelatedFiles = "//div[@class = 'auxFileSF']//tr[" + i + "]//input[@name = 'auxfiles']";
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Setting Text in Related File text field", 1,
					"EQ",
					WebUtilityNew.accessWebUtilityNew().setElementText(
							objBrowser.getDriverInstance().findElement(By.xpath(xpathRelatedFiles)),
							relatedFiles[i - 1]),
					1);
		}

		/* Setting Text in For File text field */
		String[] ForFiles = { "Baton_Test_File_HEVC_VIDEO_with_STEREO.mov",
				"Baton_Test_File_HEVC_VIDEO_with_STEREO.mov", "Baton_Test_File_HEVC_VIDEO_with_STEREO.mov",
				"Baton_Test_File_HEVC_VIDEO_with_STEREO.mov" };

		for (int i = 1; i <= 4; i++) {
			String xpathForFiles = "//div[@class = 'auxFileSF']//tr[" + i + "]//input[@name = 'file']";
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Setting Text in For File text field", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().setElementText(
							objBrowser.getDriverInstance().findElement(By.xpath(xpathForFiles)), ForFiles[i - 1]),
					1);
		}

		int report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		TLM.accessTLM().addReport(
				" [ REPORT | editSetting ] : Clicking on the Save button for the edit setting page in the Smart Folder.........",
				1, "EQ", report, 1);
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		
		Folders.accessFolders().scheduleTask(path + "/Baton_Test_File_HEVC_VIDEO_with_STEREO.mov", "AllFormatTestPlan", "Normal");

		String xpathButton = "//input[@data-dojo-attach-point='existingFilterBtn']";
		WebElement buttonElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpathButton));
		this.objBrowser.objTLM.addReport(
				" [Report::MonitorTask] : Clicked on the Apply Esisting button on popup .......", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(buttonElem), 1);
		
		Browser.getBrowserInstance().delay(5);
		
		ArrayList<String> list = new ArrayList<String>();
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.contains("Baton_Test_File_HEVC_VIDEO_with_STEREO.mov")) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The Files has been Scheduled by Smart Folder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File has been Scheduled by Smart Folder ...." + list, 1, "EQ", 0, 1);

		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		
		String parent = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/** Now Open the VR. **/
		Map<String, ArrayList<String>> windowData = new HashMap<String, ArrayList<String>>();
		windowData = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("Baton_Test_File_HEVC_VIDEO_with_STEREO.mov");
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if (parent != str) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
			}
		}
		/** Navigate to Info Section. ***/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>> newmap = VerificationReport
				.accessVerificationReport()
				.getVRInfoDataforSingleNode("Baton_Test_File_HEVC_VIDEO_with_STEREO.mov", "LPCM Audio (ID=2)");
		if (newmap.get("LPCM Audio (ID=2)").get("Audio Channels").containsKey("5")
				&& newmap.get("LPCM Audio (ID=2)").get("Applied Channel Configuration").toString().contains("LFE")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audio Channel 5 with LFE value is present in info", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audio Channel 5 with LFE value is present in info", 1,
					"EQ", 1, 0);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowData);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_117 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_117";

		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);

	}

}
