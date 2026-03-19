package com.interra.baton.testcaseSuite.Negative;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_A001 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton application should not allow the user to register two FTP server with same IP address and login. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_A001");
		attributeMap
				.put("SVN_REVISION",
						"64735");
	}

	public NEG_GUI_A001(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_A001 ..... ",
						1);
       
		/**
		 * Register a  FTP Location 
		 */
		String Cl_address = SuiteUtility.accessSuiteUtility().getFTPIPAddress().toString();
		//Check for content location exists 
		HashMap<String, String> contentLocationMap = RestApiCaller.accessRestApiCaller().getListOfContentLocation(null);
		int chk_flag = 0;
		System.out.println(contentLocationMap);
		for (String key : contentLocationMap.keySet()) {
			if(key.contains("ftp://btngui@"+Cl_address)) {
				chk_flag = 1;
			}
		}
		if(chk_flag == 0) {
			/** Shared Location */
			map = new TreeMap<>();
			map.put("Name *", "FTPLocation");
			map.put("Login *", "btngui");
			map.put("Password *", "btngui");
			map.put("Address *", new File(SuiteUtility.accessSuiteUtility().getFTPIPAddress()).toString());
			map.put("Server Type *", "Standard");
			map.put("Port *", "21");
			Object returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("FTP", map, null);
			System.out.println(returnjson);
		}
		map = new TreeMap<>();
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		//Again Register Content Location
		map.put("Address *", new File(SuiteUtility.accessSuiteUtility().getFTPIPAddress()).toString());
		map.put("Name *", "FTP Location1");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().select_Content_Location("FTP");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String key : map.keySet()) {
			if ((key.equals("Server Type *") || key.equals("Transfer Type *") || key.equals("Drive Letter *"))) {
				ContentLoc.accessContentLoc().dropdownInRegisterContentLocation(key, map.get(key));
				
				}else{
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit",map.get(key),"Forward");
					}
			}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Register");
		
	int flag=0;
	String toasterMsg = SuiteUtility.accessSuiteUtility().getToasterMessage();
	System.out.println("The value of the toasterMsg :  "+toasterMsg);
	if(toasterMsg.contains("Unable to register the content location. Exception: Content Location with same path already exists")){
		flag+=1;
	}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Negative ] : Baton application should not allow the user to register  Same IP as FTP server twice.............."
					 + " .. ", 1, "EQ",flag, 1);
	}	

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_A001 ..... ",
						1);
	}
}
