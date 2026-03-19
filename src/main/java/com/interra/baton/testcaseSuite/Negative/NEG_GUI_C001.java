package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

//TODO: for Mac 
public class NEG_GUI_C001 {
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
						"<Verify that Baton application should not allow the user to  register a shared folder if �Location� field is blank>");
		attributeMap.put("JIRA_ID", "BTN-23498");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_C001");
		attributeMap
				.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_C001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_C001 ..... ",
						1);
       
	
		/**
		 * Register a Shared  location, 
		 */
		map = new TreeMap<String, String>();
		map.put("Location *","");
		map.put("Login","nasrd");
	    map.put("Password","CMmzG^t6HUhw");
		this.registerContentLoaction(
				"UNC/CIFS/Samba", map, 1);
		WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
		int flag=0;
		if(s.equals("This value is required.")){
			flag+=1;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application should not allow the user to  register a shared folder if �Location� field is blank..............."
						 + " .. ", 1, "EQ",flag, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_C001 ..... ",
						1);

	
	}
	
	public void registerContentLoaction(String clType,TreeMap<String, String> contentLoc, int tab) {
		/*
		 * #
		 * ---------------------------------------------------------------------
		 * # # This function will register a content location with user given
		 * data # CLType =
		 * "Register Local Folder/Shared Folder/FTP Server/AMP Server" #
		 * TreeMap<String,String> map = new TreeMap<String, String>();
		 * map.put("Location *","\\\\192.168.4.150\\Data1");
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
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		if (contentLoc.containsKey("Location *")) {
			ContentLocName = contentLoc.get("Location *");
			} else if (contentLoc.containsKey("Address *")) {
				ContentLocName = contentLoc.get("Address *");
				} else {
					this.objBrowser.objTLM.addReport("MESS : Content Location could not be found from user given param table.",tab);
					}
		if (ContentLoc.accessContentLoc().isContentLocationExists(ContentLocName, tab)) {
			ContentLoc.accessContentLoc().select_Content_Location(clType);
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (String key : contentLoc.keySet()) {
				if ((key.equals("Server Type *") || key.equals("Transfer Type *") || key.equals("Drive Letter *"))) {
					ContentLoc.accessContentLoc().dropdownInRegisterContentLocation(key, contentLoc.get(key));
					
					}else{
						WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit",contentLoc.get(key),"Forward");
						}
				}
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"register");
			}
		}
	
}
