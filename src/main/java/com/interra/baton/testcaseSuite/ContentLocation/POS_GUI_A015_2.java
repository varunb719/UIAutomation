package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.HashMap;
import java.util.List;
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

public class POS_GUI_A015_2 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"<Verify that Baton shows tasklimit=blank by default at the time of registration of content location.(for FTP)>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A015_2");
		attributeMap
		.put("SVN_REVISION",
				"63360");
	}

	public POS_GUI_A015_2(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A015_2 ..... ",
				1);
		/***Delete the already registered FTP Location**/
//		String[] contentLocArr = { "ftp://btngui@192.168.5.90" };
//		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
		String value="";
		// First Check for Task Limit shown blank while Registering content Location		
		int flag=0;		
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().select_Content_Location("FTP");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
		List<WebElement> List = ElementParser.accessParser()
				.getListOfElements("tr", webelementpop);
		List<WebElement> a= ElementParser.accessParser()
				.getListOfElements("table", webelementpop);
		System.out.println(a.size());
		for (WebElement tableElem : ElementParser.accessParser()
				.getListOfElements("table", webelementpop)){
			Table objTable = new Table(tableElem);
			int Row=	objTable.getRowOfElementWithoutHeader(List, "Task Limit");
			List<WebElement>List1=ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(Row, 1));
			for (WebElement eelem:List1){
				if (null != eelem.getAttribute("data-dojo-attach-point") && eelem.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")){
					value=  eelem.getAttribute("value");
					flag=1;
					break;
				}
			}
			if (flag==1){
				break;
			}



		}

		if (value.equals("")){
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_2]:The Value of the Task limit Shown by Default is null while Registering FTP Content Location ", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_2]:The Value of the Task limit Shown by Default is null while Registering FTP Content Location ", 1, "EQ", 1, 0);
		}

		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "closeButtonNode");

		/*
		 * Register a Local  location
		 */
		map = new TreeMap<String, String>();
		map.put("Address *", "192.168.5.90");
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"FTP", map, 1);

		// Now Checking in Edit Content Location for Task Limit

		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		Browser.getBrowserInstance().delay(2);
		ContentLoc.accessContentLoc().clickLocationName("ftp://btngui@192.168.5.90");
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		// Click on Edit button
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(2);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"CENTER_FORM");
		wb = elementparser.getElementObj();

		flag=0;
		value="";
		List<WebElement> List4 = ElementParser.accessParser()
				.getListOfElements("tr", wb);
		for (WebElement tableElem : ElementParser.accessParser()
				.getListOfElements("table", wb)){
			Table objTable = new Table(tableElem);
			int Row=	objTable.getRowOfElementWithoutHeader(List4, "Task Limit");
			List<WebElement>List1=ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(Row, 1));
			for (WebElement eelem:List1){
				if (null != eelem.getAttribute("data-dojo-attach-point") && eelem.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")){
					value=  eelem.getAttribute("value");
					flag=1;
					break;
				}
			}
			if (flag==1){
				break;
			}

		}

		if (value.equals("")){
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_2]:The Value of the Task limit Shown by Default is null after Registering FTP Content Location ", 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport("[Content_Loc_POS_GUI_A015_2]:The Value of the Task limit Shown by Default is null after Registering FTP Content Location ", 1, "EQ", 1, 0);
		}


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A015_2 ..... ",
				1);

		// Delete The Local Content location
		String [] contentLoc={"ftp://btngui@192.168.5.90"};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		
		/***Register the FTP Location as in Base State**/
		map = new TreeMap<String, String>();
		map.put("Address *", "192.168.5.90");
		map.put("Name *", "FTPLocation");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"FTP", map, 1);

	}

}
