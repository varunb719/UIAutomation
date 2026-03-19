package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

//TODO: for Mac 
public class UNICODE_NEG_GUI_C005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that same shared folder can not be added more than once if the folder name is in unicode.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_C005");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public UNICODE_NEG_GUI_C005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_C005.", 1);
		/** Register a Shared location **/
		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		int flag =0;
		if(ContentLoc.accessContentLoc().isContentLocationExists(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+"/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ", 1))
		{
			this.registerContentLoaction("UNC/CIFS/Samba",map, 1);
//			String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
//			
//			if (s.contains("Unable to register the content location")) {
//				this.objBrowser.objTLM.addReport(" [ REPORT | Negative ] : Baton application should not allow the user to register a "
//						+ "shared folder if same shared folder is already register.", 1, "EQ", 1, 1);
//				return;
//			} else {
//				this.objBrowser.objTLM.addReport(" [ REPORT | Negative ] : Baton application should not allow the user to register "
//						+ "a shared folder if same shared folder is already register.", 1, "EQ", 0, 1);
//				return;
//			}
			
			flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location");
			this.objBrowser.objTLM
			.addReport(
					" [ REPORT | Negative ] : Baton application should not allow the user to register a shared folder if same shared folder is already register."
							+ " .. ", 1, "EQ", flag, 1);
			return;

		} else {
			this.registerContentLoaction("UNC/CIFS/Samba",map, 1);
			Browser.getBrowserInstance().delay(10);
			// Again try to register this location
			this.registerContentLoaction("UNC/CIFS/Samba",map, 1);
			//Verify that location is already registered.
//			String s1 = SuiteUtility.accessSuiteUtility().getToasterMessage();
//			if (s1.contains("Unable to register the content location")) {
//				this.objBrowser.objTLM.addReport(" [ REPORT | Negative ] : Baton application should not allow the user to "
//						+ "register a shared folder if same shared folder is already register.", 1, "EQ", 1, 1);
//				return;
//
//			}
//			else
//			{
//				this.objBrowser.objTLM
//				.addReport(
//						" [ REPORT | Negative ] : Baton application should not allow the user to register a shared folder if same shared folder is already register."
//								+ " .. ", 1, "EQ", 0, 1);
//				return;
//			}
			flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location");
			this.objBrowser.objTLM
			.addReport(
					" [ REPORT | Negative ] : Baton application should not allow the user to register a shared folder if same shared folder is already register."
							+ " .. ", 1, "EQ", flag, 1);
			return;

		}

	}

	public void registerContentLoaction(String clType,
			TreeMap<String, String> contentLoc, int tab) {
		/*
		 * #
		 * ---------------------------------------------------------------------
		 * # # This function will register a content location with user given
		 * data # CLType =
		 * "Register Local Folder/Shared Folder/FTP Server/AMP Server" #
		 * TreeMap<String,String> map = new TreeMap<String, String>();
		 * map.put("Location *","////192.168.4.150//Data1");
		 * map.put("Login *","nasrd"); map.put("Password *","CMmzG^t6HUhw");
		 * 
		 * ContentLoc.accessContentLoc().registerContentLoaction("Shared Location"
		 * , map,1);
		 * 
		 * Usage:
		 * ContentLoc.accessContentLoc().registerContentLoaction("Shared Location"
		 * , map,1); #
		 * ---------------------------------------------------------------------
		 * #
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
					.addReport(
							"MESS : Content Location could not be found from user given param table ..",
							tab);
		}
		{
			ContentLoc.accessContentLoc().select_Content_Location(clType);
			WebElement webelementpop = SuiteUtility.accessSuiteUtility()
					.getBatonPopup();
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, labelName, "Edit",
							ContentLocName, "Forward");
			Browser.getBrowserInstance().delay(5);
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (String key : contentLoc.keySet()) {
				if (!key.equals(labelName)) {
					WebUtility.accessWebUtility().editFormElementForLabel(
							webelementpop, key, "Edit", contentLoc.get(key),
							"Forward");
				}
			}
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,
					"register");
		}
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_C005.",1);
//		String [] contentLoc = {SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/ÃšÂªÃ�ÂªÃ”ÂªÃ£ÂªÃ”"};
		String [] contentLoc = {SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ"};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);

	}
}
