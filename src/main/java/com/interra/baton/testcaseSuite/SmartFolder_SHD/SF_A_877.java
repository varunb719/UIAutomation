package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_877 {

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
		attributeMap.put("SCENARIO",
				"<Verify that on Suspending/resuming smart folder, Smart folder should be resumed/Suspend and same should be updated in Smart folder listing page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_877");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("OS", "NotMac");
	}

	public SF_A_877(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		System.out.println("Teh value of the string is  " + SuiteUtility.accessSuiteUtility().getLocalDumpPath()
				+ "\\ImportSmartFolder\\SF_A_877.xml");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_877 ..... ",

				1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			System.out.println("The elem data dojo object is   " + elem.getAttribute("data-dojo-attach-point"));
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").trim().equalsIgnoreCase("importSmartFolderButton")) {
				elem.click();
				break;
			}
		}

		String xpath = "input[type='file']";

		WebElement elem1 = objBrowser.getDriverInstance().findElement(By.cssSelector(xpath));

		elem1.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/batonDump/ImportSmartFolder"
				+ File.separator + "SF_A_877.xml");

		//
		// WebElement suitepop=
		// SuiteUtility.accessSuiteUtility().getBatonPopup();
		// for(WebElement e:
		// ElementParser.accessParser().getListOfElements("input", suitepop)){
		// System.out.println("teh elemen name value osi
		// "+e.getAttribute("name"));
		// if(null!=e.getAttribute("name") &&
		// e.getAttribute("name").equals("import")){
		// e.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"\\ImportSmartFolder\\SF_A_877.xml");
		// Browser.getBrowserInstance().delay(3);
		// break;
		// }
		//
		// }
		WebElement suitepop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(suitepop, "importButton");
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(10);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();

		// To validate the Register of Smart Folder
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		int pathName = -1;
		int Status = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("Name");
			pathName = objTable.getColIdxOfHeader("Folder Path");
			Status = objTable.getColIdxOfHeader("Status");
			if (fileName > 0 && pathName > 0 && Status > 0)

				break;
		}
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		l.remove(0);
		String[] path = { "\\\\192.168.4.90\\Baton\\Baton Regression\\Oliver_Data\\Data1\\TestStreams" };
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
			path[0] = path[0].replaceAll("/", "\\\\");
			System.out.println("The apath value is    " + path[0]);
		} else {
			System.out.println("Code is running in Mac");
		}

		int count = 0;

		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			if (objTable.getTextOfCell(0, pathName).equals(path[0])) {
				for (WebElement element : ElementParser.accessParser().getListOfElements("span",
						objTable.getCellInstance(0, Status))) {
					System.out.println("The Value under that is   " + element.getAttribute("class"));
					if (null != element.getAttribute("class")
							&& element.getAttribute("class").equals("notwatchedicon")) {
						this.objBrowser.objTLM.addReport(
								" [Report |SmartFolder] : that �scan status� when smart folder is �Idle� state and user click on �Resume Watching�....... ",
								1, "EQ", 1, 1);
						count = 1;
						break;
					}
				}

			}

		}

		this.objBrowser.objTLM.addReport(
				" [Report |SmartFolder] : Button should be displayed for every registered smart folder�...... ", 1,
				"EQ", count, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_877 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

	}

}
