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

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

//TODO:NOT valid for the Standard Releases
public class SF_A_834 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that  all the filters gets delete when user selects  the option ��Delete all filters� of a Smart Folder and then further clicks on the Ok button present in the confirmation pop up.........>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_834");
		attributeMap.put("SVN_REVISION", "67181");
	}

	public SF_A_834(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_834 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[] { "Number of Audio tracks", "is", "4" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		// Go to SMart Folder Page
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		// Now Click on More Option
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='upButton']")));
		Browser.getBrowserInstance().delay(5);
		String  pathDU = path;
		
		String xpath = "//td[text()='" + pathDU.replace("/", "\\") + "']//following-sibling::td//span[@class = 'threeverticaldots']";
		WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		// for(WebElement
		// elem:ElementParser.accessParser().getListOfElements("img",
		// ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
		// if(null!= elem.getAttribute("src") &&
		// elem.getAttribute("src").contains("dots-three-vertical.png")){
		// elem.click();
		// break;
		// }
		// }

		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {

			if (elm.getText().trim().equals("Delete all filters")) {
				TLM.accessTLM().addReport(" [ REPORT | Search ] Click on   " + elm.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0, 1);
				break;
			}

		}

		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement el : ElementParser.accessParser().getListOfElements("input", element)) {

			if (null != el.getAttribute("data-dojo-attach-point")
					&& el.getAttribute("data-dojo-attach-point").equals("okButton")) {
				TLM.accessTLM().addReport(" [ REPORT | Search ] Click on  OK Button .....", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		Browser.getBrowserInstance().delay(5);
		for (WebElement element1 : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (element1.getText().equals("Post QC Filters (Applied in the order shown)")) {
				element1.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		element = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("div", element)) {
			if (e.getText().equals("No filters found.") && e.getAttribute("class") != null
					&& e.getAttribute("class").equals("dgrid-no-data")) {
				flag += 1;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : All the filters (Newly added or Existing) should get deleted when user clicks on the OK button.   "

						+ " ....................... ",
				1, "EQ", flag, 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_834 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}
