package com.interra.baton.testcaseSuite.Bookmark;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AC022A {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that “Delete” tab is in disabled mode until user user select any Bookmarked folder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AC022A");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC022A(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AC022A ..... ", 1);

		// Register a Shared location, Local Location, Ftplocation //
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "\\GXF");
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

		// FOr Local Location Test Case
		Folders.accessFolders().addBookMark(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "\\GXF");
		Browser.getBrowserInstance().delay(5);

		Browser.getBrowserInstance().delay(10);
		//
		int flag = 0;
		List<String> internalList = new ArrayList<String>();
		internalList = Folders.accessFolders().VerifyFolderIsBookMarked();
		System.out.println("LIST GOT IS :::: " + internalList);
		if (internalList.contains("GXF")) {
			flag += 1;

		}
		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is book marked ............." + " .. ", 1,
				"EQ", flag, 1);

		// To try to delete the bookmarked folder.
		String[] bookmarkname = { "GXF" };

		int flag1 = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("button", form)) {
			if (elm.getAttribute("class").contains("deleteBtnDisabled")) {
				flag1 = 1;
				break;
			}
		}

		System.out.println("FLAG1 VALUE IS ::: " + flag1);

		Browser.getBrowserInstance().delay(10);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb = elementparser.getElementObj();
		for (String element : bookmarkname) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, element, "CheckBox", "ON", "Backward");
		}

		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		int i = WebUtility.accessWebUtility().selectPopupFormButton(wb, "deleteFavFolderButton");
		
		System.out.println("VALUE OF I " + i);

		this.objBrowser.objTLM.addReport(" Delete button successfully found when we select the checkbox else it was found to be disabled............",
				1, "EQ", (flag1 == 1 && i == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC022A ..... ",
				1);
	}
}