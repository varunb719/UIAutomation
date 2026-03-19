package com.interra.baton.testcaseSuite.Unicode;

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

public class UNICODE_POS_GUI_C002 {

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
		attributeMap.put("SCENARIO","<Verify that Delete button successfully removes a shared folder named in UNICODE form the list.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_C002");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_C002 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_C002.", 1);
		/** Verifying that content location register Successfully */
		String location = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "\\BatonDump\\WatchDump\\뮻호뮻호";
		}
		else{
		location = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/뮻호뮻호";	
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *",location);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		List<WebElement> list = ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj());
		for (WebElement element : list) {
			System.out.println(element.getText());
			if (element.getText().equalsIgnoreCase(map.get("Location *"))) {
				flag = 1;
				this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file"
						+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
				break;
			}
		}
		if (flag == 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | FOLDERS ] :Location Is  Present For Schedule a file" + map.get("Location *") + " .. ",
					1, "EQ", 0, 1);
		}
		// Now Disable the content Location
		String[] contentLoc = new String[1];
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

					if (null != element.getAttribute("src")
							&& element.getAttribute("src").contains("/@@/batonimage/new_image/setup/false.png")) {
						this.objBrowser.objTLM.addReport("MESS : Content location is Disabled", 1);
						flag = 1;
						break;
					}
					if (flag == 1)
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
						+ element.getText().trim() + " .. ", 1, "EQ", 0, 1);
				break;

			}
		}

		if (flag == 0) {
			this.objBrowser.objTLM.addReport(" [ REPORT | FOLDERS ] :Location Is Not Present For Schedule a file"
					+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
		}

		// Delete The Local Content location
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location deleted ", 1, "EQ", 0, 1);
		} else {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location deleted",1, "EQ", 1, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_C002.", 1);

	}

}
