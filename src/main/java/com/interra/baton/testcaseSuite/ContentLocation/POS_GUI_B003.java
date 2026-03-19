package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_B003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map = new TreeMap<String, String>();
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can register a FTP server with machine name in place of machine IP in the address field");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B003");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_B003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B003.", 1);
        String Cl_name = SuiteUtility.accessSuiteUtility().getMachineNameFromIP(SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress());
        String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
        /**Delete the content location, if already registered**/
		String[] content = new String[1];
		content[0] = "ftp://btngui@"+Cl_address+"";
		System.out.println(content[0]);
		System.out.println("CL NAme  " + Cl_name);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		try {
			ContentLoc.accessContentLoc().deleteConLocation(content, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content Location not present already. ", 1);
		}
		Browser.getBrowserInstance().delay(5);
		/** Now Registering a Shared Location */
		map = new TreeMap<String, String>();
		map.put("Address *", Cl_name);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		Browser.getBrowserInstance().delay(10);
		if (ContentLoc.accessContentLoc().isContentLocationExists(Cl_name, 1)) {
			this.objBrowser.objTLM.addReport("Content location Registered" + " .. ", 1,"EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport("Content location Registered" + " .. ", 1,"EQ", 0, 1);
		}
	}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B003.", 1);
		String[] content = new String[1];
		//String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		String Cl_name = SuiteUtility.accessSuiteUtility().getMachineNameFromIP(SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress());
	       
		content[0] = "ftp://btngui@"+Cl_name+"";
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);
	}
}