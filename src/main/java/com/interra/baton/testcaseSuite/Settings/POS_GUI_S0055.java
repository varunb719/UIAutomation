package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0055 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton accept the same expression for both Ignore file and in Ignore pattern also." +
		"POS_GUI_S0145 :Verify that the text “DS_Store” if added in the ignored extension list is not scheduled if present in the folder hierarchy of the scheduled folder. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0055 , POS_GUI_S0144, POS_GUI_S0146, POS_GUI_S0145");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0055(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0055 ...",
				1);
		/**
		 * Delete all tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		// To add mp3 as extension and pattern.
		String toaster = null;
		Folders.accessFolders().addPatternExtension("mp3", "Extension");
		toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(toaster.contains("Error: Extension already exists"))
			SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Add New Extension");
		Folders.accessFolders().addPatternExtension("mp3", "Pattern");
		toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(toaster.contains("Error: Pattern already exists"))
			SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Add New Pattern");
		Folders.accessFolders().addPatternExtension("DS_Store", "Extension");
		Folders.accessFolders().addPatternExtension("~!@#$%^&*()+", "Extension");
		toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		System.out.println("TOASTER GOT IS :::: " + toaster);
		// Again Adding the same Extension.
		Folders.accessFolders().gotoFoldersPage();
		Folders.accessFolders().selectoptionfromAccountsDropDown("Folders/Explorer/IgnoredFiles");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> list = new ArrayList<WebElement>();
		List<String> list1 = new ArrayList<String>();
		list = ElementParser.accessParser().getListOfElements("td", wb);
		for (WebElement element : list) {
			if (!element.getText().equals("")) {
				list1.add(element.getText());
			}
		}

		System.out.println("LIST GOT IS :::: " + list1);

		int flag = 0, flag1 = 0;
		for (String str : list1) {
			if (str.contains("mp3")) {
				flag++;
			}
			if (str.contains("DS_Store")) {
				flag++;
			}
			if (str.contains("~!@#$%^&*()+")) {
				flag1 = 1;
			}
		}

		System.out.println("VALUE OF FLAG IS :::::: " + flag);

		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Baton accepts the same expression for extension and pattern and doesnot add special characters ... ",
				1, "EQ", (flag >= 3 && flag1 == 0) ? 1 : 0, 1);
		/**
		 * After adding the extension, schedule two files with extension .mxf
		 * and .DS_Store
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Schedule two Files.
		 */
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/DSFile/File.DS_Store";
		Navigator.navigateTo("FOLDERS");
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
						.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(Path1);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verification of "No Files Found" text.
		 */
		flag = 0;
		if (FolderOR.getElement("NO_FILES_FOUND").isDisplayed()) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ Testcase | executeTestcase ] : No Files Found is shown after selecting Path of DS_Store File path.",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0055 . ", 1);
		ArrayList<String> list = new ArrayList<String>();
		list.add("mp3");
		list.add("DS_Store");
		Folders.accessFolders().deleteIgnoredFiles(list);
		list.clear();
		list.add("mp3");
		Folders.accessFolders().deleteIgnoredFiles(list);
	}
}