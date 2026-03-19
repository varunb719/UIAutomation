package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_A002 {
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
		attributeMap.put("SCENARIO","<Verify that Baton application should not allow the user to register FTP server if any of the mandatory field is blank>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_A002");
		attributeMap.put("SVN_REVISION","64784");
	}

	public NEG_GUI_A002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_A002 ..... ",1);
		String Ftp = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		TreeMap < String, String> map = new TreeMap<String,String>();
		map.put("Address *", Ftp);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		Browser.getBrowserInstance().delay(5);
		String location = "ftp://btngui@" + map.get("Address *");
		map.put("Address *", location);

		if(ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1)) {
			/***   Now Delete a content Location   ***/
			String [] contentLoc = new String[1] ;
			contentLoc[0] = map.get("Address *");
			ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
			Browser.getBrowserInstance().delay(5);
		}
		
		/*** Register a  FTP Location ***/
		map = new TreeMap<String, String>();
		map.put("Address *", Ftp);
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);

		WebElement webelement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s = SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
		int flag = 0;
		if(s.equals("This value is required.")){
			flag += 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | Negative ] : Baton application should not allow the user to register FTP server if any of the mandatory field is blank.............."+ " .. ", 1, "EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_A002 ..... ",1);
		String Ftp = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", Ftp);
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
	}
}
