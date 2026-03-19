package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_B002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that �Delete� button successfully removes a FTP server form the list .Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B002");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_B002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B002 ..... ",1);
		/*
		 * Now Registering a FTP Location
		 */
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		TreeMap < String, String> map =new TreeMap<String,String>();
		map.put("Address *", Cl_address);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP",map, 1);
		Browser.getBrowserInstance().delay(5);
		String location = "ftp://btngui@" + map.get("Address *");
		map.put("Address *", location);

		/*
		 * Verifying that content location register Successfully
		 */

		if(ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1)) {
			// Now Delete a content Location
			String [] contentLoc = new String[1] ;
			contentLoc[0] = map.get("Address *");
			ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
			Browser.getBrowserInstance().delay(5);
		}
		// Now validating the Content Location should not exist 
		int flag=0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			Table objTable = new Table(tableElem);
			if (objTable.getElementRow(map.get("Address *"), null) != -1){
				flag=1;
				this.objBrowser.objTLM.addReport(" [ REPORT | CONTENT_LOC ] :Location Is Not Present After Deleting A FTP Location "+ map.get("Address *") + " .. ", 1, "EQ", 0, 1);
				return;
			}
		}
		if (flag==0){
			this.objBrowser.objTLM.addReport(" [ REPORT | CONTENT_LOC ] :Location Is Not Present After Deleting A FTP Location "+ map.get("Address *") + " .. ", 1, "EQ", 1, 1);
		}
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B005 ..... ",1);
		String [] contentLoc = new String[1] ;
		contentLoc[0] = "ftp://btngui@" + SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		Browser.getBrowserInstance().delay(5);
	}

}
