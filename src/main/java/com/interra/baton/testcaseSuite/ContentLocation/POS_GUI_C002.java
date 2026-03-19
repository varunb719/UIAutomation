package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_C002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
						"<Verify that �Remove� button successfully removes a Shared folder form the list.  Note: Not Appicable for Mac Standard Edition.  Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C002");
		attributeMap.put("SVN_REVISION",
						"63128");
	}

	public POS_GUI_C002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C002.",1);
		/*
		 * Now Registering a Shared  Location
		 */
//		TreeMap < String, String> map =new TreeMap<String,String>();
//
//		map.put("Location *", "\\\\192.168.5.32\\BatonGuiAutomation_SHARED\\BatonDump");
//		map.put("Login", "media");
//		map.put("Password", "CMmzG^t6HUhw");
//		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",
//				map, 1);
//		Browser.getBrowserInstance().delay(5);
//
//		/*
//		 * Verifying that content location register Successfully
//		 */
//		
//		Browser.getBrowserInstance().delay(5);
//		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj();
//		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
//			Table objTable = new Table(tableElem);
//			if (objTable.getElementRow(map.get("Location *"), null) != -1) {
//				this.objBrowser.objTLM.addReport(
//						" [ REPORT | CONTENT_LOC ] :Location Is Registered And Present On Content Location Page "
//								+ map.get("Location *") + " .. ",
//						1, "EQ", 1, 1);
//				break;
//			}
//		}
//		// Now Delete a content Location
//		String [] contentLoc = new String[1] ;
//		contentLoc[0] = map.get("Location *");
//		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
//        Browser.getBrowserInstance().delay(5);
//        // Now validating the Content Location should not exist 
//        int flag=0;
//       elementparser = ElementParser.accessParser()
//				.processElementAsForm("CENTER_FORM");
//		 wb = elementparser.getElementObj();
//		for (WebElement tableElem : ElementParser.accessParser()
//				.getListOfElements("table", wb)) {
//			Table objTable = new Table(tableElem);
//			
//			if (objTable.getElementRow(map.get("Location *"), null) != -1){
//		        flag=1;
//				this.objBrowser.objTLM.addReport(
//						" [ REPORT | CONTENT_LOC ] :Location Is Not Present After Deleting A Shared Location "
//								+ map.get("Address *") + " .. ", 1, "EQ", 0, 1);
//				return;
//			}
//	}
//	if (flag==0){
//		this.objBrowser.objTLM.addReport(
//				" [ REPORT | CONTENT_LOC ] :Location Is Not Present After Deleting A Shared Location "
//						+ map.get("Address *") + " .. ", 1, "EQ", 1, 1);
//	}
	}

	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_C002.",1);

	}

}
