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
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AC002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the user is able to bookmark  a local folder ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID","POS_GUI_AC002, POS_GUI_AC003, POS_GUI_AC004, POS_GUI_AC006, POS_GUI_AC007 ");
		attributeMap.put("SVN_REVISION", "71047");
	}

	public POS_GUI_AC002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AC002 ..... ", 1);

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
		
		//FOr Local Location Test Case
		Folders.accessFolders().addBookMark(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "\\GXF");
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(10);
		// //Click on bookmark button
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Bookmarks")) {
				WebUtility.accessWebUtility().clickElement(elem);
			}
		}
		Browser.getBrowserInstance().delay(10);
		//
		int flag = 0;
		List<String> internalList = new ArrayList<String>();
		internalList = this.VerifyFolderIsBookMarked();
		System.out.println("LIST GOT IS :::: " + internalList);
		if (internalList.contains("GXF")) {
			flag += 1;

		}
		this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is book marked ............." + " .. ", 1,
				"EQ", flag, 1);

		
		/* Delete BookMarked Folder */
		String[] bookmarkname = { "GXF" };
		Folders.accessFolders().deleteBookMark(bookmarkname);
		
		
		/* Verify BookMarked Folder Deleted */
		int flag1 = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			String text = elem.getText();
			if (text.trim().equals("No folders are bookmarked.")) {
				flag1 = 1;
				break;
			}

		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | SCHEDULER ] : BookMarked folder is deleted and verified ............." + " .. ", 1, "EQ",
				flag1, 1);

	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> VerifyFolderIsBookMarked() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l) {
			Table objTable = new Table(elem);

			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);

		return list1;
	}
	/* Delete BookMarked Folder */

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AC002 ..... ", 1);
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "\\GXF" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	
	}
}