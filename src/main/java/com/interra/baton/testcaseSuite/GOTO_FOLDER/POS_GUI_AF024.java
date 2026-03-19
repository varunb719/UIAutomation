package com.interra.baton.testcaseSuite.GOTO_FOLDER;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AF024 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can profile a file after exploring a shared path.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AF024");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_AF024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AF024", 1);

		Folders.accessFolders().gotoFoldersPage();

		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);

		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null
					&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				this.objBrowser.objTLM
						.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);

		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
//				web.clear();
				web.sendKeys(
						SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AC3DVD\\AC3(Dolby)\\clip.AC3");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
						+ "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}

		Browser.getBrowserInstance().delay(2);

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");

		WebElement wb = elementparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");

		Folders.accessFolders().clickingProfileTab();

		Profiler.accessProfiler().gotoProfiler();

		WebUtility.accessWebUtility().refreshBrowser();

		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("field-FileName")) {
				if (elem.getText().contains("clip.AC3")) {
					flag = 1;
				}
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_AF024 ] : Baton successfully explored the path and file got scheduled...", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AF024", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}