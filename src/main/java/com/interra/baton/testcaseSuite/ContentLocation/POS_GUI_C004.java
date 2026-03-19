package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_C004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap < String, String> map =new TreeMap<String,String>();

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","< Verify that only user with 'admin' privilages should be allowed to change "
				+ "the login and password for existing shared content location.Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "BTN-22078");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C004");
		attributeMap.put("SVN_REVISION","63128");	}

	public POS_GUI_C004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C004",1);
		/** Now Registering a Shared  Location  */
        TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
		map.put("Location *", "\\\\192.168.5.32\\BatonGuiAutomation_SHARED\\BatonDump");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",
				map, 1);
		Browser.getBrowserInstance().delay(5);

		/*
		 * Verifying that content location register Successfully
		 */
		
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {					
			Table objTable = new Table(tableElem);		
			if(objTable.getElementRow(map.get("Location *"), null) != -1) {									
				this.objBrowser.objTLM.addReport(
						" [ REPORT | CONTENT_LOC ] :Location Is Registered And Present On Content Location Page "
								+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
			
			break;
			}
		}
		
		// this part of code is committed due to not working of login and logout option
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(2);
		Home.accessHome().batonLogin("admin","admin",1);
		
		Browser.getBrowserInstance().delay(5);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		
		// Now Entering the login and password change For Shared location
		this.objBrowser.setAPIStepMark(1);
		
		innermap.put("Login", "login1");
		innermap.put("Password", "password");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		System.out.println(SuiteUtility.accessSuiteUtility().getToasterMessage());
		
		//To get the toaster for invalid password.
//		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
//		System.out.println("TOASTER IS ::::::: " + toaster);
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | TESTCASE ] :For invalid login and password , correct error toaster got...", 1, "EQ", SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to update the content location. Exception: Login or password is incorrect."), 1);
		
	}
     /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(
						" [ Testcase | cleanState ] : Execution initiated for ContentLoc_POS_GUI_C004 ..... ",
						1);
		String [] contentLoc={"\\\\192.168.5.32\\BatonGuiAutomation_SHARED\\BatonDump"};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}
}
