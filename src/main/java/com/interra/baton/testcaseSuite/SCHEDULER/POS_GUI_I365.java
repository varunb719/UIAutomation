package com.interra.baton.testcaseSuite.SCHEDULER;
import java.awt.List;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I365 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Test case Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","verify that when multiple files of ts/mp4 are selected or a whole folder is selected, \"Add asset\" option should not be available");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I365,POS_GUI_I361");
		attributeMap.put("SVN_REVISION", "95678");
	}

	public POS_GUI_I365(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I365", 1);
		String Sata = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		String fileTobeVerified = Sata+File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"20th Century Fox LA"+File.separator+"BTN-31634"+File.separator+"03_PeakLuminanceStability"+File.separator+"03_PeakLuminanceStability"+File.separator+"MP4";
		Navigator.navigateTo("FOLDERS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Folders.accessFolders().searchFilePathUsingBreadCrumb(fileTobeVerified);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Name");
		Browser.getBrowserInstance().delay(5);
		WebElement dropdown = FolderOR.getElement("ARROW_ICON");
		TLM.accessTLM().addReport("Clicking on Arrow Button ", 1, "EQ", WebUtility.accessWebUtility().clickElement(dropdown), 1);
		WebElement ele = FolderOR.getElement("ADD_ASSET");
		TLM.accessTLM().addReport("Add Asset Button is not Avialable for a Folder", 1, "EQ", ele.isDisplayed()?1:0, 0);
		Browser.getBrowserInstance().delay(2);

		ArrayList<String> filepath = new ArrayList<String>();
		filepath.add(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3");
		filepath.add(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
		/*** POS_GUI_I361  ***/
		for(String file : filepath) {
			Navigator.navigateTo("TASKS");
			Navigator.navigateTo("FOLDERS");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Folders.accessFolders().searchFilePathUsingBreadCrumb(fileTobeVerified);
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Name");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(2);
			dropdown = FolderOR.getElement("ARROW_ICON");
			TLM.accessTLM().addReport("Clicking on Arrow Button ", 1, "EQ", WebUtility.accessWebUtility().clickElement(dropdown), 1);
			ele = FolderOR.getElement("ADD_ASSET");
			TLM.accessTLM().addReport(" [POS_GUI_I361] : Add Asset Button is not Avialable for file "+ file , 1, "EQ", ele.isDisplayed()?1:0, 0);
			Browser.getBrowserInstance().delay(2);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I365.", 1);
	}
}
