package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_B017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap < String, String> map;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"<Verify that Baton display proper error message when user tries to enter any alphabet, alphanumerics, multiple while space, special character in the Port field for FTP content location.Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B017");
		attributeMap
		.put("SVN_REVISION",
				"65484");
	}

	public POS_GUI_B017(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for ContentLoc_POS_GUI_B017..... ",
				1);



		/*
		 * Now Registering a FTP Location
		 */
		String add = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		map =new TreeMap<String,String>();

		map.put("Address *", add);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		String [] contentLoc = new String[1] ;
		contentLoc[0] = "ftp://btngui@" + map.get("Address *");
		try {
			ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Content Location does not exists initially. ", 1);
		}
		ContentLoc.accessContentLoc().registerContentLoaction("FTP",
				map, 1);
		String location = "ftp://btngui@" + map.get("Address *");
		map.put("Address *", location);
		// Now Editing the Port value 

		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
		TreeMap < String, String> innermap =new TreeMap<String,String>();
		this.objBrowser.setAPIStepMark(1); 
		innermap.put("Port *", "@#$%asdf");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		String toolTip=SuiteUtility.accessSuiteUtility().getToolTipMessage(wb);
		System.out.println("The value under the tool tip is   "+toolTip);
		if(toolTip.equals("Invalid field value")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | CONTENT_LOC ] :Baton display proper error message when user tries to enter any alphabet, alphanumerics, multiple while space, special character in the Port field for FTP content location."
							+ " .. ", 1, "EQ", 1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | CONTENT_LOC ] :Baton display proper error message when user tries to enter any alphabet, alphanumerics, multiple while space, special character in the Port field for FTP content location."
						+ " .. ", 1, "EQ", 0, 1);


	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for ContentLoc_POS_GUI_B017 ..... ",
				1);




		/*
		 * Verifying that content location register Successfully
		 */
		ContentLoc.accessContentLoc().isContentLocationExists(
				map.get("Address *"), 1);

		// Now Delete a content Location
		String [] contentLoc = new String[1] ;
		contentLoc[0] = map.get("Address *");
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}

}
