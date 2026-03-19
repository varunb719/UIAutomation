package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

//TODO: for Mac 
public class NEG_GUI_C005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that same shared folder can not be added more than once.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_C005");
		attributeMap.put("SVN_REVISION", "64784");
	}

	public NEG_GUI_C005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_C005 ..... ", 1);

		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		map.put("Login", "nasrd");
		map.put("Password", "CMmzG^t6HUhw");
		this.registerContentLoaction("UNC/CIFS/Samba", map, 1);

		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if (s.contains("success")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : Content location registered successfully.................. ", 1,
					"EQ", 1, 1);
		}

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);

		/**
		 * Register a Shared location,
		 */
		s = null;
		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		map.put("Login", "nasrd");
		map.put("Password", "CMmzG^t6HUhw");
		this.registerContentLoaction("UNC/CIFS/Samba", map, 1);

		s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if (s.contains(
				"Unable to register the content location. Exception: Content Location with same path already exists")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application should not allow the user to  register a shared folder if same shared folder is already register................"
							+ " .. ",
					1, "EQ", 1, 1);
			return;
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application should not allow the user to  register a shared folder if same shared folder is already register..............."
						+ " .. ",
				1, "EQ", 0, 1);
	}

	public void registerContentLoaction(String clType, TreeMap<String, String> contentLoc, int tab) {
		/*
		 * # --------------------------------------------------------------------- # #
		 * This function will register a content location with user given data # CLType
		 * = "Register Local Folder/Shared Folder/FTP Server/AMP Server" #
		 * TreeMap<String,String> map = new TreeMap<String, String>();
		 * map.put("Location *","\\\\192.168.4.150\\Data1"); map.put("Login *","nasrd");
		 * map.put("Password *","CMmzG^t6HUhw");
		 * 
		 * ContentLoc.accessContentLoc().registerContentLoaction("Shared Location" ,
		 * map,1);
		 * 
		 * Usage:
		 * ContentLoc.accessContentLoc().registerContentLoaction("Shared Location" ,
		 * map,1); #
		 * --------------------------------------------------------------------- #
		 */
		String ContentLocName = null;
		String labelName = null;
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		if (contentLoc.containsKey("Location *")) {
			labelName = "Location *";
			ContentLocName = contentLoc.get("Location *");
		} else if (contentLoc.containsKey("Address *")) {
			labelName = "Address *";
			ContentLocName = contentLoc.get("Address *");
		} else {
			this.objBrowser.objTLM
					.addReport("MESS : Content Location could not be found from user given param table ..", tab);
		}
		{
			ContentLoc.accessContentLoc().select_Content_Location(clType);
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, labelName, "Edit", ContentLocName,
					"Forward");
			Browser.getBrowserInstance().delay(5);
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (String key : contentLoc.keySet()) {
				if (!key.equals(labelName)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit",
							contentLoc.get(key), "Forward");
				}
			}
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "register");
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_C005 ..... ", 1);

	}
}
