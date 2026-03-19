package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_I031 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that on clicking Baton ->Task->Schedule  the paginator control should not be available if the number of pages ie. Tasks /Folders/Files list is just one page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I031");
		attributeMap
				.put("SVN_REVISION",
						"63360");
	}

	public POS_GUI_I031(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I031..... ",1);
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("exploreinput")){
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("	[  REPORT | TestCase ] : The Folder path is set in Search Box  on Right side in BreadCrum.", 1);
                }
			}

		Browser.getBrowserInstance().delay(5);
		int page_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getAttribute("class").equals("dgrid-next dgrid-page-link dgrid-page-disabled"))	{
				page_flag = 1 ;
				break;
				}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :The paginator control is not available "
				+ "if the number of pages ie. Tasks /Folders/Files list is just one page.", 1, "EQ", page_flag, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I031 ..... ",1);
	}
}
