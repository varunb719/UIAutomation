package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_A002 {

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
		attributeMap.put("SCENARIO","<Verify that user can successfully enable or disable specified "
				+ "local\\Shared\\ FTP content locations Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A002");
		attributeMap
				.put("SVN_REVISION",
						"63128");
	}

	public POS_GUI_A002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		ArrayList<String> tpList = new ArrayList<>();
		if(true)
			return;
       
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A002.",1);
		/** Verifying that content location register Successfully */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		map.put("Login", "batonQA");
		map.put("Password", "B@70nQ@D#c17");
		if(ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)){
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists",1);
		}else{
			/** Register a Shared location */
			//ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, null);

			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		List<WebElement> list = ElementParser.accessParser().getListOfElements(	"ALL",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj());
		for (WebElement element : list) {
			System.out.println(element.getText());
			if (element.getText().equalsIgnoreCase(map.get("Location *"))) {
				flag = 1;
				this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file"
				+ map.get("Location *") + " .. ", 1,"EQ", 1, 1);
				break;
				}
			}
		if (flag == 0) {
			this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file"
					+ map.get("Location *") + " .. ", 1, "EQ", 0, 1);
			}
		// Now Disable the content Location
		String [] contentLoc = new String[1] ;
		contentLoc[0] = map.get("Location *");
		ContentLoc.accessContentLoc().disableConLocation(contentLoc, 1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			Table objTable = new Table(tableElem);
			if (objTable.getElementRow(map.get("Location *"), null) != -1) {
				List<WebElement> List1 = new ArrayList<WebElement>();
				List1 = objTable.getElementObjListOfCell(0, 5);
				for (WebElement element : List1) {

					if (null != element.getAttribute("src")	&& element.getAttribute("src").contains("/@@/batonimage/new_image/setup/false.png")) {
						this.objBrowser.objTLM.addReport("MESS : Content location is Disabled", 1);
						flag = 1;
						break;
					}
					if(flag == 1)
						break;

				}
			}
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		flag = 0;
		list = ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj());
		for (WebElement element : list) {
			if (element.getText().equalsIgnoreCase(map.get("Location *"))) {
				flag = 1;
				this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is Not Present For Schedule a file"
						+ element.getText().trim() + " .. ", 1, "EQ",0, 1);
				break;

			}
		}

		if (flag == 0) {
			this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is Not Present For Schedule a file"
					+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
		}
		ContentLoc.accessContentLoc().EnableConLocation(contentLoc, 1);
		Browser.getBrowserInstance().delay(10);
		/*
		 * Now Registering a FTP Location
		 */
		map.clear();

		map.put("Address *", SuiteUtility.accessSuiteUtility().getFTPIPAddress());
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
//		ContentLoc.accessContentLoc().registerContentLoaction("FTP Server",	map, 1);
		Browser.getBrowserInstance().delay(5);
		String location = "ftp://btngui@" + map.get("Address *");
		System.out.println(location);
		map.put("Address *", location);

		/*
		 * Verifying that content location register Successfully
		 */
		ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1);
		// If content location is connected
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		flag = 0;
		list = ElementParser.accessParser().getListOfElements("ALL",ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj());
		for (WebElement element : list) {
			if (element.getText().equalsIgnoreCase(map.get("Address *"))) {
				flag = 1;
				this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file"
						+ map.get("Address *") + " .. ", 1, "EQ", 1, 1);
				break;
			}
		}
		if (flag == 0) {
			this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file"
					+ map.get("Address *") + " .. ", 1, "EQ", 0, 1);
			}
		// Now Disable the content Location
		contentLoc[0] = map.get("Address *");
		ContentLoc.accessContentLoc().disableConLocation(contentLoc, 1);

		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			Table objTable = new Table(tableElem);
			if (objTable.getElementRow(map.get("Address *"), null) != -1) {
				List<WebElement> List1 = new ArrayList<WebElement>();
				List1 = objTable.getElementObjListOfCell(0, 5);
				for (WebElement element : List1) {

					if (null != element.getAttribute("src") && element.getAttribute("src").contains("/@@/batonimage/new_image/setup/false.png")) {
						this.objBrowser.objTLM.addReport("MESS : Content location is Disabled", 1);
						break;
					}

				}
			}
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		flag = 0;
		list = ElementParser.accessParser().getListOfElements(
				"ALL",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj());
		for (WebElement element : list) {
			if (element.getText().equalsIgnoreCase(map.get("Address *"))) {
				flag = 1;
				this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is Not Present For Schedule a file"
								+ map.get("Address *") + " .. ", 1, "EQ", 0, 1);
				break;

			}
		}
		if (flag == 0) {
			this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is Not Present For Schedule a file"
							+ map.get("Address *") + " .. ", 1, "EQ", 1, 1);
		}
		ContentLoc.accessContentLoc().EnableConLocation(contentLoc, 1);
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A002.",1);

	}

}
