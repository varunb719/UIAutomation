package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_B007_2 {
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
						"<Verify that Baton shows error message if user enter 0 for the task limit of already registered content location.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B007_2");
		attributeMap.put("SVN_REVISION",
						"71529");
	}

	public NEG_GUI_B007_2(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B007_2 ..... ",1);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		map = new TreeMap<String, String>();
		map.put("Location *", Path);
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		map.put("Task Limit", "5");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		Browser.getBrowserInstance().delay(5);
		
		
		
//		String IP = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
//		map = new TreeMap<String, String>();
//		map.put("Location *", "\\\\192.168.4.52");
//		map.put("Name *", "Shared Location");
//		map.put("Login", "media");
//		map.put("Password", "CMmzG^t6HUhw");
////		map.put("Task Limit", "");
//		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		/** Edit Local Content Location**/
		Browser.getBrowserInstance().setAPIStepMark(1);
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "0");
        innermap.put("Password", "B@70nQ@D#c17");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		/**
		 * 
		 * The Tool Tip Comes UP"
		 */
		
		
		//
//		String s= null;
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to update the content location. Reason: Task limit should be greater than or equal to 1");
//		String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
//		if(s.contains("Unable to Update the content location. Exception: Tasklimit should be greater than 1.")){
//			flag+=1;
//		}
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application should not allow the user to  edit tak limit if task limit is Set 0"
							 + " .. ", 1, "EQ",flag, 1);

		}
		
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B007_2 ..... ",
						1);
		String s=map.get("Location *");
		String [] contentLoc={s};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		
	
	}
}
