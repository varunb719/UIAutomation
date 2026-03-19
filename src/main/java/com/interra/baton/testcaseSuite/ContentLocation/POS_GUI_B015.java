package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_B015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map = new TreeMap<String, String>();
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton shows message for FTP content location when user tries to save credential with no change.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B015");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_B015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B015.", 1);
        String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		// Now Registering a Shared Location 
		map = new TreeMap<String, String>();
		map.put("Address *", Cl_address);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		Browser.getBrowserInstance().delay(10);
		if (ContentLoc.accessContentLoc().isContentLocationExists(Cl_address, 1)) {
			this.objBrowser.objTLM.addReport("Content location Registered" + " .. ", 1,"EQ", 1, 1);
		}
		
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
       
        innermap.put("Password *", "btngui");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("No changes.");
//		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Baton will show the message 'No changes to save'.....  ", 1,"EQ" ,flag, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B015.", 1);
		String[] content = new String[1];
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		content[0] = "ftp://btngui@"+Cl_address+"";
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);
	}
}