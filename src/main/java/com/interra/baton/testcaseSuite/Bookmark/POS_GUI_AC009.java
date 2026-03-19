package com.interra.baton.testcaseSuite.Bookmark;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AC009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to schedule streams from a bookmarked folder.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC009");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AC009 ..... ", 1);

		// FOr Local Location Test Case
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Folders.accessFolders().addBookMark(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3");

		Browser.getBrowserInstance().delay(5);

		Folders.accessFolders().gotoFoldersPage();

		Browser.getBrowserInstance().delay(10);

		// Click on bookmark button
		int flag = 0;
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		System.out.println("INTERNALLIST ::::: " + internalList);
		if (internalList.contains("MP3")) {
			flag += 1;
		}

		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is book marked ............." + " .. ", 1,
				"EQ", flag, 1);

		// To schedule files from the bookmarked folder.
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3", "Audio Test Plan",
				"null");

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		int flag2 = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class").contains("field-FileName") && elem.getText().contains("Main Hoon Don.mp3")) {
				flag2 = 1;
			}
		}

		System.out.println("VALUE OF FLAG2 IS ::::: " + flag2);

		this.objBrowser.objTLM.addReport(
				" [ REPORT | SCHEDULER ] : File got scheduled from the bookmarked folder ............" + " .. ", 1,
				"EQ", flag2, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC009 ..... ",
				1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}