package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_B002 {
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
						"<Verify that same location can not be added twice. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B002");
		attributeMap
				.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_B002(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B002 ..... ",
						1);
       
		
		
		/**
		 * Register a Local  location, 
		 */
		map = new TreeMap<String, String>();
		map.put("Location *","D:");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"SAN", map, 1);
		
		
		/**
		 * Again register a content Location with same parameter
		 * The toaster message will be "Unable to register the content location. Exception: This content location is already registered."
		 */
		
		
		ContentLoc.accessContentLoc().select_Content_Location("SAN");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String key : map.keySet()) {
			if ((key.equals("Server Type *") || key.equals("Transfer Type *") || key.equals("Drive Letter *"))) {
				ContentLoc.accessContentLoc().dropdownInRegisterContentLocation(key, map.get(key));
				
				}else{
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit",map.get(key),"Forward");
					}
			}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Register");
		String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: Content Location with same path already exists");
		TLM.accessTLM().addReport(" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location...."+ " .. ", 1, "EQ",flag, 1);
//		String s= null;
//		s=SuiteUtility.accessSuiteUtility().getToasterMessage();
//		System.out.println("The toaster messgaeee   "+s);
//		if(s.contains("Unable to register the content location. Exception: This content location is already registered.")){
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location............."
//							 + " .. ", 1, "EQ",1, 1);
//			return;
//		}
//		this.objBrowser.objTLM.addReport(
//				" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location............."
//						 + " .. ", 1, "EQ",0, 1);
		}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B002 ..... ",
						1);

		String s=map.get("Location *")+"\\ on "+ SuiteUtility.accessSuiteUtility().getSystemName();
		String [] contentLoc={s};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	
	}
}
