package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.RestCall;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.PostgresUtil;
import com.interra.baton.library.sustainableLib.PureRest;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.testcaseSuite.S3_Local.Base_State;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class SmartFolder {

	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static SmartFolder objSmartFolder = null;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
	int report = 0;
	String xpath = null;

	static XSSFWorkbook workbook = new XSSFWorkbook();

	static XSSFSheet spreadsheet = workbook.createSheet("Verification Duration");

	XSSFRow row;

	static int rowid = 1;
	private static final Map<String, String> REST_PARAM_REPLACEMENTS = new HashMap<>();
	static {
	    REST_PARAM_REPLACEMENTS.put("Video Format", "video_format");
	    REST_PARAM_REPLACEMENTS.put("is in", "is_in");
	    REST_PARAM_REPLACEMENTS.put("J2C Video", "J2CVideo");
	    REST_PARAM_REPLACEMENTS.put("QC", "qc");
	    REST_PARAM_REPLACEMENTS.put("Urgent", "urgent");
	    REST_PARAM_REPLACEMENTS.put("Normal", "normal");
	    REST_PARAM_REPLACEMENTS.put("File Name", "file_name");
	    REST_PARAM_REPLACEMENTS.put("Verification Result", "verification_result");
	    REST_PARAM_REPLACEMENTS.put("QC Options", "qc");
	    REST_PARAM_REPLACEMENTS.put("Move", "move");
	    REST_PARAM_REPLACEMENTS.put("Material eXchange Format", "MXF");
	    REST_PARAM_REPLACEMENTS.put("Content Type", "content_type");
	    REST_PARAM_REPLACEMENTS.put("Rename", "rename");
	    REST_PARAM_REPLACEMENTS.put("MPEG Dash File", "MPEGDASH");
	    REST_PARAM_REPLACEMENTS.put("matches regex", "regex_match");
	    
	    
	    
	    
	    
	    

	    // add as needed
	}

	// Class constructor declared here
	private SmartFolder() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	/**
	 * #########################################################################
	 * ##############################
	 * ###########################################
	 * ###########################################################
	 */

	// go to Smart Folder Page
	public void gotoSmartFolderPage() {
		// SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		// Browser.getBrowserInstance().delay(5);
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("a",
		// ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj()))
		// {
		// if (elem.getText().trim().equals("Smart Folders")) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the " +
		// elem.getText().trim() + " .. ", 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
		// break;
		// }
		// }
		// /** Click on other place. **/
		// Browser.getBrowserInstance().delay(3);
		// for (WebElement
		// element:ElementParser.accessParser().getListOfElements(
		// "div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		// if(null !=element.getAttribute("data-dojo-attach-point") &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
		// WebUtility.accessWebUtility().clickElement(element);
		// this.objBrowser.objTLM.addReport("Repot : ALB | Click on Right Side
		// Drop Down button in header Section", 1);
		// }
		// }
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		// WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
	}

	/**
	 * @Parameters TreeMap<String, String> map= new TreeMap<String, String>();
	 *             map.put("Path",new String[]{
	 *             "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_4"
	 *             }); or map.put("Path", new String[]{
	 *             "ftp://btngui@192.168.4.116/BatonDump/WatchDump/quar_1" });
	 *             map.put("Name:",new String[]{ "FirstSmartFolderAutomation"});
	 *             map.put("Description:", new String[]{
	 *             "Inteera Systems First Smart Folder"});
	 * 
	 * @Usage SmartFolder.accessSmartFolder().registerSmartFolder(map);
	 */
	public void registerSmartFolder(TreeMap<String, String[]> map) {

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders::RegisterSmartFolder] : This API Register Smart Folder without any Pre QC and Post QC .......",
				1);
		if (master.UI_REST == "UI") {

			String refreshPath = null;
			String temp = map.get("Path")[0];
			if (temp.startsWith("ftp://btngui@")) {
				temp = temp.replace("\\", "/");
				refreshPath = map.get("Path")[0].substring(0, temp.lastIndexOf("/"));
			} else {
				if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
					temp = temp.replace("/", "\\");
					refreshPath = map.get("Path")[0].substring(0, temp.lastIndexOf("\\"));
				}
			}
			SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(refreshPath);

			// SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);

			List<WebElement> list = new ArrayList<WebElement>();
			TLM.accessTLM().addReport("Clicking on navigation bar", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BatonNavigationBar")), 1);

			try {
				WebElement loc = FolderOR.getElement("INPUT_BatonNavigationBar");
				String[] path = map.get("Path");

				// loc.clear();
				// Browser.getBrowserInstance().delay(1);
				loc.sendKeys(path[0]);
				Browser.getBrowserInstance().delay(1);
				// loc.click();
				loc.sendKeys(Keys.ENTER);
				report = 1;
			} catch (Exception e) {

				report = 0;
			}
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
					+ "Search Box  on Right side in BreadCrum.", 1, "EQ", report, 1);

			WebUtilityNew.accessWebUtilityNew().waitForPageToLoad();

			// Click on Register Smart Folder Button
			// WebElement webElement =
			// ElementParser.accessParser().processElementAsForm("SMARTFOLDERREGISTER")
			// .getElementObj();
			// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
			// "div", "RegisterBtn");

			report = WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BTN_RegisterAsSmartFolder"));
			this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on Register Smart Folder Button", 1,
					"EQ", report, 1);

			// Pop up will Appear
			// WebElement popElement =
			// SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			list.clear();
			for (String s : map.keySet()) {
				if (s.equalsIgnoreCase("Name:")) {
					// list =
					// ElementParser.accessParser().getListOfElements("input",
					// popElement);
					// for (WebElement element : list) {
					// if (null != element.getAttribute("data-dojo-attach-point")
					// &&
					// element.getAttribute("data-dojo-attach-point").equals("sfNameText"))
					// {
					// String a = map.get("Name:")[0];
					// WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("INPUT_SmartFolderName"));
					// Browser.getBrowserInstance().delay(4);
					// Actions actionObj = new Actions(driver);

					// actionObj.keyDown(Keys.CONTROL).sendKeys(Keys.chord("A")).keyUp(Keys.CONTROL).build().perform();
					WebElement el = SmartFolderOR.getElement("INPUT_SmartFolderName");
					el.sendKeys(Keys.chord(Keys.CONTROL, "a"));
					el.sendKeys(Keys.BACK_SPACE);
					// el.clear();

					// WebUtilityNew.accessWebUtilityNew().clearElementValue(el);
					// WebUtilityNew.accessWebUtilityNew().clearElementValue(el);
					// SmartFolderOR.getElement("INPUT_SmartFolderName").clear();
					TLM.accessTLM().addReport("Setting name of SF...", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("INPUT_SmartFolderName"), map.get("Name:")[0]), 1);

					// element.click();
					// element.clear();
					// String[] path = map.get("Name:");
					// element.sendKeys(path[0]);
					// break;
					// }
					// }
				}
				if (s.equalsIgnoreCase("Description:")) {
					// String[] path = map.get("Description:");
					//
					// WebUtility.accessWebUtility().editFormElementForLabel(popElement,
					// "Description:", "Textarea", path[0],
					// "Forward");

					TLM.accessTLM().addReport("Setting description of SF...", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().setElementText(
									SmartFolderOR.getElement("INPUT_SmartFolderDescription"),
									map.get("Description:")[0]),
							1);
				}

			}

			// Click on Checkbox Skip filter and settings options
			// list.clear();
			// list = ElementParser.accessParser().getListOfElements("label",
			// popElement);
			// for (WebElement element : list) {
			// if (element.getText().equals("Configure later")) {
			// element.click();
			// break;
			// }
			// }
			if (Browser.getBrowserInstance().isAPIStepMarkPresent(4))
				return;

			TLM.accessTLM().addReport("Clicking on configure later... ", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
					.clickElement(SmartFolderOR.getElement("CHECK_SmartFolderConfigureLater")), 1);
			// Click on register Button
			// popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
			// Click on register Button
			// WebUtility.accessWebUtility().selectPopupFormButton(popElement,
			// "input", "wizardsubmit");

			TLM.accessTLM().addReport("Clicking on continue button... ", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
					.clickElement(SmartFolderOR.getElement("BTN_SmartFolderConinue")), 1);

			// TODO: ADD Message or Pop up should remove after Clicking on register
			// Button
			// Issue Number is BTN-23920
		} else if (master.UI_REST == "REST") {
			String path = map.get("Path")[0];
			String name = map.get("Name:")[0];
			String description = "";
			if ( map.get("Description:")==null) {
				description = "Smart Folder Created VIA API";
			}
			else {
				description = map.get("Description:")[0];
			}
			
			RestApiCaller.accessRestApiCaller().registerSmartFolder(path, name, description , null);
		}

	}

	/**
	 * #########################################################################
	 * ##############################
	 * ###########################################
	 * ###########################################################
	 */

	/**
	 * This method is used to delete particular Smart Folder
	 */

	public void deleteSmartFolder(String[] smartfolderarray, int tab) {
		/**
		 * @Parameters String smartfolderpath[]={
		 *             "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
		 *             ,
		 *             "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\quar_3"
		 *             ,"ftp://btngui@192.168.4.116/BatonDump/WatchDump/watch_2"
		 *             };
		 *
		 * @Usage SmartFolder.accessSmartFolder().deleteSmartFolder(
		 *        smartfolderpath , 1);
		 */

		ArrayList<String> listsmart = new ArrayList<String>();
		for (String s : smartfolderarray) {

			if (s.startsWith("ftp://btngui@")) {
				listsmart.add(s);
			} else {
				if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
					s = s.replaceAll("/", "\\\\");
					listsmart.add(s);
				} else {
					listsmart.add(s);
					System.out.println("Code is running in Mac");
				}

			}
		}
		this.objBrowser.objTLM
				.addReport("ALB [SmartFolder::deleteSmartFolder] : Delete Smart Folder from Smart Folder page ..", tab);

		this.gotoSmartFolderPage();
		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// for (WebElement tableElem :
		// ElementParser.accessParser().getListOfElements("table", wb)) {
		for (String smartfolderlocation : listsmart) {
			// Table objTable = new Table(tableElem);
			// if (objTable.getElementRow(smartfolderlocation, null) != -1) {
			// objTable.getCellInstance(0, 0).click();
			// break;
			// }
			// }

			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(2);
			xpath = "//td[text()='" + smartfolderlocation + "']//preceding-sibling::td//input";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Click to select the checkbox", 1, "EQ", report, 1);
		}

		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteSmartFolderButton");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Delete button", 1, "EQ", report, 1);
		// WebUtility.accessWebUtility().selectPopupFormButton(wb,
		// "deleteSmartFolderButton");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "okButton");
	}

	/**
	 * #########################################################################
	 * ##############################
	 * ###########################################
	 * ###########################################################
	 */

	public void deleteSmartFolder() {
		/**
		 * @Usage SmartFolder.accessSmartFolder().deleteSmartFolder();
		 */

		smartfolderid = this.smartFolderID();
		System.out.println("The map conatin under the id   " + smartfolderid);

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::deleteSmartFolder] : Delete  ALL Smart Folder from Smart Folder page ..", 1);

		this.gotoSmartFolderPage();
		// Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		// // TODO: Validate it out in Master and work
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Drop Down button in header Section",
		// 1);
		// }
		// }
		//
		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// Clicking on checkbox back to Name so that all the smart folder can be
		// deleted
		// WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name",
		// "CheckBox", "ON", "Backward");

		xpath = "//th[text()='Name']//preceding-sibling::th//input";
		report = WebUtilityNew.accessWebUtilityNew()
				.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		this.objBrowser.objTLM.addReport("API : Smart Folder | Click to select the checkbox", 1, "EQ", report, 1);

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteSmartFolderButton");

		// WebUtility.accessWebUtility().selectPopupFormButton(wb, "button",
		// "deleteSmartFolderButton");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "input", "okButton");
		// Browser.getBrowserInstance().delay(2);

		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		// Adding a code to delete the smart Scan Records
		try {
			int a = 0;
			a = this.deleteScanRecord(smartfolderid);
			TLM.accessTLM().addReport(
					" [ SmartFolder | deleteSmartFolder ] :Scan Record of Deleted Smart Folder Has been deleted Successfully .. ",
					1, "EQ", a, 1);
			// TODO:Validation of Scan record deleted and validating it is
			// working fine
			Browser.getBrowserInstance().delay(5);
		} catch (Exception e) {

		}

	}

	/**
	 * 
	 * @param map
	 *            Takes in put testing
	 */
	public void registerSmartFolderWithSettings(TreeMap<String, TreeMap<String, String[]>> map) {

		/**
		 * TreeMap<String, TreeMap<String, String[]>> map= new TreeMap<String,
		 * TreeMap<String,String[]>>(); TreeMap<String, String[]> inneMap= new
		 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap1= new
		 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap2= new
		 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap3= new
		 * TreeMap<String,String[]>(); inneMap.put("Path", new
		 * String[]{"ftp://btngui@192.168.4.116/BatonDump/WatchDump/watch_2"});
		 * inneMap.put("Name:", new String[]{"Seetting Smart Folder"});
		 * inneMap.put("Description:", new String[]{
		 * "description of the smaret folder is first out"}); map.put(
		 * "Basic Information", inneMap); inneMap1.put("File Name:", new
		 * String[]{"matches regex","Pattern *.*"}); inneMap1.put(
		 * "QC with Test Plan:", new String[]{"LXF Test Plan"});
		 * inneMap1.put("Priority:", new String[]{"Immediate"});
		 * inneMap1.put("Profile", new String[]{}); inneMap1.put(
		 * "With priority:", new String[]{"Immediate"}); map.put(
		 * "Pre-QC Filters", inneMap1); inneMap2.put("Quarantine Operation:",
		 * new String[]{"Move file to",
		 * "ftp://btngui@192.168.4.116/BatonDump/WatchDump/play_2"
		 * ,"Resolution,Date,Warnings,Errors"}); inneMap2.put(
		 * "Playout Operation:", new String[]{"Move file to",
		 * "ftp://btngui@192.168.4.116/BatonDump/WatchDump/play_3","Errors"});
		 * map.put("Post-QC Filters", inneMap2);
		 * 
		 * @Usage SmartFolder.accessSmartFolder().
		 *        registerSmartFolderWithSettings (map);
		 */

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::deleteSmartFolder] : This API is used to register Smart folder With Settings ..", 1);

		/*
		 * Go to Explorer Page and Enter the path in Search box under BreadCrum
		 */

		Folders.accessFolders().gotoFoldersPage();
		
		
		String refreshPath = null;
		String temp = map.get("Basic Information").get("Path")[0];
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
			refreshPath = map.get("Basic Information").get("Path")[0].substring(0, temp.lastIndexOf("/"));
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
				refreshPath = map.get("Basic Information").get("Path")[0].substring(0, temp.lastIndexOf("\\"));
			}
		}
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(refreshPath);
		
		// Browser.getBrowserInstance().delay(5);

		/** According to 7.2 **/
		List<WebElement> list = new ArrayList<WebElement>();

		// for (WebElement web :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj()))
		// {
		// if (web.getAttribute("title") != null
		// && web.getAttribute("title").equalsIgnoreCase("Click to explore
		// registered locations")) {
		// web.click();
		// this.objBrowser.objTLM
		// .addReport("ALB [Folders::scheduleTask] : Clicked on explore
		// registered locations", 1);
		// break;
		// }
		// }
		TLM.accessTLM().addReport("Clicking on navigation bar", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BatonNavigationBar")), 1);
		// Browser.getBrowserInstance().delay(2);

		// for (WebElement web :
		// ElementParser.accessParser().getListOfElements("input",
		// ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj()))
		// {
		// if (web.getAttribute("class") != null &&
		// web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
		//// web.clear();
		// String[] path = map.get("Basic Information").get("Path");
		// web.sendKeys(path[0]);
		// web.sendKeys(Keys.ENTER);
		// this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The
		// File or Folder path is set in "
		// + "Search Box on Right side in BreadCrum.", 1);
		// break;
		// }
		//
		// }
		try {
			WebElement loc = FolderOR.getElement("INPUT_BatonNavigationBar");
			String[] path = map.get("Basic Information").get("Path");
			loc.sendKeys(path[0]);
			// loc.click();
			loc.sendKeys(Keys.ENTER);
			report = 1;
		} catch (Exception e) {

			report = 0;
		}
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
				+ "Search Box  on Right side in BreadCrum.", 1, "EQ", report, 1);
		// To open the folder in left pane
		// Browser.getBrowserInstance().delay(3);

		// Click on Register Smart Folder Button
		// WebElement webElement =
		// ElementParser.accessParser().processElementAsForm("FOLDER_BOTTOM_BUTTON")
		// .getElementObj();
		// for (WebElement registerButton :
		// ElementParser.accessParser().getListOfElements("div", webElement)) {
		// if (null != registerButton.getAttribute("data-dojo-attach-point")
		// &&
		// registerButton.getAttribute("data-dojo-attach-point").equals("RegisterBtn")
		// && registerButton.isDisplayed()) {
		// TLM.accessTLM().addReport(
		// " [ Smart Folder | Register Smart Folder ] : Clicking done on
		// Register Smart Folder Button for the Corressponding path ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(registerButton)
		// == 1 ? 1 : 0, 1);
		// break;
		// }
		// }
		report = WebUtilityNew.accessWebUtilityNew().clickElement(FolderOR.getElement("BTN_RegisterAsSmartFolder"));
		this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on Register Smart Folder Button", 1,
				"EQ", report, 1);

		// Pop up will Appear
		WebElement popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		list.clear();
		if (map.keySet().contains("Basic Information")) {

			for (String s : map.get("Basic Information").keySet()) {
				if (s.equalsIgnoreCase("Name:")) {
					// list =
					// ElementParser.accessParser().getListOfElements("input",
					// popElement);
					// for (WebElement element : list) {
					// if (null !=
					// element.getAttribute("data-dojo-attach-point")
					// &&
					// element.getAttribute("data-dojo-attach-point").equals("sfNameText"))
					// {
					// element.clear();
					// String[] path = map.get("Basic
					// Information").get("Name:");
					// element.sendKeys(path[0]);
					// break;
					// }
					// }
					// WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("INPUT_SmartFolderName"));
					Browser.getBrowserInstance().delay(2);
					WebUtilityNew.accessWebUtilityNew()
							.clearElementValue(SmartFolderOR.getElement("INPUT_SmartFolderName"));
					// SmartFolderOR.getElement("INPUT_SmartFolderName").clear();
					TLM.accessTLM().addReport("Setting name of SF...", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().setElementText(
									SmartFolderOR.getElement("INPUT_SmartFolderName"),
									map.get("Basic Information").get("Name:")[0]),
							1);
				}
				if (s.equalsIgnoreCase("Description:")) {
					String[] path = map.get("Basic Information").get("Description:");
					// WebUtility.accessWebUtility().editFormElementForLabel(popElement,
					// "Description:", "Textarea",
					// path[0], "Forward");

					TLM.accessTLM()
							.addReport("Setting description of SF...", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
									.setElementText(SmartFolderOR.getElement("INPUT_SmartFolderDescription"), path[0]),
									1);
				}
			}

		}

		// Continue When basic Information is Done with it
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Click on Continue Button
		WebUtility.accessWebUtility().selectPopupFormButton(popElement, "wizardnext");
		// Now for Pre QC filter
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if (map.keySet().contains("Pre-QC Filters")) {
			for (String s : map.get("Pre-QC Filters").keySet()) {
				if (s.equalsIgnoreCase("File Name:")) {
					String[] path = map.get("Pre-QC Filters").get("File Name:");
					WebUtility.accessWebUtility().editFormElementForLabel(popElement, s, "Combo", path[0], "Forward");
					list.clear();
					list = ElementParser.accessParser().getListOfElements("input", popElement);
					for (WebElement element : list) {
						if (null != element.getAttribute("data-dojo-attach-point")
								&& element.getAttribute("data-dojo-attach-point").equals("preqcfilename")) {
							element.clear();
							element.sendKeys(path[1]);
							break;
						}
					}
				}
				// Adding the case for the Profile also
				if (s.equalsIgnoreCase("Profile")) {
					for (WebElement labelprofile : ElementParser.accessParser().getListOfElements("label",
							popElement)) {
						if (null != labelprofile.getAttribute("for")
								&& labelprofile.getAttribute("for").equals("profileaction")) {
							TLM.accessTLM().addReport(
									" [ Smart Folder | Register Smart Folder  ] : Clicking done on the profile button  ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(labelprofile) == 1 ? 1 : 0, 1);
							break;
						}
					}

				}

				if (s.equalsIgnoreCase("QC with Test Plan:")) {
					String[] path = map.get("Pre-QC Filters").get("QC with Test Plan:");
					WebUtility.accessWebUtility().selectPopupFormButton(popElement, "input", "browseBtn");
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
					if (objBrowser.isAPIStepMarkPresent(20)) {
						return;
					}
					String version = path[0];
					String[] testplanname = version.split(":");
					if (testplanname.length == 2) {
						SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(webelementpop, testplanname[0],
								testplanname[1]);
					} else {
						SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(webelementpop, testplanname[0]);
					}
					webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");

					WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "ok");
					// WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,
					// "input", "ok");
					popElement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				}
				if (s.equalsIgnoreCase("Priority:")) {
					String[] path = map.get("Pre-QC Filters").get("Priority:");
					WebUtility.accessWebUtility().editFormElementForLabel(popElement, s, "Combo", path[0], "Forward");
				}
				// As in the case of profile it will be "With priority:" So
				// added this code in it
				if (s.equalsIgnoreCase("With priority:")) {
					String[] path = map.get("Pre-QC Filters").get("With priority:");
					WebUtility.accessWebUtility().editFormElementForLabel(popElement, s, "Combo", path[0], "Forward");
				}
			}
		}
		// Click on Continue Button
		WebUtility.accessWebUtility().selectPopupFormButton(popElement, "wizardnext");
		// Now Post-QC Filters
		// popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		this.uncheckLabelinBasicMode(popElement);
		if (map.keySet().contains("Post-QC Filters")) {
			// this.uncheckLabelinBasicMode(popElement);
			// popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();

			popElement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for (String s : map.get("Post-QC Filters").keySet()) {
				if (s.equalsIgnoreCase("Quarantine Operation:")) {

					WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SAVEQUARANTINE"));

					// for (WebElement e :
					// ElementParser.accessParser().getListOfElements("label",
					// popElement)) {
					// if (null != e.getAttribute("for") &&
					// e.getAttribute("for").equals("savequarantine")) {
					// e.click();
					// break;
					// }
					// }

					String[] path = map.get("Post-QC Filters").get("Quarantine Operation:");
					WebUtility.accessWebUtility().editFormElementForLabel(popElement, s, "Combo", path[0], "Forward");
					list.clear();
					list = ElementParser.accessParser().getListOfElements("input", popElement);
					for (WebElement element : list) {
						if (null != element.getAttribute("data-dojo-attach-point")
								&& element.getAttribute("data-dojo-attach-point").equals("inputBox")) {
							element.clear();
							element.sendKeys(path[1]);
							break;
						}
					}
					if (path.length == 3) {
						list.clear();
						list = ElementParser.accessParser().getListOfElements("input", popElement);
						for (WebElement element : list) {
							if (null != element.getAttribute("value")
									&& element.getAttribute("value").equals("Choose")) {
								element.click();
								SmartFolder.accessSmartFolder().fileConvention(path[2]);
								popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
								break;
							}
						}
					}
				}
				int flag = 0;
				if (s.equalsIgnoreCase("Playout Operation:")) {

					for (WebElement e : ElementParser.accessParser().getListOfElements("label", popElement)) {
						if (null != e.getAttribute("for") && e.getAttribute("for").equals("saveplayout")) {
							e.click();
							break;
						}
					}
					String[] path = map.get("Post-QC Filters").get("Playout Operation:");
					WebUtility.accessWebUtility().editFormElementForLabel(popElement, s, "Combo", path[0], "Forward");
					list.clear();
					list = ElementParser.accessParser().getListOfElements("ALL", popElement);
					for (WebElement element : list) {
						if (element.getText().trim().equals("Playout Operation:")) {
							flag = 1;
						}
						if (null != element.getAttribute("data-dojo-attach-point")
								&& element.getAttribute("data-dojo-attach-point").equals("inputBox") && flag == 1) {
							element.clear();
							element.sendKeys(path[1]);
						}
					}
					if (path.length == 3) {
						flag = 0;
						list.clear();
						list = ElementParser.accessParser().getListOfElements("ALL", popElement);
						for (WebElement element : list) {
							if (element.getText().trim().equals("Playout Operation:")) {
								flag = 1;
							}
							if (null != element.getAttribute("value") && element.getAttribute("value").equals("Choose")
									&& flag == 1) {
								element.click();
								SmartFolder.accessSmartFolder().fileConvention(path[2]);
								popElement = SuiteUtility.accessSuiteUtility().getBatonPopup();
								break;
							}
						}
					}
				}
			}
		}
		// Click on Continue Button
		popElement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(popElement, "wizardsubmit");
	}

	/**
	 * This code is to remove the label checkbox so that proper functionality
	 * can be work on it for QUartine and Play out folder while registering the
	 * Smart Folder with setting n the Basic Mode
	 */
	public void uncheckLabelinBasicMode(WebElement element) {

		// Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//label[@for='savequarantine']")).click();

		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SAVEQUARANTINE"));

		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SAVEPLAYOUT"));

		// Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//label[@for='saveplayout']")).click();
		// for (WebElement e :
		// ElementParser.accessParser().getListOfElements("label", element)) {
		// if (null != e.getAttribute("for") &&
		// e.getAttribute("for").equals("savequarantine")) {
		// e.click();
		// }
		// if (null != e.getAttribute("for") &&
		// e.getAttribute("for").equals("saveplayout")) {
		// e.click();
		// }
		// }
	}

	public static SmartFolder accessSmartFolder() {
		if (objSmartFolder == null) {
			synchronized (SmartFolder.class) {
				if (objSmartFolder == null) {
					objSmartFolder = new SmartFolder();
				}
			}
		}
		return objSmartFolder;
	}

	/**
	 * This Internal method call for Smart folder Settings
	 */
	public void fileConvention(String fileconvention) {
		WebElement popupElement = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create naming convention");
		List<WebElement> list = new ArrayList<WebElement>();
		// list = ElementParser.accessParser().getListOfElements("input",
		// popupElement);
		// for (WebElement element : list) {
		// if (null != element.getAttribute("name") &&
		// element.getAttribute("name").equals("convention")) {
		// element.clear();
		// break;
		// }
		// }

		WebUtilityNew.accessWebUtilityNew().clearElementValue(SmartFolderOR.getDisplayedElement("COVENTIONTEXTFIELD"));
		TLM.accessTLM().addReport(" [ SmartFolder | fileConventionforSetiiong ] Setting text in Convention", 1, "EQ",
				report, 1);
		// list.clear();
		list = ElementParser.accessParser().getListOfElements("a", popupElement);
		// list = popupElement.findElements(By.tagName("a"));
		List<String> items = Arrays.asList(fileconvention.split(","));
		for (String s : items) {
			for (WebElement e : list) {
				if (e.getText().equals(s)) {
					e.click();
					this.objBrowser.objTLM.addReport(
							"ALB [registerSmartFolderWithReports::fileConvention] : This API is used to put value in Extension of the file name in Quartanie or Playout .."
									+ e.getText(),
							1);
					break;
				}

			}
		}

		report = WebUtility.accessWebUtility().selectPopupFormButton(popupElement, "OK");
		this.objBrowser.objTLM.addReport("ALB [registerSmartFolderWithReports::fileConvention] : Clicking on OK Button",
				1, "EQ", report, 1);
		// list = ElementParser.accessParser().getListOfElements("input",
		// popupElement);
		// for (WebElement el : list) {
		// if (null != el.getAttribute("value") &&
		// el.getAttribute("value").equals("OK")) {
		// el.click();
		// this.objBrowser.objTLM
		// .addReport("ALB [registerSmartFolderWithReports::fileConvention] :
		// Clicking on OK Button", 1);
		// return;
		// }
		// }

	}

	/**
	 * #########################################################################
	 * ##################### This Api is used to resume watching of Registered
	 * Smart Folder
	 * #############################################################
	 * ################################
	 * 
	 * @param list
	 * @param fileStatus
	 */
	public void smartFolderResumeWatching(ArrayList<String> list, String fileStatus) {

		/**
		 * SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
		 * "Pick up new files only");
		 * SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
		 * "Pick up files which have been added in meantime");
		 */
		
		ArrayList<String> List = new ArrayList<String>();
		List.addAll(list);
		System.out.println("The value under the List is   " + List);
		list.clear();
		for (String s : List) {

			if (s.startsWith("ftp://btngui@")) {
				list.add(s);
			} else {
				if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
					s = s.replaceAll("/", "\\\\");
					list.add(s);
				} else {
					list.add(s);
					System.out.println("Code is running in Mac");
				}

			}
		}
		if (master.UI_REST == "UI") {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::smartFolderResumeWatching] : This API is used to Resume Watching of Smart Folder ..",
				1);
		// this.gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("Smart Folders");
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));

		// Click on the list of checkboxes corresponding to each smart folder

		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// for (WebElement tableElem :
		// ElementParser.accessParser().getListOfElements("table", wb)) {
		for (String smartfolderlocation : list) {
			// Table objTable = new Table(tableElem);
			// if (objTable.getElementRow(smartfolderlocation, null) != -1) {
			// objTable.getCellInstance(0, 0).click();
			//
			// break;
			// }
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(1);
			xpath = "//td[text()='" + smartfolderlocation + "']//preceding-sibling::td//input";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Click to select the checkbox", 1, "EQ", report, 1);

		}
		// elementparser =
		// ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE");
		// wb = elementparser.getElementObj();
		// for (WebElement buttonelem :
		// ElementParser.accessParser().getListOfElements("button", wb)) {
		// if (buttonelem.getAttribute("name") != null &&
		// buttonelem.getAttribute("name").equals("resume")) {
		// WebUtility.accessWebUtility().clickElement(buttonelem);
		// break;
		// }
		// }
		// report =
		// WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("RESUMEWATCHING"));
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Resume Watching");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Resume watching button", 1, "EQ", report, 1);

		// WebElement webelementpop =
		// SuiteUtility.accessSuiteUtility().getBatonPopup();
		// List<WebElement> list1 =
		// ElementParser.accessParser().getListOfElements("label",
		// webelementpop);

		if (fileStatus.trim().equalsIgnoreCase("Pick up files which have been added in meantime")) {
			// for (WebElement element : list1) {
			// if (element.getAttribute("for") != null &&
			// element.getAttribute("for").equals("verifyExisting")) {
			// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done
			// on the " + fileStatus + " .. ", 1,
			// "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ?
			// 1 : 0, 1);
			// break;
			// }
			// }
			report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("VERIFY_EXISTING_FILE"));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Verify existing file radio button", 1,
					"EQ", report, 1);
		}

		else {
			// for (WebElement element : list1) {
			// if (element.getAttribute("for") != null &&
			// element.getAttribute("for").equals("verifyNew")) {
			// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done
			// on the " + fileStatus + " .. ", 1,
			// "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ?
			// 1 : 0, 1);
			// break;
			// }
			// }
			report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("VERIFY_NEW_FILE"));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Verify NEW file radi button", 1, "EQ",
					report, 1);
		}

		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("RESUME_BUTTON_ONPOPUP"));
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on resume button on resume watching pop up", 1,
				"EQ", report, 1);

		Browser.getBrowserInstance().delay(3);
		}
		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM.addReport("API : Smart Folder | Going to Resume Watching Smart Folder Using " + master.UI_REST, 1);
//			method to return list of Smart Folders IDs
			org.json.JSONArray sfIds = RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			RestApiCaller.accessRestApiCaller().resumeWatchingSmartFolder(sfIds, fileStatus);
			
			
		}
	}

	/**
	 * #########################################################################
	 * ##################### This Api is used to Suspend watching of Registered
	 * Smart Folder
	 * #############################################################
	 * ################################
	 * 
	 * @param list
	 * @param fileStatus
	 */
	public void smartFolderSuspendWatching(ArrayList<String> list) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::smartFolderSuspendWatching] : This API is used to Suspend Watching of Smart Folder ..",
				1);
		// this.gotoSmartFolderPage();
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));

		ArrayList<String> pathchangelist = new ArrayList<String>();
		for (String s : list) {
			if (s.startsWith("ftp://btngui@")) {
				pathchangelist.add(s);
			} else {
				if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
					s = s.replaceAll("/", "\\\\");
					pathchangelist.add(s);
				} else {
					pathchangelist.add(s);
					System.out.println("Code is running in Mac");
				}

			}
		}
		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// for (WebElement tableElem :
		// ElementParser.accessParser().getListOfElements("table", wb)) {
		for (String smartfolderlocation : pathchangelist) {
			// Table objTable = new Table(tableElem);
			// if (objTable.getElementRow(smartfolderlocation, null) != -1) {
			// objTable.getCellInstance(0, 0).click();
			// break;

			xpath = "//td[text()='" + smartfolderlocation + "']//preceding-sibling::td//input";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Click to select the checkbox", 1, "EQ", report, 1);

		}
		// }
		// }

		// elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// wb = elementparser.getElementObj();
		// for (WebElement buttonelem :
		// ElementParser.accessParser().getListOfElements("button", wb)) {
		// if (buttonelem.getAttribute("name") != null &&
		// buttonelem.getAttribute("name").equals("suspend")) {
		// WebUtility.accessWebUtility().clickElement(buttonelem);
		// break;
		// }
		// }

		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Suspend Watching");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Suspend watching button", 1, "EQ", report, 1);

	}

	/**
	 * #########################################################################
	 * ########################################### Save Reports In Basic Mode
	 * This Api is used to save the smart folder with Reports in Basic mode It
	 * first create a Smart Folder without Setting and Then Edit it in Basic
	 * mode
	 * #####################################################################
	 * ##################################################
	 */

	/**
	 * TreeMap<String, TreeMap<String, String[]>> outermap=new TreeMap<String,
	 * TreeMap<String, String[]>>(); TreeMap<String, String[]> map= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap1= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap2= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap3= new
	 * TreeMap<String, String[]>(); map.put("Path",new String[]{
	 * "\\\\Waterfowl\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_4"
	 * }); map.put("Name:",new String[]{ "FirstSmartFolderAutomation"});
	 * map.put("Description:", new String[]{"Inteera Systems First Smart Folder"
	 * }); outermap.put("Basic Information", map); inneMap1.put("File Name:",
	 * new String[]{"matches regex","Pattern *.*"}); inneMap1.put(
	 * "QC with Test Plan:", new String[]{"LXF Test Plan"});
	 * inneMap1.put("Priority:", new String[]{"Immediate"}); outermap.put(
	 * "Pre-QC Filters", inneMap1); inneMap2.put("Quarantine Operation:", new
	 * String[]{"Move file to",
	 * "\\\\Waterfowl\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"Resolution,Date,Warnings,Errors"}); inneMap2.put("Playout Operation:",
	 * new String[]{"Move file to",
	 * "\\\\Waterfowl\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_1"
	 * ,"Errors"}); inneMap3.put("Formats :", new
	 * String[]{"PDF","XML","XLS","BVR"}); inneMap3.put("Using Template", new
	 * String[]{"Detailed Report"}); inneMap3.put("With Criteria", new String[]{
	 * "File has errors"}); inneMap3.put("Location :", new String[]{"ON",
	 * "\\\\Waterfowl\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\quar_4"
	 * });
	 * 
	 * 
	 * outermap.put("Save Report:",inneMap3); outermap.put("Post-QC Filters",
	 * inneMap2); System.out.println("The Outermap is    "+outermap);
	 * 
	 * registerSmartFolderWithReports(outermap);
	 * 
	 * @param map
	 */

	/*
	 * First Key is Basic Information
	 */
	public void registerSmartFolderWithReports(TreeMap<String, TreeMap<String, String[]>> map) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::registerSmartFolderWithReports] : This API is used to register Smart folder With reports ..",
				1);
		this.smartfolderregister(map);

		// This API mark is used in Test Case SF_B_020- Shared
		if (objBrowser.isAPIStepMarkPresent(020)) {
			return;
		}
		// WebElement webElement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
		// "saveBasicFiltersButton");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveBasicFiltersButton");
	}

	/**
	 * This is Internal method for Registering Smart folder with Reports and
	 * with Alerts
	 */

	public void smartfolderregister(TreeMap<String, TreeMap<String, String[]>> map) {
		this.registerSmartFolder(map.get("Basic Information"));
		// Go to Smart Folder
		this.gotoSmartFolderPage();
		// Click on Hyperlink of Smart Folder code
		String[] href = map.get("Basic Information").get("Path");
		this.openSmartFolder(href[0]);
		// Browser.getBrowserInstance().delay(7);

		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		// WebElement webElement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editBasicFiltersButton");

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("button", webElement))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("editBasicFiltersButton"))
		// {
		// System.out.println("The element present or not " +
		// element.isDisplayed());
		//
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the " +
		// element.getText().trim() + " .. ", 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
		// Browser.getBrowserInstance().delay(2);
		// break;
		//
		// }
		// }
		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
		// "editBasicFiltersButton");
		// Browser.getBrowserInstance().delay(5);
		WebElement webElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		List<WebElement> list = new ArrayList<WebElement>();
		if (map.keySet().contains("Pre-QC Filters")) {
			for (String s : map.get("Pre-QC Filters").keySet()) {
				if (s.equalsIgnoreCase("File Name:")) {
					String[] path = map.get("Pre-QC Filters").get("File Name:");
					// WebUtility.accessWebUtility().editFormElementForLabel(webElement,
					// s, "Combo", path[0], "Forward");

					xpath = "//select[@data-dojo-attach-point='editpreqccriteria']//option[text()='" + path[0] + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport("API : Smart Folder |Selecting value from PREQC Combo Box", 1,
							"EQ", report, 1);

					// list.clear();

					// list =
					// ElementParser.accessParser().getListOfElements("input",
					// webElement);

					xpath = "//input[@data-dojo-attach-point='editpreqcfilename']";
					report = WebUtilityNew.accessWebUtilityNew().setElementText(driver.findElement(By.xpath(xpath)),
							path[1]);
					this.objBrowser.objTLM.addReport("API : Smart Folder |Setting Value in File Name", 1, "EQ", report,
							1);
					// for (WebElement element : list) {
					// if (null !=
					// element.getAttribute("data-dojo-attach-point")
					// &&
					// element.getAttribute("data-dojo-attach-point").equals("editpreqcfilename"))
					// {
					// element.clear();
					// element.sendKeys(path[1]);
					// this.objBrowser.objTLM.addReport(
					// "ALB [registerSmartFolderWithReports::Pre-QC Filters] :
					// This API is used to put value in File name ..",
					// 1);
					// break;
					// }
					// }
				}
				if (s.equalsIgnoreCase("QC with Test Plan:")) {
					String[] path = map.get("Pre-QC Filters").get("QC with Test Plan:");
					// WebUtility.accessWebUtility().editFormElementForLabel(webElement,
					// s, "Combo",path[0], "Forward");

					xpath = "//input[@data-dojo-attach-point='browseBtn']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport(
							"API : Smart Folder |Clicking on Browse Buton to open test plan pop up ", 1, "EQ", report,
							1);

					// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
					// "input", "browseBtn");
					if (Browser.getBrowserInstance().isAPIStepMarkPresent(1)) {
						return;

					}
					// Choose Test Plan
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Choose Test Plan");
					String version = path[0];
					String[] testplanname = version.split(":");
					if (testplanname.length == 2) {
						SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(webelementpop, testplanname[0],
								testplanname[1]);
					} else {
						SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(webelementpop, testplanname[0]);
					}
					webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Choose Test Plan");
					WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "ok");
				}
				if (s.equalsIgnoreCase("Priority:")) {
					String[] path = map.get("Pre-QC Filters").get("Priority:");
					WebUtility.accessWebUtility().editFormElementForLabel(webElement, "With priority:", "Combo",
							path[0], "Forward");
				}
			}
		}
		if (map.keySet().contains("Post-QC Filters")) {
			for (String s : map.get("Post-QC Filters").keySet()) {
				if (s.equalsIgnoreCase("Quarantine Operation:")) {
					// webElement =
					// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
					this.clickonLabel("Quarantine Operation:");
					String[] path = map.get("Post-QC Filters").get("Quarantine Operation:");

					// WebUtility.accessWebUtility().editFormElementForLabel(webElement,
					// s, "Combo", path[0], "Forward");

					xpath = "//select[@data-dojo-attach-point='copyOrMove']//option[text()='" + path[0] + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport("API : Smart Folder |Selecting value from Qurantine Combo Box", 1,
							"EQ", report, 1);

					list.clear();
					int flag1 = 0;
					// list =
					// ElementParser.accessParser().getListOfElements("ALL",
					// webElement);
					// for (WebElement element : list) {
					// if (element.getText().trim().equals("Quarantine
					// Operation:")) {
					// flag1 = 1;
					// }
					// if (null !=
					// element.getAttribute("data-dojo-attach-point")
					// &&
					// element.getAttribute("data-dojo-attach-point").equals("inputBox")
					// && flag1 == 1) {
					// element.clear();
					// element.sendKeys(path[1]);
					// this.objBrowser.objTLM.addReport(
					// "ALB [registerSmartFolderWithReports::Quarantine
					// Operation:] : This API is used to put value in Quaratine
					// Location ..",
					// 1);
					// break;
					// }
					// }

					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("QURANTINEIPNUTBOX"), path[1]);
					this.objBrowser.objTLM.addReport(
							"API : Smart Folder |Cicking on the combo box for qurantine operation", 1, "EQ", report, 1);

					if (path.length == 3) {
						// Adding the code to check wheter the logic worsk
						// TODO: Testing
						if (path[2].equals("ON")) {
							// list.clear();
							// webElement =
							// ElementParser.accessParser().processElementAsForm("CENTER_FORM")
							// .getElementObj();
							// list =
							// ElementParser.accessParser().getListOfElements("label",
							// webElement);
							// for (WebElement element : list) {
							// if (element.getText().equals("Include files with
							// warning(s)")) {
							// element.click();
							// break;
							// }
							// }

							xpath = "//label[text()='Include files with warning(s)']";
							report = WebUtilityNew.accessWebUtilityNew()
									.clickElement(driver.findElement(By.xpath(xpath)));
							this.objBrowser.objTLM.addReport(
									"API : Smart Folder |Clicking on the check box of including warning", 1, "EQ",
									report, 1);

						} else {
							// list.clear();
							// webElement =
							// ElementParser.accessParser().processElementAsForm("CENTER_FORM")
							// .getElementObj();
							// list =
							// ElementParser.accessParser().getListOfElements("ALL",
							// webElement);
							// flag1 = 0;
							// for (WebElement element : list) {
							// if (element.getText().trim().equals("Quarantine
							// Operation:")) {
							// flag1 = 1;
							// }
							// if (null != element.getAttribute("value")
							// && element.getAttribute("value").equals("Choose")
							// && flag1 == 1) {
							// element.click();
							// this.fileConvention(path[2]);
							// break;
							// }
							// }

							WebUtilityNew.accessWebUtilityNew()
									.clickElement(SmartFolderOR.getElement("QURANTINECHOOSE"));
							this.objBrowser.objTLM.addReport("API : Smart Folder | Clicking on the choose button", 1,
									"EQ", report, 1);
							this.fileConvention(path[2]);
						}
					}

					if (path.length == 4) {
						// list.clear();
						// webElement =
						// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
						// list =
						// ElementParser.accessParser().getListOfElements("label",
						// webElement);
						// for (WebElement element : list) {
						// if (element.getText().equals("Include files with
						// warning(s)")) {
						// element.click();
						// break;
						// }
						// }

						xpath = "//label[text()='Include files with warning(s)']";
						report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
						this.objBrowser.objTLM.addReport(
								"API : Smart Folder |Clicking on the check box of including warning", 1, "EQ", report,
								1);

						// list.clear();
						// webElement =
						// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
						// list =
						// ElementParser.accessParser().getListOfElements("ALL",
						// webElement);
						// flag1 = 0;
						// for (WebElement element : list) {
						// if (element.getText().trim().equals("Quarantine
						// Operation:")) {
						// flag1 = 1;
						// }
						// if (null != element.getAttribute("value") &&
						// element.getAttribute("value").equals("Choose")
						// && flag1 == 1) {
						// element.click();
						// this.fileConvention(path[3]);
						// break;
						// }
						// }

						WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("QURANTINECHOOSE"));
						this.objBrowser.objTLM.addReport("API : Smart Folder | Clicking on the choose button", 1, "EQ",
								report, 1);
						this.fileConvention(path[3]);
					}

				}
				int flag = 0;
				if (s.equalsIgnoreCase("Playout Operation:")) {
					this.clickonLabel("Playout Operation:");
					String[] path = map.get("Post-QC Filters").get("Playout Operation:");

					// WebUtility.accessWebUtility().editFormElementForLabel(webElement,
					// s, "Combo", path[0], "Forward");
					xpath = "//div[@data-dojo-attach-point='editpostqcplayout']//select[@data-dojo-attach-point='copyOrMove']//option[text()='"
							+ path[0] + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport("API : Smart Folder |Selecting value from PLAYOUT Combo Box", 1,
							"EQ", report, 1);

					// list.clear();
					// list =
					// ElementParser.accessParser().getListOfElements("ALL",
					// webElement);
					// for (WebElement element : list) {
					// if (element.getText().trim().equals("Playout
					// Operation:")) {
					// flag = 1;
					// }
					// if (null !=
					// element.getAttribute("data-dojo-attach-point")
					// &&
					// element.getAttribute("data-dojo-attach-point").equals("inputBox")
					// && flag == 1) {
					// element.clear();
					// element.sendKeys(path[1]);
					// this.objBrowser.objTLM.addReport(
					// "ALB [registerSmartFolderWithReports::Quarantine
					// Operation:] : This API is used to put value in Playout
					// Location ..",
					// 1);
					// break;
					// }
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("PLAYOUTIPNUTBOX"), path[1]);
					this.objBrowser.objTLM.addReport(
							"API : Smart Folder |Cicking on the combo box for playout operation", 1, "EQ", report, 1);
					if (path.length == 3) {

						if (path[2].equals("ON")) {
							// flag = 0;
							// list.clear();
							// list =
							// ElementParser.accessParser().getListOfElements("label",
							// webElement);
							// for (WebElement element : list) {
							// System.out.println("The Text in the elwement is "
							// + element.getAttribute("for"));
							// if (null != element.getAttribute("for")
							// &&
							// element.getAttribute("for").equals("warningasplayout"))
							// {
							// element.click();
							// // this.fileConvention(path[2]);
							// break;
							// }
							// }

							xpath = "//label[@for='warningasplayout']";
							report = WebUtilityNew.accessWebUtilityNew()
									.clickElement(driver.findElement(By.xpath(xpath)));
							this.objBrowser.objTLM.addReport(
									"API : Smart Folder |Clicking on the check box of including warning of playout operation",
									1, "EQ", report, 1);
							// this.fileConvention(path[2]);
						}

						else {
							// flag = 0;
							// list.clear();
							// list =
							// ElementParser.accessParser().getListOfElements("ALL",
							// webElement);
							// for (WebElement element : list) {
							// if (element.getText().trim().equals("Playout
							// Operation:")) {
							// flag = 1;
							// }
							// if (null != element.getAttribute("value")
							// && element.getAttribute("value").equals("Choose")
							// && flag == 1) {
							// element.click();
							// this.fileConvention(path[2]);
							// break;
							// }
							// }

							WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PLAYOUTCHOOSE"));
							this.objBrowser.objTLM.addReport("API : Smart Folder | Clicking on the choose button", 1,
									"EQ", report, 1);
							this.fileConvention(path[2]);
						}
					}

					if (path.length == 4) {
						// TODO:Testing for this code
						// flag = 0;
						// list.clear();
						// list =
						// ElementParser.accessParser().getListOfElements("ALL",
						// webElement);
						// for (WebElement element : list) {
						// if (element.getText().trim().equals("Playout
						// Operation:")) {
						// flag = 1;
						// continue;
						// }
						// if (element.getText().trim().equals("Include files
						// with warning(s)") && flag == 1) {
						// element.click();
						// // this.fileConvention(path[2]);
						// break;
						// }
						// }

						xpath = "//label[@for='warningasplayout']";
						report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
						this.objBrowser.objTLM.addReport(
								"API : Smart Folder |Clicking on the check box of including warning of playout operation",
								1, "EQ", report, 1);
						this.fileConvention(path[2]);

						// flag = 0;
						// list.clear();
						// list =
						// ElementParser.accessParser().getListOfElements("ALL",
						// webElement);
						// for (WebElement element : list) {
						// if (element.getText().trim().equals("Playout
						// Operation:")) {
						// flag = 1;
						// }
						// if (null != element.getAttribute("value") &&
						// element.getAttribute("value").equals("Choose")
						// && flag == 1) {
						// element.click();
						// this.fileConvention(path[2]);
						// break;
						// }
						// }

						WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PLAYOUTCHOOSE"));
						this.objBrowser.objTLM.addReport("API : Smart Folder | Clicking on the choose button", 1, "EQ",
								report, 1);
						this.fileConvention(path[2]);

					}

				}
			}

		}
		if (map.keySet().contains("Save Report:")) {
			this.clickonLabel("Save Report:");
			for (String keys : map.get("Save Report:").keySet()) {
				if (keys.equalsIgnoreCase("Formats :")) {
					for (String report : map.get("Save Report:").get("Formats :")) {
						this.clickonLabel(report);
					}
				}
				if (keys.equalsIgnoreCase("Using Template")) {
					String[] path = map.get("Save Report:").get("Using Template");

					xpath = "//td[@data-dojo-attach-point='editpostqcreport']//select[@data-dojo-attach-point='reporttemplate']//option[text()='"
							+ path[0] + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport("API : Smart Folder |Selecting value from Save Report  Combo Box",
							1, "EQ", report, 1);
					// WebUtility.accessWebUtility().editFormElementForLabel(webElement,
					// "Using Template", "Combo",path[0], "Forward");
				}
				if (keys.equalsIgnoreCase("With Criteria")) {
					String[] path = map.get("Save Report:").get("With Criteria");

					xpath = "//td[@data-dojo-attach-point='editpostqcreport']//select[@data-dojo-attach-point='reportcriteria']//option[text()='"
							+ path[0] + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					this.objBrowser.objTLM.addReport(
							"API : Smart Folder |Selecting value from With Criteria  Combo Box", 1, "EQ", report, 1);

					WebUtility.accessWebUtility().editFormElementForLabel(webElement, "With Criteria", "Combo", path[0],
							"Forward");
				}
				// In case of location only need to specify when user is giving
				// custom Location only
				if (keys.equalsIgnoreCase("Location :")) {
					String[] path = map.get("Save Report:").get("Location :");
					WebUtility.accessWebUtility().editFormElementForLabel(webElement, "Custom", "RadioButton", path[0],
							"Backward");
					Browser.getBrowserInstance().delay(1);
					// webElement =
					// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
					// list.clear();
					// list =
					// ElementParser.accessParser().getListOfElements("input",
					// webElement);
					// int flag = 0;
					// for (WebElement element : list) {
					// //
					// if(null!=element.getAttribute("data-dojo-attach-point")
					// // &&
					// //
					// element.getAttribute("data-dojo-attach-point").equals("customreportlocation")){
					// // flag=1;
					// // }
					// if (null != element.getAttribute("placeholder")
					// && element.getAttribute("placeholder").equals("Add custom
					// location for report.")) {
					// element.clear();
					// element.sendKeys(path[1]);
					// this.objBrowser.objTLM.addReport(
					// "ALB [registerSmartFolderWithReports::Quarantine
					// Operation:] : This API is used to put value in Location
					// value in save Report when user choose Custom Location..",
					// 1);
					// break;
					// }
					// }

					xpath = "//div[@class='customlocationbox']//input[@placeholder='Add custom location for report.']";
					report = WebUtilityNew.accessWebUtilityNew().setElementText(driver.findElement(By.xpath(xpath)),
							path[1]);
					this.objBrowser.objTLM.addReport("API : Smart Folder |Selecting value from Save Report  Combo Box",
							1, "EQ", report, 1);

				}
			}
		}

	}

	public void clickonLabel(String labelName) {

		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("label",
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		// {
		// if (elem.getText().trim().equals(labelName)) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on label of " +
		// elem.getText() + " Smart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 :
		// 0, 1);
		// return;
		// }
		// }
		String xpath = "//label[normalize-space(text())='" + labelName + "']";
		report = WebUtility.accessWebUtility().clickElement(driver.findElement(By.xpath(xpath)));

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on label of " + labelName + " Smart folder",
				1, "EQ", report, 1);
	}

	public void openSmartFolder(String folderName) {
		if (folderName.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				folderName = folderName.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + folderName);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		String xpath = "//td[text()='" + folderName + "']//preceding-sibling::td//a";
		try {
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Click to open Smart Folder", 1, "EQ", report, 1);
		} catch (Exception e) {
			xpath = "//td[text()='" + folderName.toLowerCase() + "']//preceding-sibling::td//a";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
			this.objBrowser.objTLM.addReport("API : Smart Folder | Click to open Smart Folder", 1, "EQ", report, 1);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("class")
		// && element.getAttribute("class").equals("userMenuArrow") &&
		// element.isDisplayed()) {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Drop Down button in header Section",
		// 1);
		// break;
		// }
		// }
		// int fileName = -1;
		// int pathName = -1;
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("table",
		// ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj()))
		// {
		// Table objTable = new Table(elem);
		// fileName = objTable.getColIdxOfHeader("Name");
		// pathName = objTable.getColIdxOfHeader("Folder Path");
		// if (fileName > 0 && pathName > 0)
		// break;
		// }
		// List<WebElement> l = new ArrayList<WebElement>();
		// l = ElementParser.accessParser().getListOfElements("table",
		// ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		// l.remove(0);
		// for (WebElement elem : l) {
		// Table objTable = new Table(elem);
		// if (objTable.getTextOfCell(0, pathName).equalsIgnoreCase(folderName))
		// {
		// for (WebElement ele : objTable.getElementObjListOfCell(0, fileName))
		// {
		// if (ele.getTagName().equals("a")) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on Hyper link of " +
		// ele.getText()
		// + " Smart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 :
		// 0, 1);
		// return;
		// }
		// }
		//
		// }
		//
		// }

	}

	/**
	 * #########################################################################
	 * ################################################################### map
	 * till Report map1 for Alerts /**
	 * 
	 * TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String,
	 * TreeMap<String, String[]>>(); TreeMap<String, String[]> inneMap1= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap2= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap3= new
	 * TreeMap<String, String[]>(); inneMap1.put("Send an E-mail Alert:", new
	 * String[]{"btnreg13@nda.interrasystems.com","rakshit@gmail.com"});
	 * inneMap1.put("E-mail Template:", new String[]{
	 * "Short Notification Alert E-mail"}); inneMap1.put("Send a TCP Alert:",
	 * new String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1729"});
	 * inneMap1.put("Send a UDP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1234"});
	 * inneMap1.put("Send an HTTP Alert:", new
	 * String[]{"http://"+SuiteUtility.accessSuiteUtility
	 * ().localChecker()+":8088"}); inneMap2.put("Send an E-mail Alert:", new
	 * String[]{"btnreg4@nda.interrasystems.com","akashbisht@gmail.com"});
	 * inneMap2.put("E-mail Template:", new String[]{"Task Summary Alert E-mail"
	 * }); inneMap2.put("Send a TCP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1729"});
	 * inneMap2.put("Send a UDP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1234"});
	 * inneMap2.put("Send an HTTP Alert:", new
	 * String[]{"http://"+SuiteUtility.accessSuiteUtility
	 * ().localChecker()+":8088"}); inneMap3.put("Send an E-mail Alert:", new
	 * String[]{"btnreg9@nda.interrasystems.com","rajnirishi92@gmail.com"});
	 * inneMap3.put("E-mail Template:", new String[]{"Detailed Alert E-mail"});
	 * inneMap3.put("Send a TCP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1729"});
	 * inneMap3.put("Send a UDP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1234"});
	 * inneMap3.put("Send an HTTP Alert:", new
	 * String[]{"http://"+SuiteUtility.accessSuiteUtility
	 * ().localChecker()+":8088"}); outermap1.put("Task is cancelled",
	 * inneMap1); outermap1.put("Task is aborted", inneMap2); outermap1.put(
	 * "Task is started", inneMap3);
	 * 
	 * @param inneMap
	 * 
	 *            ##############################################################
	 *            ##############################################################
	 *            ############
	 * 
	 */
	public void registerSmartFolderWithAlerts(TreeMap<String, TreeMap<String, String[]>> map,
			TreeMap<String, TreeMap<String, String[]>> map1) {

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::registerSmartFolderWithAlerts] : This API is used to register Smart folder With reports and Alerts ..",
				1);

		this.smartfolderregister(map);
		// now for Alerts Section

		this.registersmartFolderAlertsSection(map1);

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveBasicFiltersButton");

		// WebElement webElement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
		// "saveBasicFiltersButton");
		// Added code for Smart Folder Added without Post QC
		// Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement popUp = null;
		popUp = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		// Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		if (popUp != null) {
			WebUtility.accessWebUtility().selectPopupFormButton(popUp, "okButton");
		} else {
			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::registerSmartFolderWithAlerts] : Smart Folder is registered with POst QC ..", 1);
		}

	}

	/**
	 * #########################################################################
	 * ##################################################
	 * 
	 * 
	 * #########################################################################
	 * ####################################
	 */
	public void registersmartFolderAlertsSection(TreeMap<String, TreeMap<String, String[]>> map) {

		this.clickonLabel("Alerts:");
		int a = map.size();
		if (a > 1) {
			for (int i = 1; i < a; i++) {
				// int flag = 0;
				// for (WebElement e :
				// ElementParser.accessParser().getListOfElements("div",
				// ElementParser.accessParser().processElementAsForm("SMARTFOLDERALERTS").getElementObj()))
				// {
				// if (e.getAttribute("class") != null &&
				// e.getAttribute("class").equals("wbPlusIcon")) {
				// flag = 1;
				// }
				// if (e.getAttribute("class") != null &&
				// e.getAttribute("class").equals("wbPlusIcon")
				// && e.isDisplayed() && flag == 1) {
				// e.click();
				// break;
				// }
				// }
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the "
								+ "plus icon of Perform these actions: Section " + " .. ",
						1, "EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(SmartFolderOR.getElement("PLUSICON_ALERTS_BASIC_SMARTFOLDER")) == 1 ? 1
										: 0,
						1);
			}
		}
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERALERTS").getElementObj());
		int keyindex = 0;
		for (String s : map.keySet()) {
			int index = 0;
			int flag = 0;
			for (WebElement element : list) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("alertrow")) {
					if (index == keyindex) {
						List<WebElement> wb = ElementParser.accessParser().getListOfElements("table", element);
						for (WebElement tableobj : wb) {
							for (WebElement ele : ElementParser.accessParser().getListOfElements("ALL", tableobj)) {
								if (ele.getTagName().equals("option")) {
									if (ele.getText().equals(s)) {
										ele.click();
									}
								}
								if (ele.getTagName().equals("input")
										&& ele.getAttribute("data-dojo-attach-point") != null
										&& ele.getAttribute("data-dojo-attach-point").equals("configureBtn")) {
									ele.click();
									addingEmailTCPUDPHTTP(map.get(s));
									flag += 1;
									keyindex += 1;
									break;
								}

							}
						}

					} else {
						index += 1;
						continue;
					}
				}
				if (flag == 1)
					break;
			}
		}
	}

	public void addingEmailTCPUDPHTTP(TreeMap<String, String[]> inneMap) {
		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> list = ElementParser.accessParser().getListOfElements("input", element);
		if (inneMap.containsKey("E-mail Template:")) {
			// String[] path = inneMap.get("E-mail Template:");
			// WebUtility.accessWebUtility().editFormElementForLabel(element,
			// "E-mail Template:", "Combo", path[0],
			// "Forward");

			String[] path = inneMap.get("E-mail Template:");

			String cssSelector = "select[name='emailTemplate']";

			WebElement dropDownElem = element.findElement(By.cssSelector(cssSelector));

			WebUtility.accessWebUtility().setElementOption(dropDownElem, path[0]);
		}

		if (inneMap.containsKey("Send an E-mail Alert:")) {
			String[] path = inneMap.get("Send an E-mail Alert:");

			String toemail = "input[placeholder='To List...']";
			String CCemail = "input[placeholder='CC List...']";

			if (path.length > 1) {

				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(toemail)),
						path[0]);

				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(CCemail)),
						path[1]);

			} else {
				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(toemail)),
						path[0]);

				// WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(CCemail)),
				// path[1]);
			}

		}
		if (inneMap.containsKey("Send an HTTP Alert:")) {
			String[] path = inneMap.get("Send an HTTP Alert:");
			for (WebElement wb : list) {
				if (wb.getAttribute("name") != null && wb.getAttribute("name").equals("httpAddress")) {
					wb.clear();
					wb.sendKeys(path[0]);
				}
			}
		}
		if (inneMap.containsKey("Send a UDP Alert:")) {
			String[] path = inneMap.get("Send a UDP Alert:");
			for (WebElement wb : list) {
				if (wb.getAttribute("name") != null && wb.getAttribute("name").equals("udpAddress")) {
					wb.clear();
					wb.sendKeys(path[0]);
				}
				if (wb.getAttribute("name") != null && wb.getAttribute("name").equals("udpPort")) {
					wb.clear();
					wb.sendKeys(path[1]);
				}
			}
		}
		if (inneMap.containsKey("Send a TCP Alert:")) {
			String[] path = inneMap.get("Send a TCP Alert:");
			for (WebElement wb : list) {
				if (wb.getAttribute("name") != null && wb.getAttribute("name").equals("tcpAddress")) {
					wb.clear();
					wb.sendKeys(path[0]);
				}
				if (wb.getAttribute("name") != null && wb.getAttribute("name").equals("tcpPort")) {
					wb.clear();
					wb.sendKeys(path[1]);
				}
			}
		}
		for (WebElement eleme : ElementParser.accessParser().getListOfElements("input", element)) {
			if (eleme.getAttribute("value") != null && eleme.getAttribute("value").equals("OK")) {
				eleme.click();
				break;
			}
		}
	}

	/**
	 * #########################################################################
	 * #########################################################################
	 * ####
	 */

	/**
	 * This Api is used to register Pre Qc or Post QC in Advance Mode Smart
	 * folder TreeMap<String, TreeMap<String,String[]>> outermap= new
	 * TreeMap<String, TreeMap<String,String[]>>(); TreeMap<String, String[]>
	 * innemap= new TreeMap<String, String[]>(); TreeMap<String, String[]>
	 * inneMap1= new TreeMap<String, String[]>(); TreeMap<String, String[]>
	 * inneMap2= new TreeMap<String, String[]>(); TreeMap<String, String[]>
	 * inneMap3= new TreeMap<String, String[]>(); innemap.put("Filter Name", new
	 * String[]{"Advance mode Pre QC"}); outermap.put("Basic Information",
	 * innemap); inneMap1.put("Content", new String[]{"Content Type","is not in"
	 * , "Advanced Systems Format","AIFF","Audio Video Interleaved File"});
	 * inneMap1.put("QC Options", new String[]{"Number of Errors","is","10"});
	 * inneMap1.put("QC Options", new String[]{"Number of Errors"
	 * ,"between","10","40"}); inneMap1.put("File Properties", new String[]{
	 * "External Essence","is not","false"}); inneMap1.put("File Properties",
	 * new String[]{"File Size","between","10","40","GB"});
	 * inneMap1.put("Audio", new String[]{"Number of Audio tracks",
	 * "greater than","10"}); inneMap1.put("Video", new String[]{"Scanning Type"
	 * ,"is not","Progressive"}); outermap.put("Criteria selection:", inneMap1);
	 * inneMap2.put("Copy", new String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"Resolution,Date,Warnings,Errors"}); inneMap2.put("Correct", new
	 * String[]{"Interra",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("Delete", new String[]{}); inneMap2.put("Do Nothing",
	 * new String[]{}); inneMap2.put("Profile", new String[]{}); inneMap2.put(
	 * "Execute Script", new String[]{"Synchronous","100",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"ASD"}); inneMap2.put("Execute Script", new String[]{"Asynchronous",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("Copy Report", new String[]{"PDF","With file",
	 * "Field Technician Report"}); inneMap2.put("Copy Report", new
	 * String[]{"BVR",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("QC", new String[]{"LXF Test Plan","3","Urgent"});
	 * outermap.put("Perform this action", inneMap2);
	 * 
	 * @param outermap
	 * @param FilePath
	 * @param filterType
	 * @Usage addPrePostQC(outermap,FolderPath,"Pre QC/Post QC")
	 * 
	 */

	@SuppressWarnings("unused")
	public void addPrePostQC(TreeMap<String, TreeMap<String, String[]>> outermap, String FilePath, String filterType) {
		if (FilePath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				FilePath = FilePath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + FilePath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}
		if (master.UI_REST == "UI") {
		if (outermap.containsKey("VirtualSmartFolder")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Virtual Smart folder...",
					1);

			this.clickonAddFilterOfVirtual_SF(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
		}

		else {
			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Advance Mode ....",
					1);

			this.clickonAddFilter(FilePath);
		}

		this.addingCondition(outermap, filterType);

		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		TLM.accessTLM().addReport(
				" [ Folders | Click on Add Button ] : "
						+ "Clicking done on the Add Button while Adding All the values in the Smart Folder .. ",
				1, "EQ", WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "saveBtn") == 1 ? 1 : 0,
				1);

		// Method Braces
		// Browser.getBrowserInstance().delay(5);
		}
		
		else if (master.UI_REST == "REST") {
			
//			Logic To call API which get the criteria Schema
			
			String actionSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=actionschema";
			Response actionSchema = null;
			actionSchema = RestCall.accessRestCall().doGet(actionSchemaURL, null);
			String responseBody = actionSchema.getBody().asString();
			JSONParser parser = new JSONParser();
			JSONObject actionJson = null;
			try {
				actionJson = (JSONObject) parser.parse(responseBody);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			String criteriaSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=criteriaschema";
			Response criteriaSchema = null;
			criteriaSchema = RestCall.accessRestCall().doGet(criteriaSchemaURL, null);
			String responseBody_criteria = criteriaSchema.getBody().asString();
			JSONParser parser_criteria = new JSONParser();
			JSONObject criteriaJson = null;
			try {
				criteriaJson = (JSONObject) parser_criteria.parse(responseBody_criteria);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}


			System.out.println("Action Schema Json >>>  " + actionJson);
			System.out.println("Criteria Schema Json >>>  " + criteriaJson);
			
			
			
			
			Map<String, String> criteriaKeyMap = this.buildKeyMapFromCriteria(criteriaJson);
			Map<String, String> criteriaValueMap = this.buildValueMapFromCriteria(criteriaJson);
			Map<String, String> actionKeyMap = this.buildKeyMapFromAction(actionJson);

			
			
//			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(outermap);
			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(
				    outermap,
				    criteriaKeyMap,
				    criteriaValueMap,
				    actionKeyMap,
				    Collections.emptyMap()
				);
			ArrayList<String> list=new ArrayList<String>();
			
			org.json.JSONArray SFIds = null;
			if (outermap.containsKey("VirtualSmartFolder")) {
				list.add(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
				SFIds =  RestApiCaller.accessRestApiCaller().getListOfVirtualSmartFolderIDs(list);
			}
			else {
				list.add(FilePath);
				SFIds =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			}
			
			String sfId_Local = SFIds.get(0).toString();
			System.out.println("Updated Map for Rest API  >> " + updatedMapForRestAPI);
			System.out.println("Original Map >> " + updatedMapForRestAPI);
			RestApiCaller.accessRestApiCaller().addPrePostFilters_RESTAPI(updatedMapForRestAPI, sfId_Local, filterType, null);
			
			
		}
		
		
		
	}
	 public static Map<String, String> buildKeyMapFromCriteria(JSONObject criteriaJson) {
	        Map<String, String> keyMap = new HashMap<>();

	        if (criteriaJson.containsKey("SubCategory")) {
	            JSONObject subCategory = (JSONObject) criteriaJson.get("SubCategory");
	            for (Object categoryKeyObj : subCategory.keySet()) {
	                String categoryKey = (String) categoryKeyObj;
	                JSONArray filtersArray = (JSONArray) subCategory.get(categoryKey);

	                for (Object filterObj : filtersArray) {
	                    JSONObject filter = (JSONObject) filterObj;
	                    if (filter.containsKey("name") && filter.containsKey("label")) {
	                        String name = (String) filter.get("name");
	                        String label = (String) filter.get("label");
	                        keyMap.put(label, name);
	                    }
	                }
	            }
	        }

	        return keyMap;
	    }

	    public static Map<String, String> buildKeyMapFromAction(JSONObject actionJson) {
	        Map<String, String> labelTypeMap = new HashMap<>();

	        for (Object eventKeyObj : actionJson.keySet()) {
	            String eventKey = (String) eventKeyObj;
	            JSONObject actions = (JSONObject) actionJson.get(eventKey);

	            for (Object actionKeyObj : actions.keySet()) {
	                String actionKey = (String) actionKeyObj;
	                JSONObject action = (JSONObject) actions.get(actionKey);

	                if (action.containsKey("label") && action.containsKey("type")) {
	                    String label = (String) action.get("label");
	                    String type = (String) action.get("type");
	                    labelTypeMap.putIfAbsent(label, type);
	                }
	            }
	        }

	        return labelTypeMap;
	    }

	    public static Map<String, String> buildValueMapFromCriteria(JSONObject criteriaJson) {
	        Map<String, String> valueMap = new HashMap<>();

	        if (criteriaJson.containsKey("SubCategory")) {
	            JSONObject subCategory = (JSONObject) criteriaJson.get("SubCategory");
	            for (Object categoryKeyObj : subCategory.keySet()) {
	                String categoryKey = (String) categoryKeyObj;
	                JSONArray filtersArray = (JSONArray) subCategory.get(categoryKey);

	                for (Object filterObj : filtersArray) {
	                    JSONObject filter = (JSONObject) filterObj;
	                    JSONArray options = (JSONArray) filter.get("options");

	                    for (Object optionObj : options) {
	                        JSONArray optionPair = (JSONArray) optionObj;
	                        if (optionPair.size() == 2) {
	                            String key = (String) optionPair.get(0);
	                            String value = (String) optionPair.get(1);
	                            valueMap.put(value, key);
	                        }
	                    }
	                }
	            }
	        }

	        return valueMap;
	    }
	    
	    public static Map<String, String> buildKeyMapFromNotification(JSONObject notificationJson) {
	        Map<String, String> labelTypeMap = new HashMap<>();

	        for (Object eventKeyObj : notificationJson.keySet()) {
	            String eventKey = (String) eventKeyObj;
	            JSONObject notifications = (JSONObject) notificationJson.get(eventKey);

	            for (Object notificationKeyObj : notifications.keySet()) {
	                String notificationKey = (String) notificationKeyObj;
	                JSONObject notification = (JSONObject) notifications.get(notificationKey);

	                if (notification.containsKey("label") && notification.containsKey("type")) {
	                    String label = (String) notification.get("label");
	                    String type = (String) notification.get("type");
	                    labelTypeMap.putIfAbsent(label, type);
	                }
	            }
	        }

	        return labelTypeMap;
	    }

	    
	    
	
	    private TreeMap<String, TreeMap<String, String[]>> updateMapKeysForRestCalls(
	    	    TreeMap<String, TreeMap<String, String[]>> outermap,
	    	    Map<String, String> criteriaKeyMap,
	    	    Map<String, String> criteriaValueMap,
	    	    Map<String, String> actionKeyMap,
	    	    Map<String, String> notificationKeyMap
	    	) {
	    	    TreeMap<String, TreeMap<String, String[]>> transformedMap = new TreeMap<>();

	    	    for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
	    	        String outerKey = outerEntry.getKey();
	    	        TreeMap<String, String[]> innerMap = outerEntry.getValue();
	    	        TreeMap<String, String[]> newInnerMap = new TreeMap<>();

	    	        for (Map.Entry<String, String[]> innerEntry : innerMap.entrySet()) {
	    	            String originalKey = innerEntry.getKey();
	    	            String[] originalValues = innerEntry.getValue();

	    	            String transformedKey;
	    	            String[] transformedValues;

	    	            if ("Perform this action".equalsIgnoreCase(outerKey) || "Perform these actions:".equalsIgnoreCase(outerKey) || "Perform these actions".equalsIgnoreCase(outerKey)) {
	    	                if ("QC".equalsIgnoreCase(originalKey)) {
	    	                    transformedKey = actionKeyMap.getOrDefault(originalKey, originalKey);
	    	                    transformedValues = transformQcValues(originalValues, criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	                } else {
	    	                    transformedKey = actionKeyMap.getOrDefault(originalKey, originalKey);
	    	                    transformedValues = transformValuesForRest(originalValues, criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	                }
	    	            } else if ("Notify using".equalsIgnoreCase(outerKey)) {
	    	                transformedKey = notificationKeyMap.getOrDefault(originalKey, originalKey);
	    	                transformedValues = transformValuesForRest(originalValues, criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	            } else if ("QC".equalsIgnoreCase(originalKey)) {
	    	                transformedKey = actionKeyMap.getOrDefault(originalKey, originalKey);
	    	                transformedValues = transformValuesForRest(originalValues, criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	            } else {
	    	                transformedKey = criteriaKeyMap.getOrDefault(originalKey, originalKey);
	    	                transformedValues = transformValuesForRest(originalValues, criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	            }

	    	            newInnerMap.put(transformedKey, transformedValues);
	    	        }

	    	        transformedMap.put(outerKey, newInnerMap);
	    	    }

	    	    return transformedMap;
	    	}


	
	    private String[] transformValuesForRest(
	    	    String[] values,
	    	    Map<String, String> criteriaValueMap,
	    	    Map<String, String> criteriaKeyMap,
	    	    Map<String, String> actionKeyMap,
	    	    Map<String, String> notificationKeyMap
	    	) {
	    	    String[] transformed = new String[values.length];
	    	    for (int i = 0; i < values.length; i++) {
	    	        transformed[i] = getFirstMatch(values[i], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	    }
	    	    return transformed;
	    	}

	    	private String[] transformQcValues(
	    	    String[] values,
	    	    Map<String, String> criteriaValueMap,
	    	    Map<String, String> criteriaKeyMap,
	    	    Map<String, String> actionKeyMap,
	    	    Map<String, String> notificationKeyMap
	    	) {
	    	    String testPlan = "";
	    	    String cores = "0";
	    	    String priority = "normal";
	    	    String extra = "";

//	    	    if (values.length >= 1) {
//	    	        testPlan = getFirstMatch(values[0], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
//	    	    }
//
//	    	    if (values.length >= 2) {
//	    	    	 switch (values[1]) {
//	    	            case "Urgent": values[1] = "urgent"; break;
//	    	            case "Low": values[1] = "low"; break;
//	    	            case "Normal": values[1] = "normal"; break;
//	    	            case "High": values[1] = "high"; break;
//	    	            case "Immediate": values[1] = "immediate"; break;
//	    	        }
//	    	        priority = getFirstMatch(values[1], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
//	    	    }
//
//	    	    if (values.length >= 3) {
//	    	    	cores = values[2];
//	    	    }
	    	    
	    	    if (values.length >= 1) {
	    	        testPlan = getFirstMatch(values[0], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	    }

	    	    if (values.length >= 2) {
	    	        // Check if second value is numeric (cores) or priority
	    	        if (values[1].matches("\\d+")) { 
	    	            // numeric cores
	    	            cores = values[1];

	    	            if (values.length >= 3) {
	    	                // third value must be priority
	    	                switch (values[2]) {
	    	                    case "Urgent": values[2] = "urgent"; break;
	    	                    case "Low": values[2] = "low"; break;
	    	                    case "Normal": values[2] = "normal"; break;
	    	                    case "High": values[2] = "high"; break;
	    	                    case "Immediate": values[2] = "immediate"; break;
	    	                }
	    	                priority = getFirstMatch(values[2], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
	    	            }

	    	        } else {
	    	            // second value is priority
	    	            switch (values[1]) {
	    	                case "Urgent": values[1] = "urgent"; break;
	    	                case "Low": values[1] = "low"; break;
	    	                case "Normal": values[1] = "normal"; break;
	    	                case "High": values[1] = "high"; break;
	    	                case "Immediate": values[1] = "immediate"; break;
	    	            }
	    	            priority = values[1];
//	    	            priority = getFirstMatch(values[1], criteriaValueMap, criteriaKeyMap, actionKeyMap, notificationKeyMap);
//	    	        }
//	    	    }
//	    	    return new String[] { testPlan, priority, cores, extra };
	    	            if (values.length >= 3 && values[2].matches("\\d+")) {
	    	                cores = values[2];
	    	            }
	    	        }
	    	    }

	    	    if (values.length >= 4) {
	    	        extra = values[3];
	    	    }

	    	    return new String[] { testPlan, priority, cores, extra };
	    	}

	    	private String getFirstMatch(
	    	    String key,
	    	    Map<String, String> criteriaValueMap,
	    	    Map<String, String> criteriaKeyMap,
	    	    Map<String, String> actionKeyMap,
	    	    Map<String, String> notificationKeyMap
	    	) {
	    	    if (criteriaValueMap.containsKey(key)) return criteriaValueMap.get(key);
	    	    if (criteriaKeyMap.containsKey(key)) return criteriaKeyMap.get(key);
	    	    if (actionKeyMap.containsKey(key)) return actionKeyMap.get(key);
	    	    if (notificationKeyMap.containsKey(key)) return notificationKeyMap.get(key);
	    	    return key;
	    	}



	public void addPrePostQC_RESTAPI(TreeMap<String, TreeMap<String, String[]>> outermap, String FilePath, String filterType) {
		if (FilePath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				FilePath = FilePath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + FilePath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		if (outermap.containsKey("VirtualSmartFolder")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Virtual Smart folder...",
					1);

			this.clickonAddFilterOfVirtual_SF(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
		}

		else {
			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Advance Mode ....",
					1);

			this.clickonAddFilter(FilePath);
		}

		this.addingCondition(outermap, filterType);

		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		TLM.accessTLM().addReport(
				" [ Folders | Click on Add Button ] : "
						+ "Clicking done on the Add Button while Adding All the values in the Smart Folder .. ",
				1, "EQ", WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "saveBtn") == 1 ? 1 : 0,
				1);

		// Method Braces
		// Browser.getBrowserInstance().delay(5);
	}
	
	

	public void clickonAddFilterOfVirtual_SF(String SmartFolderName) {

		this.objBrowser.objTLM.addReport("ALB [SmartFolder::clickonAddFilter] : Click on Add Filter ....", 1);

		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("Virtual Smart Folders");

		// WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		// Browser.getBrowserInstance().delay(1);
		// WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Drop Down button in header Section",
		// 1);
		// }
		// }
		// TODO: Check in Master need to do it as
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// && element.getAttribute("data-dojo-attach-point").equals("upButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Up button in header Section", 1);
		// }
		// }

		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openVirtualSmartFolder(SmartFolderName);

		Browser.getBrowserInstance().delay(1);
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addFilterButton");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Add Filter Button", 1, "EQ", report, 1);

	}

	public void openVirtualSmartFolder(String smartFolderName) {

		String xpath = "//a[text()='" + smartFolderName + "']";

		WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));

	}

	/**
	 * #########################################################################
	 * #########################################################################
	 * #############
	 */
	/**
	 * This Api is used to Add pre QC or Post qc with Alerts * TreeMap<String,
	 * TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap
	 * <String,String[]>>(); TreeMap<String, String[]> innemap= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap1= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap2= new
	 * TreeMap<String, String[]>(); TreeMap<String, String[]> inneMap3= new
	 * TreeMap<String, String[]>(); innemap.put("Filter Name", new String[]{
	 * "Advance mode Pre QC"}); outermap.put("Basic Information", innemap);
	 * inneMap1.put("Content", new String[]{"Content Type","is not in",
	 * "Advanced Systems Format","AIFF","Audio Video Interleaved File"});
	 * inneMap1.put("QC Options", new String[]{"Number of Errors","is","10"});
	 * inneMap1.put("QC Options", new String[]{"Number of Errors"
	 * ,"between","10","40"}); inneMap1.put("File Properties", new String[]{
	 * "External Essence","is not","false"}); inneMap1.put("File Properties",
	 * new String[]{"File Size","between","10","40","GB"});
	 * inneMap1.put("Audio", new String[]{"Number of Audio tracks",
	 * "greater than","10"}); inneMap1.put("Video", new String[]{"Scanning Type"
	 * ,"is not","Progressive"}); outermap.put("Criteria selection:", inneMap1);
	 * inneMap2.put("Copy", new String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"Resolution,Date,Warnings,Errors"}); inneMap2.put("Correct", new
	 * String[]{"Interra",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("Delete", new String[]{}); inneMap2.put("Do Nothing",
	 * new String[]{}); inneMap2.put("Profile", new String[]{}); inneMap2.put(
	 * "Execute Script", new String[]{"Synchronous","100",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"ASD"}); inneMap2.put("Execute Script", new String[]{"Asynchronous",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("Copy Report", new String[]{"PDF","With file",
	 * "Field Technician Report"}); inneMap2.put("Copy Report", new
	 * String[]{"BVR",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); inneMap2.put("QC", new String[]{"LXF Test Plan","3","Urgent"});
	 * outermap.put("Perform this action", inneMap2);
	 * 
	 * Now For Alerts Map TreeMap<String, TreeMap<String, String[]>>
	 * outermap1=new TreeMap<String, TreeMap<String, String[]>>();
	 * TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
	 * inneMap4.put("Send an E-mail Alert:", new
	 * String[]{"btnreg13@nda.interrasystems.com","rakshit@gmail.com"});
	 * inneMap4.put("E-mail Template:", new String[]{
	 * "Short Notification Alert E-mail"}); inneMap4.put("Send a TCP Alert:",
	 * new String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1729"});
	 * inneMap4.put("Send a UDP Alert:", new
	 * String[]{SuiteUtility.accessSuiteUtility().localChecker(),"1234"});
	 * inneMap4.put("Send an HTTP Alert:", new
	 * String[]{"http://"+SuiteUtility.accessSuiteUtility
	 * ().localChecker()+":8088"}); outermap1.put(
	 * "File verified with fatal errors", inneMap4);
	 * 
	 * @param map
	 * @param map1
	 * @param FilePath
	 * @param filtername
	 * 
	 * @Usage: addPrePostQCwithAlerts(outermap,outermap1,Folder path,Pre QC/Post
	 *         QC)
	 */

	@SuppressWarnings("unused")
	public void addPrePostQCwithAlerts(TreeMap<String, TreeMap<String, String[]>> map,
			TreeMap<String, TreeMap<String, String[]>> map1, String FilePath, String filtername) {
		if (FilePath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				FilePath = FilePath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + FilePath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}
		if (master.UI_REST == "UI") {
		if (map.containsKey("VirtualSmartFolder")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Virtual Smart folder...",
					1);

			this.clickonAddFilterOfVirtual_SF(map.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
		}

		else {
			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Advance Mode ....",
					1);

			this.clickonAddFilter(FilePath);
		}

		this.addingCondition(map, filtername);
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String key = null;
		for (String s : map1.keySet()) {
			key = s;
			this.optionvalue(SuiteBatonPopUp, s);
		}
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "configureBtn");
		Browser.getBrowserInstance().delay(2);
		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Edit Alert Details");
		List<WebElement> list = ElementParser.accessParser().getListOfElements("input", element);
		if (map1.get(key).containsKey("E-mail Template:")) {
			String[] path = map1.get(key).get("E-mail Template:");
			String cssSelector = "select[name='emailTemplate']";
			WebElement dropDownElem = element.findElement(By.cssSelector(cssSelector));
			WebUtility.accessWebUtility().setElementOption(dropDownElem, path[0]);
		}

		if (map1.get(key).containsKey("Send an E-mail Alert:")) {
			String[] path = map1.get(key).get("Send an E-mail Alert:");
			String toemail = "input[placeholder='To List...']";
			String CCemail = "input[placeholder='CC List...']";
			if (path.length > 1) {

				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(toemail)),
						path[0]);

				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(CCemail)),
						path[1]);

			} else {

				WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(toemail)),
						path[0]);
			}

		}
		if (map1.get(key).containsKey("Send an HTTP Alert:")) {
			String[] path = map1.get(key).get("Send an HTTP Alert:");
			String httpaddress = "input[data-dojo-attach-point='httpaddresstext']";

			// for (WebElement wb : list) {
			// if (wb.getAttribute("name") != null &&
			// wb.getAttribute("name").equals("httpAddress")) {
			// wb.clear();
			// wb.sendKeys(path[0]);
			// }
			// }

			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(httpaddress)),
					path[0]);
		}
		if (map1.get(key).containsKey("Send a UDP Alert:")) {
			String[] path = map1.get(key).get("Send a UDP Alert:");
			String UDPADDRESS = "input[data-dojo-attach-point='udpaddresstext']";
			String UDPPORT = "input[data-dojo-attach-point='udpporttext']";
			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(UDPADDRESS)),
					path[0]);

			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(UDPPORT)), path[1]);
		}
		if (map1.get(key).containsKey("Send a TCP Alert:")) {

			String[] path = map1.get(key).get("Send a TCP Alert:");

			String TCPADDRESS = "input[data-dojo-attach-point='tcpaddresstext']";
			String TCPPORT = "input[data-dojo-attach-point='tcpporttext']";

			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(TCPADDRESS)),
					path[0]);

			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.cssSelector(TCPPORT)), path[1]);
		}
		WebUtilityNew.accessWebUtilityNew().clickElement(element.findElement(By.cssSelector("input[value='OK']")));

		SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();

		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "saveBtn");
		}
		else if (master.UI_REST == "REST") {

			
			String actionSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=actionschema";
			Response actionSchema = null;
			actionSchema = RestCall.accessRestCall().doGet(actionSchemaURL, null);
			String responseBody = actionSchema.getBody().asString();
			JSONParser parser = new JSONParser();
			JSONObject actionJson = null;
			try {
				actionJson = (JSONObject) parser.parse(responseBody);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			String criteriaSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=criteriaschema";
			Response criteriaSchema = null;
			criteriaSchema = RestCall.accessRestCall().doGet(criteriaSchemaURL, null);
			String responseBody_criteria = criteriaSchema.getBody().asString();
			JSONParser parser_criteria = new JSONParser();
			JSONObject criteriaJson = null;
			try {
				criteriaJson = (JSONObject) parser_criteria.parse(responseBody_criteria);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			String notificationSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=notificationschema";
			Response notificationSchema = null;
			notificationSchema = RestCall.accessRestCall().doGet(notificationSchemaURL, null);
			String responseBody_notification = notificationSchema.getBody().asString();
			JSONParser parser_notification = new JSONParser();
			JSONObject notificationJson = null;
			try {
				notificationJson = (JSONObject) parser_notification.parse(responseBody_notification);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			System.out.println("Action Schema Json >>>  " + actionJson);
			System.out.println("Criteria Schema Json >>>  " + criteriaJson);
			System.out.println("Notification Schema Json >>>  " + notificationJson);
			
			
			
			
			Map<String, String> criteriaKeyMap = this.buildKeyMapFromCriteria(criteriaJson);
			Map<String, String> criteriaValueMap = this.buildValueMapFromCriteria(criteriaJson);
			Map<String, String> actionKeyMap = this.buildKeyMapFromAction(actionJson);
			Map<String, String> notificationKeyMap = this.buildKeyMapFromNotification(notificationJson);

			TreeMap<String, TreeMap<String, String[]>> resultMap = new TreeMap<>();
			TreeMap<String, String[]> newInnerMap = new TreeMap<>();
			// Assuming outermap1 is already populated
			for (String outerKey : map1.keySet()) {
			    TreeMap<String, String[]> oldInnerMap = map1.get(outerKey);
			    

			    // Copy all entries from oldInnerMap to newInnerMap
			    for (Map.Entry<String, String[]> entry : oldInnerMap.entrySet()) {
			        newInnerMap.put(entry.getKey(), entry.getValue());
			    }

			    // Add "Alert Name" key with the current outerKey as its value
			    newInnerMap.put("Alert Name", new String[]{outerKey});

			    // Now newInnerMap has everything + the alert name
			    // If you want to create a new structure, you can:
			    
			    resultMap.put(outerKey, newInnerMap);

			    // --- use resultMap as needed ---
			    // OR just use newInnerMap
			}

			map.putAll(resultMap);
			
			
			
			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(
				    map,
				    criteriaKeyMap,
				    criteriaValueMap,
				    actionKeyMap,
				    notificationKeyMap
				);
			
			ArrayList<String> list=new ArrayList<String>();
			
			org.json.JSONArray SFIds = null;
			if (map.containsKey("VirtualSmartFolder")) {
				list.add(map.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
				SFIds =  RestApiCaller.accessRestApiCaller().getListOfVirtualSmartFolderIDs(list);
			}
			else {
				list.add(FilePath);
				SFIds =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			}
			
			String sfId_Local = SFIds.get(0).toString();
			
			
//			if (map.containsKey("VirtualSmartFolder")) {
//				list.add(map.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
//				sfId_Local =  RestApiCaller.accessRestApiCaller().getListOfVirtualSmartFolderIDs(list).get(0).toString();
//			}
//			else {
//				list.add(FilePath);
//				sfId_Local =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list).get(0).toString();
//			}
			
			
			System.out.println("Updated Map for Rest API  >> " + updatedMapForRestAPI);
			System.out.println("Original Map >> " + updatedMapForRestAPI);
			
			RestApiCaller.accessRestApiCaller().addPrePostFilters_RESTAPI(updatedMapForRestAPI, sfId_Local, filtername, null);
		}
	}

	public void addingCondition(TreeMap<String, TreeMap<String, String[]>> outermap, String filterType) {
		String labeName = null;
		// Check for Post Qc or pre QC
		if (filterType.equalsIgnoreCase("Pre QC")) {
			labeName = "Pre QC";
		} else {
		
			labeName = "Post QC";
		}
		// WebElement SuiteBatonPopUp =
		// SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		// For clicking on label
		this.clickonLabel(SuiteBatonPopUp, labeName);
		if (Browser.getBrowserInstance().isAPIStepMarkPresent(004)) {
			Browser.getBrowserInstance().setAPIStepMark(004);
			if (driver.findElements(By.cssSelector("input[data-dojo-attach-point='doNothingButton']")).size() > 0)
				driver.findElement(By.cssSelector("input[data-dojo-attach-point='doNothingButton']")).click();
			else {

			}
		}

		SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if (outermap.containsKey("Basic Information")) {
			String filtername[] = outermap.get("Basic Information").get("Filter Name");
			this.editValue(SuiteBatonPopUp, "filtername", filtername[0]);
		}

		if (outermap.containsKey("Criteria selection:")) {
			if (outermap.get("Criteria selection:").containsKey("Content")) {
				this.optionvalue(SuiteBatonPopUp, "Content");
				String content[] = outermap.get("Criteria selection:").get("Content");

				this.optionvalue(SuiteBatonPopUp, content[0]);
				this.optionvalue(SuiteBatonPopUp, content[1]);
				//this.contenttypecheck(SuiteBatonPopUp, content);
				if(content[0].equalsIgnoreCase("Start Timecode")){
					
					if (content[1].equals("between")) {
						
						
						String[] timeCode1 = content[2].split(":") ; 
						
						String[] timeCode2 = content[3].split(":") ; 
						
						String xp = "//div[@data-dojo-attach-point=\"timeCodeInput\"]//child::input[@type=\"text\"]";
						List<WebElement> elements = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
						int i = 0;
						
						
						for(WebElement e:elements ) {
							if(e.isDisplayed()) {
								
								
								if(i>=4) {
									e.click();
									System.out.println(" value = " + timeCode2[i-4]);
									e.sendKeys(timeCode2[i-4]);
									
								}
								else {
									e.click();
									e.sendKeys(timeCode1[i]);
								}
								i++;
							}
							if(i >=8) {
								break;
							}
						}

						
					} else {
						
						String[] v = content[2].split(":");
						String xp = "//div[@data-dojo-attach-point=\"timeCodeInput\"]//child::input[@type=\"text\"]";
						List<WebElement> elements = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
						int i = 0;
						for(WebElement e:elements ) {
							if(e.isDisplayed()) {
								e.click();
								e.sendKeys(v[i]);
								i++;
							}
						}
					}

					
					
					
					
				}
				else {
				this.contenttypecheck(SuiteBatonPopUp, content);
				}
			}

			if (outermap.get("Criteria selection:").containsKey("QC Options")) {
				this.optionvalue(SuiteBatonPopUp, "QC Options");
				String QC[] = outermap.get("Criteria selection:").get("QC Options");

				this.optionvalue(SuiteBatonPopUp, QC[0]);
				this.optionvalue(SuiteBatonPopUp, QC[1]);
				if (QC[0].equals("Number of Warnings") || QC[0].equals("Number of Errors")) {
					if (QC[1].equals("between")) {

						this.editValue(SuiteBatonPopUp, "numericlineinput", QC[2]);
						this.editValue(SuiteBatonPopUp, "numericlineinput2", QC[3]);
					} else {
						this.editValue(SuiteBatonPopUp, "numericlineinput", QC[2]);
					}
				}

				if (QC[0].equals("Errors") || QC[0].equals("Verification Result")) {
					this.contenttypecheck(SuiteBatonPopUp, QC);
				}
			}

			if (outermap.get("Criteria selection:").containsKey("File Properties")) {
				this.optionvalue(SuiteBatonPopUp, "File Properties");
				String FileProperties[] = outermap.get("Criteria selection:").get("File Properties");

				this.optionvalue(SuiteBatonPopUp, FileProperties[0]);
				if (FileProperties[0].equals("External Essence")) {
					if (Browser.getBrowserInstance().isAPIStepMarkPresent(004)) {
						return;
					}
					this.optionvalue(SuiteBatonPopUp, FileProperties[1]);
					this.optionvalue(SuiteBatonPopUp, FileProperties[2]);
				}
				if (FileProperties[0].equals("File Name") || FileProperties[0].equals("File Path")) {
					this.optionvalue(SuiteBatonPopUp, FileProperties[1]);
					this.editValue(SuiteBatonPopUp, "textlineinput", FileProperties[2]);
				}
				if (FileProperties[0].equals("File Size")) {
					this.optionvalue(SuiteBatonPopUp, FileProperties[1]);
					if (FileProperties[1].equals("between")) {

						this.editValue(SuiteBatonPopUp, "numericlineinput", FileProperties[2]);
						this.editValue(SuiteBatonPopUp, "numericlineinput2", FileProperties[3]);
						this.optionvalue(SuiteBatonPopUp, FileProperties[4]);
					} else {
						this.editValue(SuiteBatonPopUp, "numericlineinput", FileProperties[2]);
						this.optionvalue(SuiteBatonPopUp, FileProperties[3]);
					}
				}
			}

			if (outermap.get("Criteria selection:").containsKey("Audio")) {
				this.optionvalue(SuiteBatonPopUp, "Audio");
				String Audio[] = outermap.get("Criteria selection:").get("Audio");

				this.optionvalue(SuiteBatonPopUp, Audio[0]);
				if (Audio[0].equals("Number of Channels") || Audio[0].equals("Number of Audio tracks")) {

					this.optionvalue(SuiteBatonPopUp, Audio[1]);
					if (Audio[1].equals("between")) {
						SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
						this.editValue(SuiteBatonPopUp, "numericlineinput", Audio[2]);
						this.editValue(SuiteBatonPopUp, "numericlineinput2", Audio[3]);
					} else {
						this.editValue(SuiteBatonPopUp, "numericlineinput", Audio[2]);
					}
				}
				if (Audio[0].equals("Sampling Rate") || Audio[0].equals("Audio Format")) {

					this.optionvalue(SuiteBatonPopUp, Audio[1]);
					this.contenttypecheck(SuiteBatonPopUp, Audio);
				}
			}

			if (outermap.get("Criteria selection:").containsKey("Video")) {
				this.optionvalue(SuiteBatonPopUp, "Video");
				String Video[] = outermap.get("Criteria selection:").get("Video");

				this.optionvalue(SuiteBatonPopUp, Video[0]);
				this.optionvalue(SuiteBatonPopUp, Video[1]);
				if (Video[0].equals("Number of Video tracks")) {
					if (Video[1].equals("between")) {

						this.editValue(SuiteBatonPopUp, "numericlineinput", Video[2]);
						this.editValue(SuiteBatonPopUp, "numericlineinput2", Video[3]);
					} else {
						this.editValue(SuiteBatonPopUp, "numericlineinput", Video[2]);
					}
				} else if (Video[0].equals("Scanning Type")) {
					this.optionvalue(SuiteBatonPopUp, Video[2]);

				} else if (!Video[0].equals("Number of Video tracks") || !Video[0].equals("Scanning Type")) {
					this.contenttypecheck(SuiteBatonPopUp, Video);
				}
			}

			if (outermap.get("Criteria selection:").containsKey("Link Filters")) {
				this.optionvalue(SuiteBatonPopUp, "Link Filters");
				String LinkFilters[] = outermap.get("Criteria selection:").get("Link Filters");

				this.optionvalue(SuiteBatonPopUp, LinkFilters[0]);
				this.optionvalue(SuiteBatonPopUp, LinkFilters[1]);
				// THis has been changed in Build of 7.0.1
				this.contenttypecheck(SuiteBatonPopUp, LinkFilters);
			}

		}

		// For Perform this action:
		if (outermap.containsKey("Perform this action")) {
			// SuiteBatonPopUp =
			// SuiteUtility.accessSuiteUtility().getBatonPopup();
			if (outermap.get("Perform this action").containsKey("Move")) {
				this.optionvalue(SuiteBatonPopUp, "Move");
				String move[] = outermap.get("Perform this action").get("Move");
				if (objBrowser.isAPIStepMarkPresent(10)) {
					return;
				}
				if (Browser.getBrowserInstance().isAPIStepMarkPresent(014)) {
					SelectPathThroughPopUp(move[0]);
				} else {
					this.editValue(SuiteBatonPopUp, "inputBox", move[0]);
				}

				if (move.length > 1) {
					// WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp,
					// "conventionBtn");

					// WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp,
					// "conventionBtn");

					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getDisplayedElement("FILENAMECONVENTIONBUTTON"));

					this.objBrowser.objTLM.addReport(
							"MESS :Clicked on choose button to open File Name convention popup..", 1, "EQ", report, 1);

					// for (WebElement element :
					// ElementParser.accessParser().getListOfElements("input",
					// SuiteBatonPopUp)) {
					// System.out.println("The value of the input tag is " +
					// element.getAttribute("value"));
					// if (null != element.getAttribute("value") &&
					// element.getAttribute("value").equals("Choose")
					// && element.isDisplayed()) {
					// element.click();
					// break;
					// }
					// }
					// Changed the code here also as it was required
					SmartFolder.accessSmartFolder().fileConventionforSetiiong(move[1]);
				}
			}
			if(outermap.get("Perform this action").containsKey("Rename")) {
				
				this.optionvalue(SuiteBatonPopUp, "Rename");
				String rename[] = outermap.get("Perform this action").get("Rename");
				

				if (rename.length > 0) {
					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getDisplayedElement("FILENAMECONVENTIONBUTTON"));

					this.objBrowser.objTLM.addReport(
							"MESS :Clicked on choose button to open File Name convention popup..", 1, "EQ", report, 1);

					SmartFolder.accessSmartFolder().fileConventionforSetiiong(rename[0]);
				}
				
			}
			// Copy operation
			if (outermap.get("Perform this action").containsKey("Copy")) {
				this.optionvalue(SuiteBatonPopUp, "Copy");
				String copy[] = outermap.get("Perform this action").get("Copy");
				if (objBrowser.isAPIStepMarkPresent(11)) {
					return;
				}
				this.editValue(SuiteBatonPopUp, "inputBox", copy[0]);
				if (copy.length > 1) {
					WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "conventionBtn");
					SmartFolder.accessSmartFolder().fileConvention(copy[1]);
				}
			}
			// Correct
			if (outermap.get("Perform this action").containsKey("Correct")) {
				this.optionvalue(SuiteBatonPopUp, "Correct");
				String Correct[] = outermap.get("Perform this action").get("Correct");

				this.optionvalue(SuiteBatonPopUp, Correct[0]);
				this.editValue(SuiteBatonPopUp, "inputBox", Correct[1]);
			}
			// Delete
			if (outermap.get("Perform this action").containsKey("Delete")) {
				this.optionvalue(SuiteBatonPopUp, "Delete");
			}
			// Do Nothing
			if (outermap.get("Perform this action").containsKey("Do Nothing")) {
				this.optionvalue(SuiteBatonPopUp, "Do Nothing");
			}
			// Profile
			if (outermap.get("Perform this action").containsKey("Profile")) {
				this.optionvalue(SuiteBatonPopUp, "Profile");
			}

			if (outermap.get("Perform this action").containsKey("Mark for review")) {
				this.optionvalue(SuiteBatonPopUp, "Mark for review");
			}
			if (outermap.get("Perform this action").containsKey("Process")) {
				this.optionvalue(SuiteBatonPopUp, "Process");

				if (Browser.getBrowserInstance().isAPIStepMarkPresent(41)) {
					return;
				}

				String executeScript[] = outermap.get("Perform this action").get("Process");

				this.SelectVirtualSmartFolders(SuiteBatonPopUp, executeScript);
			}

			// Execute Script
			if (outermap.get("Perform this action").containsKey("Execute Script")) {
				this.optionvalue(SuiteBatonPopUp, "Execute Script");
				String executeScript[] = outermap.get("Perform this action").get("Execute Script");

				this.optionvalue(SuiteBatonPopUp, executeScript[0]);
				if (executeScript[0].equals("Synchronous")) {
					SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
					this.editValue(SuiteBatonPopUp, "executiontimeout", executeScript[1]);
					this.editValue(SuiteBatonPopUp, "scriptpath", executeScript[2]);
					if (executeScript.length > 3) {
						this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[3]);
					}
				} else {

					this.editValue(SuiteBatonPopUp, "scriptpath", executeScript[1]);
					if (executeScript.length > 2) {
						this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[2]);
					}
				}
			}
			// Copy Report
			if (outermap.get("Perform this action").containsKey("Copy Report")) {
				this.optionvalue(SuiteBatonPopUp, "Copy Report");
				String copyReport[] = outermap.get("Perform this action").get("Copy Report");

				this.optionvalue(SuiteBatonPopUp, copyReport[0]);

				if (copyReport[1].equals("With file")) {
					this.clickonLabel(SuiteBatonPopUp, copyReport[1]);
				} else {
					this.editValue(SuiteBatonPopUp, "inputBox", copyReport[1]);
				}

				if (copyReport.length > 2) {
					this.optionvalue(SuiteBatonPopUp, copyReport[2]);
				}
			}
			// QC
			if (outermap.get("Perform this action").containsKey("QC")) {
				this.optionvalue(SuiteBatonPopUp, "QC");
				String qc[] = outermap.get("Perform this action").get("QC");

				WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "browseBtn");
				if (objBrowser.isAPIStepMarkPresent(1)) {
					return;
				}
				// WebElement elementtitle =
				// SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test
				// Plan");

				Browser.getBrowserInstance().delay(2);

				WebElement elementtitle = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Choose Test Plan");
				String version = qc[0];
				String[] testplanname = version.split(":");
				if (testplanname.length == 2) {
					SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0],
							testplanname[1]);
				} else {
					SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0]);
				}
				// elementtitle =
				// SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test
				// Plan");
				Browser.getBrowserInstance().delay(1);
				elementtitle = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Choose Test Plan");
				Browser.getBrowserInstance().delay(1);
				WebUtility.accessWebUtility().selectPopupFormButton(elementtitle, "ok");
				if (qc.length > 1) {
					this.optionvalue(SuiteBatonPopUp, qc[1]);
				}
				if (qc.length > 2) {
					// TODO:Testing Added on 19/4/2017
					this.optionvalue(SuiteBatonPopUp, qc[1]);
					this.optionvalue(SuiteBatonPopUp, qc[2]);
				}
			}
		}
	}
	
	
	
	

	private void SelectPathThroughPopUp(String path) {

		// SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("browseBtn");
		//
		// WebElement elem = null;
		// xpath =
		// "//span[text()='"+path+"']/parent::span/preceding-sibling::span[@data-dojo-attach-point='expandoNode']";
		// for(WebElement elem1 : Popelement.findElement(By.xpath(xpath)))
		// {
		// if(elem1.isDisplayed())
		// {
		// //System.out.println("The Elem"+elem1.getTagName()
		// +elem1.getAttribute("class"));
		// elem=elem1;
		// elem.click();
		// break;
		// }
		// }
		//
		// report = WebUtility.accessWebUtility().setElementText(elem, name);
		// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Value Entered for
		// " + name + " field .. ", 1, "EQ",
		// report, 1);

	}

	/**
	 * #########################################################################
	 * #################################################################
	 */

	private void SelectVirtualSmartFolders(WebElement suiteBatonPopUp, String[] listSmartfolders) {

		int flag = 0;
//		WebUtility.accessWebUtility()
//				.SelectElement_MouseOver(SmartFolderOR.getDisplayedElement("OVERSELECT_ActionWidget"));
		WebUtility.accessWebUtility().clickElement(SmartFolderOR.getDisplayedElement("OVERSELECT_ActionWidget"));
//		System.out.println(SmartFolderOR.getDisplayedElement("OVERSELECT_ActionWidget"));
		for (int i = 0; i < listSmartfolders.length; i++) {

			xpath = "//div[@class='checkboxes']//label[text()='" + listSmartfolders[i] + "']";

			report = WebUtility.accessWebUtility().clickElement(suiteBatonPopUp.findElement(By.xpath(xpath)));
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on  label of " + listSmartfolders[i] + " Smart folder  .. ",
					1, "EQ", report, 1);

			flag += 1;

		}
		// if (flag == (listSmartfolders.length - 2)) {
		//
		// WebUtility.accessWebUtility().SelectElement_MouseOver(SmartFolderOR.getDisplayedElement("OVERSELECT"));
		// }
	}

	/**
	 * This is the method used for changing the Smart folder from basic to
	 * Advance
	 * 
	 * @param smartFolderPath
	 */
	public void changeSmartFoldertoAdvanceMode(String smartFolderPath) {

		if (smartFolderPath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				smartFolderPath = smartFolderPath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + smartFolderPath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::changeSmartFoldertoAdvanceMode] : Change Smart Folder from Basic to Advance mode ....",
				1);
		// Folders/SmartFolders/List
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		// this.selectoptionfromTaskDropDown("Folders/SmartFolders/List");

		// Browser.getBrowserInstance().delay(10);
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Drop Down button in header Section",
		// 1);
		// }
		// }
		// To Check in Master need to do it as
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// && element.getAttribute("data-dojo-attach-point").equals("upButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Up button in header Section", 1);
		// }
		// }
		SmartFolder.accessSmartFolder().openSmartFolder(smartFolderPath);
		// Browser.getBrowserInstance().delay(5);
		// WebElement webElement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("button", webElement))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("advModeButton"))
		// {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on " + element.getText() +
		// "for Smart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1
		// : 0, 1);
		// break;
		// }
		// }

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("advModeButton");

		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,"advModeButton");
		WebElement element = SuiteUtility.accessSuiteUtility().getBatonPopupNew();

		WebUtility.accessWebUtility().selectPopupFormButton(element, "okButton");
	}

	/**
	 * #########################################################################
	 * ##############################################################
	 */

	// Code for Content Log is
	public void contenttypecheck(WebElement element, String[] array) {
		int flag = 0;

		// mouse over

		// for (WebElement elem :
		// CommonUtility.getDisplayedElement("OVERSELECT")) {

		// if (null != elem.getAttribute("class") &&
		// elem.getAttribute("class").equals("overSelect")
		// && elem.isDisplayed()) {
		// WebUtility.accessWebUtility().SelectElement_MouseOverSmartFolder
		// ## This working fine for 7.2

		// added the new way

		WebElement elem = null;
		for (WebElement el : element.findElements(By.cssSelector("div[class='overSelect']"))) {
			if (el.isDisplayed()) {
				elem = el;
				break;
			}
		}

		// WebUtility.accessWebUtility().SelectElement_MouseOver(elem); // This
		// is
		// working
		// for
		// 7.3
		// TODO:Check in Normal case also if it works fine then no need
		// to uncomment it
		// element=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (int i = 2; i < array.length; i++) {
			// for (WebElement e :
			// ElementParser.accessParser().getListOfElements("label",
			// ElementParser.accessParser().processElementAsForm("SELECTCRITERIA").getElementObj()))
			// {
			WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
			xpath = "div[class='checkboxes'] label[title='" + array[i] + "']";
			report = WebUtility.accessWebUtility().clickElement(element.findElement(By.cssSelector(xpath)));
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on  label of " + array[i] + " Smart folder  .. ", 1, "EQ",
					report, 1);
			// for (WebElement e :
			// SmartFolderOR.getListOfElements("MULTIPLELABELS")) {
			// boolean select = false;
			// if (null != e.getAttribute("title") &&
			// e.getAttribute("title").equals(array[i])) {
			// Browser.getBrowserInstance().delay(2);
			// TLM.accessTLM().addReport(
			// " [ REPORT | Testcase ] : Clicking done on label of " +
			// e.getText()
			// + " Smart folder .. ",
			// 1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 :
			// 0, 1);
			// List<WebElement> listsibling = new ArrayList<WebElement>();
			// listsibling =
			// ElementParser.accessParser().getListOfPrecedingSiblingElements(e);
			// System.out.println("The length of the previous sibling is " +
			// listsibling.size());
			//
			// for (WebElement liste : listsibling) {
			// System.out.println("The element is in " + liste.getTagName());
			// System.out.println("The element is in " + liste.getText());
			// System.out.println("The element is in " +
			// liste.getAttribute("value"));
			// System.out.println("The element is selected " +
			// liste.isSelected());
			// select = liste.isSelected();
			// }
			//
			// System.out.println("The element is selectedf iss
			// "+e.isSelected());
			// System.out.println("The value to be clicked");
			//
			// Browser.getBrowserInstance().delay(2);
			// System.out.println("The value under the value of
			// selected is "+selectedelement(array[i]));
			// System.out.println("The value of select is " + select);
			// if (select == false) {
			// TLM.accessTLM().addReport(
			// " [ REPORT | Testcase ] : Clicking done on Second Time for label
			// of "
			// + e.getText() + " Smart folder .. ",
			// 1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 :
			// 0, 1);
			//
			// }
			// e.click();
			flag += 1;
			// break;
			// For a time
			// }
			// }
		}

		// }
		if (flag == (array.length - 2)) {
			for (WebElement web : ElementParser.accessParser().getListOfElements("div", element)) {
				if (null != web.getAttribute("class") && web.getAttribute("class").equals("overSelect")
						&& web.isDisplayed()) {
					WebUtility.accessWebUtility().SelectElement_MouseOver(web);
					WebUtility.accessWebUtility().SelectElement_MouseOver(web);
					break;
				}
			}
			return;
			// elem =
			// element.findElement(By.cssSelector("div[class='overSelect']"));
			// WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
		}

	}

	// }

	// Code For Label
	public void clickonLabel(WebElement element, String labelName) {

		String xpath = "//label[text()='" + labelName + "']";
		report = WebUtility.accessWebUtility().clickElement(element.findElement(By.xpath(xpath)));

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Clicking done on label of " + labelName + " Smart folder  .. ", 1, "EQ",
				report, 1);

		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("label", element)) {
		// if (elem.getText().trim().equals(labelName)) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on label of " +
		// elem.getText() + " Smart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 :
		// 0, 1);
		// return;
		// }
		// }
	}

	// Code for INPUT tYPE

	public void editValue(WebElement Popelement, String datadojoobject, String name) {
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("input", Popelement))
		// {
		// if (null != elem.getAttribute("data-dojo-attach-point")
		// && elem.getAttribute("data-dojo-attach-point").equals(datadojoobject)
		// && elem.isDisplayed()) {
		// elem.click();
		// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Value Entered for
		// " + name + " field .. ", 1, "EQ",
		// WebUtility.accessWebUtility().setElementText(elem, name) == 1 ? 1 :
		// 0, 1);
		// return;
		// }
		// }
		WebElement elem = null;
		xpath = "input[data-dojo-attach-point='" + datadojoobject + "']";
		for (WebElement elem1 : Popelement.findElements(By.cssSelector(xpath))) {
			if (elem1.isDisplayed()) {
				// System.out.println("The Elem"+elem1.getTagName()
				// +elem1.getAttribute("class"));
				elem = elem1;
				elem.click();
				break;
			}
		}

		report = WebUtility.accessWebUtility().setElementText(elem, name);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Value Entered for  " + name + " field .. ", 1, "EQ", report,
				1);

	}

	// Code for Option type

	public void optionvalue(WebElement Popelement, String name) {
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("option", Popelement))
		// {
		// if (elem.getText().equals(name)) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Value Selected for " + elem.getText() + "
		// option .. ", 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
		// return;
		// }
		// }
		//
		// Popelement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		// System.out.println(Popelement.getText());
		// WebElement el =
		// Popelement.findElement(By.xpath("/.//option[text()='"+name+"']"));
		// el.click();

		for (WebElement elem : Popelement.findElements(By.tagName("option"))) {
			if (elem.getText().equals(name)) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Value Selected for  " + elem.getText() + " option .. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}

		}

	}

	public void clickonAddFilter(String filename) {
		if (filename.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				filename = filename.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + filename);
			} else {
				System.out.println("Code is running in Mac");
			}
		}
		this.objBrowser.objTLM.addReport("ALB [SmartFolder::clickonAddFilter] : Click on Add Filter ....", 1);

		// SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(1);
		//Navigator.navigateTo("FOLDERS");
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("Smart Folders");
		// this.selectoptionfromTaskDropDown("Folders/SmartFolders/List");

		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Drop Down button in header Section",
		// 1);
		// }
		// }
		// TODO: Check in Master need to do it as
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj()))
		// {
		// if (null != element.getAttribute("data-dojo-attach-point")
		// && element.getAttribute("data-dojo-attach-point").equals("upButton"))
		// {
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side
		// Up button in header Section", 1);
		// }
		// }

		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openSmartFolder(filename);

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("span",
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		// {
		// if (element.getText().equals("Post QC Filters (Applied in the order
		// shown)")) {
		// element.click();
		// break;
		// }
		// }
		// CLick on add button
		// report =
		// WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("ADDFILTERBUTTON"));
		Browser.getBrowserInstance().delay(3);
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addFilterButton");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Add Filter Button", 1, "EQ", report, 1);

		// WebElement element =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// WebUtility.accessWebUtility().selectPopupFormButton(element,
		// "button", "addFilterButton");

	}

	public void selectoptionfromTaskDropDown(String menuitem) {
		/*************************************************************
		 * <Click on drop down and select the required option on alert drop
		 * down.>
		 * 
		 * Parameter : "menuitem" = "Planner/Alerts/Alerts"
		 * 
		 * Calling :
		 * this.selectoptionfromAlertssDropDown("Planner/Alerts/Alerts");
		 *************************************************************/
		int flag = 0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Smart Folders")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag = 1;
						break;
					}
				}
				if (flag == 1)
					break;
			}
		}
	}

	// Class Braces

	/**
	 * #########################################################################
	 * #######################################################################
	 * This Api is used for adding the default parameter of Smart Folder
	 * ########
	 * ##################################################################
	 * #######################################################################
	 * 
	 * 
	 */
	/**
	 * Parameter Usage TreeMap<String, TreeMap<String, String[]>> outermap=new
	 * TreeMap<String, TreeMap<String,String[]>>(); // TreeMap<String,
	 * TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap
	 * <String,String[]>>(); TreeMap<String, String[]> inneMap1= new
	 * TreeMap<String, String[]>(); // inneMap1.put("QC", new String[]{
	 * "Material eXchange Format (MXF) Test Plan","Immediate","4"}); //
	 * inneMap1.put("Profile", new String[]{"Immediate"}); inneMap1.put("Move",
	 * new String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"Resolution,Date,Warnings,Errors"}); inneMap1.put("Copy", new String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_1"
	 * ,"Resolution,Date"}); // inneMap1.put("Execute Script",new
	 * String[]{"aaaa"}); inneMap1.put("Delete", new String[]{"aaaa"});
	 * inneMap1.put("Do Nothing", new String[]{"aaaa"}); // inneMap1.put(
	 * "Execute Script", new String[]{"Synchronous","100",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * ,"ASD"}); //// inneMap1.put("Execute Script", new
	 * String[]{"Asynchronous",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); // inneMap1.put("Correct", new String[]{"Interra",
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 * }); outermap.put("Perform these actions:", inneMap1); TreeMap<String,
	 * String[]> inneMap2= new TreeMap<String, String[]>(); inneMap2.put("PDF",
	 * new String[]{"With File","Flat View Report"}); inneMap2.put("XML", new
	 * String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_1"
	 * }); inneMap2.put("XLS", new String[]{
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\quar_3"
	 * ,"Summarized View Report"}); inneMap2.put("BVR", new String[]{"With File"
	 * }); outermap.put("Copy Report", inneMap2);
	 * 
	 * System.out.println("The value of the outermap  is     "+outermap); Usage
	 * : SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\watch_1"
	 * ,"Post QC");
	 */

	@SuppressWarnings("unused")
	public void addPrePostDefaultAction(TreeMap<String, TreeMap<String, String[]>> outermap, String FilePath,
			String filterType) {

		if (FilePath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				FilePath = FilePath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + FilePath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::Default Action] : This API is used to register Smart Folder with Default Action ..",
				1);
		
		if (master.UI_REST == "UI") {
		if (outermap.containsKey("VirtualSmartFolder")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Default Pre qc or post QC in Virtual Smart folder...",
					1);

			//
			Browser.getBrowserInstance().delay(1);
			Navigator.navigateTo("TASKS");
			Browser.getBrowserInstance().delay(1);
			Navigator.navigateTo("Virtual Smart Folders");

			Browser.getBrowserInstance().delay(2);
			SmartFolder.accessSmartFolder()
					.openVirtualSmartFolder(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);

			report = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Default Actions");
			this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Default Action button", 1, "EQ", report,
					1);

		}

		else {

			Navigator.navigateTo("PLANNER");
			Browser.getBrowserInstance().delay(1);
			Navigator.navigateTo("Smart Folders");
			Browser.getBrowserInstance().delay(1);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
			Browser.getBrowserInstance().delay(1);
			WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));

			SmartFolder.accessSmartFolder().openSmartFolder(FilePath);

			report = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Default Actions");
			this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Default Action button", 1, "EQ", report,
					1);
			Browser.getBrowserInstance().delay(9);
		}
		if (filterType.equals("Pre QC")) {
			this.clickonLabel(filterType);
		} else {
			this.clickonLabel(filterType);
		}
		// ADD the Plus button and Entering the value in it
		// TODO:Testing in default once
		this.addActionType(outermap, "SMARTFOLDERDEFAULTPERFORMACTION");
		// Adding Condition in the default parameter
		this.addingDefaultPerformCriteria(outermap, "SMARTFOLDERDEFAULTPERFORMACTION");
		// System.out.println("The Value has beeen entered in all");
		if (this.objBrowser.isAPIStepMarkPresent(1)) {
			return;
		}
		Browser.getBrowserInstance().delay(8);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addActionsButton");
		}
		
		else if (master.UI_REST == "REST") {

			
//			Logic To call API which get the criteria Schema
			
			String actionSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=actionschema";
			Response actionSchema = null;
			actionSchema = RestCall.accessRestCall().doGet(actionSchemaURL, null);
			String responseBody = actionSchema.getBody().asString();
			JSONParser parser = new JSONParser();
			JSONObject actionJson = null;
			try {
				actionJson = (JSONObject) parser.parse(responseBody);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			System.out.println("Action Schema Json >>>  " + actionJson);
			
			Map<String, String> actionKeyMap = this.buildKeyMapFromAction(actionJson);
			

//			// --- Move "Copy Report" under "Perform these actions:" without hard-coding subtype names ---
//			final String TARGET_OUTER = "Perform these actions:"; // parent key
//			final String NEW_INNER_KEY = "Copy Report";           // child key name
//			if(outermap.containsKey("Copy Report")) {
//			TreeMap<String, String[]> performMap =
//			        outermap.computeIfAbsent(TARGET_OUTER, k -> new TreeMap<>());
//
//			// Remove top-level "Copy Report" (avoid ConcurrentModificationException later)
//			TreeMap<String, String[]> copyReportMap = outermap.remove("Copy Report");
//
//			if (copyReportMap != null && !copyReportMap.isEmpty()) {
//			    // Expect exactly one subtype inside (e.g., "PDF" or "XLS" or "XML")
//			    Map.Entry<String, String[]> only = copyReportMap.entrySet().iterator().next();
//
//			    String subtype = only.getKey();      // e.g., "PDF"
//			    String[] options = only.getValue();  // e.g., ["With File","Detailed Report"]
//
//			    // Build ["<subtype>", ...options]
//			    String[] value;
//			    if (options != null && options.length > 0) {
//			        value = new String[1 + options.length];
//			        value[0] = subtype;
//			        System.arraycopy(options, 0, value, 1, options.length);
//			    } else {
//			        value = new String[]{subtype};
//			    }
//
//			    // Add it back under "Perform these actions:"
//			    performMap.put(NEW_INNER_KEY, value);
//			}
//			}

//			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(outermap);
			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(
				    outermap,
				    Collections.emptyMap(),
				    Collections.emptyMap(),
				    actionKeyMap,
				    Collections.emptyMap()
				);
			ArrayList<String> list=new ArrayList<String>();
			list.add(FilePath);
			org.json.JSONArray SFIds =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			String sfId_Local = SFIds.get(0).toString();
			System.out.println("Updated Map for Rest API  >> " + updatedMapForRestAPI);
			System.out.println("Original Map >> " + updatedMapForRestAPI);
			RestApiCaller.accessRestApiCaller().addPrePostDefaultAction_RestAPI(updatedMapForRestAPI, sfId_Local, filterType, null);
			
		}
		if (!(master.UI_REST == "UI")) {
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		SmartFolder.accessSmartFolder().openSmartFolder(FilePath);
		SmartFolder.accessSmartFolder().gotoSF_DefaultActions(filterType);
		}
		
		
		
	}

	public void gotoSF_DefaultActions(String filterType) {
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Default Actions");
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Default Action button", 1, "EQ", report,
				1);
		Browser.getBrowserInstance().delay(9);
		if (filterType.equals("Pre QC")) {
			this.clickonLabel(filterType);
		} else {
			this.clickonLabel(filterType);
		}
		
	}

	/**
	 * This is internal method call for adding the action type in the default
	 * parameters
	 */
	public void addActionType(TreeMap<String, TreeMap<String, String[]>> addingparameter, String formName) {

		Set<String> addinglist = new HashSet<String>();
		List<String> mainlist = new ArrayList<String>();
		if (addingparameter.containsKey("Perform these actions:")) {
			addinglist = addingparameter.get("Perform these actions:").keySet();
			System.out.println("The value under the adding list is    " + addinglist);

			for (String list : addinglist) {
				mainlist.add(list);
			}
		}
		if (addingparameter.containsKey("Copy Report")) {

			for (int i = 0; i < addingparameter.get("Copy Report").size(); i++) {
				mainlist.add("Copy Report");
			}
		}
		System.out.println("The Main List of the map is done by the time is    " + mainlist);

		// div[data-dojo-attach-point='actionswidgetdom']
		// div[class='wbPlusIcon']
		// Clicking on Adding button
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("div",
		// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
		// {
		// if (element.getAttribute("class") != null &&
		// element.getAttribute("class").equals("wbPlusIcon")) {
		for (int i = 1; i < mainlist.size(); i++) {
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(SmartFolderOR.getElement("PLUSICON_DEFAULTACTIONS"));
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the plus icon " + " .. ", 1, "EQ",
					report, 1);
		}
		// }
		// }
		int keyindex = 0;
		for (String s : mainlist) {
			int index = 0;
			int flag = 0;

			for (WebElement element : ElementParser.accessParser().getListOfElements("select",
					ElementParser.accessParser().processElementAsForm(formName).getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("actiontypeselect")) {
					if (index == keyindex) {
						List<WebElement> optionlist = new ArrayList<WebElement>();
						optionlist = ElementParser.accessParser().getListOfChildElements(element);
						for (WebElement optionElement : optionlist) {
							if (optionElement.getText().equals(s)) {
								TLM.accessTLM().addReport(
										" [ REPORT | Testcase ] : Clicking done on the drop down  "
												+ optionElement.getText() + " ....... ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(optionElement) == 1 ? 1 : 0,
										1);
								keyindex += 1;
								flag += 1;
								break;
							}
						}

					} else {
						index += 1;
						continue;
					}

				}
				if (flag == 1)
					break;
			}
		}
	}

	/**
	 * This is internal method call for adding the parameters in the default
	 * parameters
	 */
	public void addingDefaultPerformCriteria(TreeMap<String, TreeMap<String, String[]>> addingdefaultperformaction,
			String formName) {

		// WebElement formobj =
		// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
		// For QC operation

		if (addingdefaultperformaction.containsKey("Perform these actions:")) {
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("QC")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				// QC COde
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Entering the value for QC operation.... ",
						1);
				String qc[] = addingdefaultperformaction.get("Perform these actions:").get("QC");
				// for (WebElement ele :
				// ElementParser.accessParser().getListOfElements("input",
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
				// {
				// System.out.println("The value enter present is in " +
				// ele.getAttribute("value"));
				// if (null != ele.getAttribute("value") &&
				// ele.getAttribute("value").equals("....")) {
				// TLM.accessTLM().addReport(
				// " [ REPORT | Default Test Plan ] : Clicking done on the
				// Selecting Test Plan Button ..... .. ",
				// 1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1
				// ? 1 : 0, 1);
				// break;
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.clickElement(SmartFolderOR.getElement("BROWSETESTPLAN_DEFAULTACTION"));
				TLM.accessTLM().addReport(
						" [ REPORT | Default Action S/F ] : Clicking done on the Selecting Test Plan  Button ..... .. ",
						1, "EQ", report, 1);
				// }

				// Selecting Test Plan
				WebElement elementtitle = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				String version = qc[0];
				String[] testplanname = version.split(":");
				if (testplanname.length == 2) {
					SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0],
							testplanname[1]);
				} else {
					SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0]);
				}
				WebUtility.accessWebUtility().selectPopupFormButton(elementtitle, "ok");
				// Now Checking for Core per task and Priority

				if (qc.length == 2) {
					TLM.accessTLM()
							.addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of priority for QC .... ", 1);
					// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
					// "Priority:", "Combo", qc[1],
					// "Forward");
					xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + qc[1] + "']";
					WebUtilityNew.accessWebUtilityNew().clickElement(
							Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				}

				if (qc.length == 3) {
					TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of Core for QC .... ",
							1);
					// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
					// "Cores per task:", "Combo", qc[2],
					// "Forward");
					xpath = "//select[@data-dojo-attach-point='corespertask']//option[text()='" + qc[2] + "']";
					WebUtilityNew.accessWebUtilityNew().clickElement(
							Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

					TLM.accessTLM()
							.addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of priority for QC .... ", 1);

					// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
					// "Priority:", "Combo", qc[1],
					// "Forward");

					xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + qc[1] + "']";
					WebUtilityNew.accessWebUtilityNew().clickElement(
							Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

				}

			}

			// For pROFILE
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Profile")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Entering the Value for Profile  Value ",
						1);
				// Profile COde
				String profile[] = addingdefaultperformaction.get("Perform these actions:").get("Profile");

				if (profile.length == 0) {
					TLM.accessTLM()
							.addReport(" [ REPORT | DefaultSmartFolder ] :No Priority set for Profiling the file  ", 1);
				}
				if (profile.length > 0) {
					// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
					// "With priority:", "Combo",
					// profile[0], "Forward");
					xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + profile[0] + "']";
					WebUtilityNew.accessWebUtilityNew().clickElement(
							Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

				}

			}

			// For Process
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Process")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Entering the Value for Process Option ",
						1);
				// Profile COde
				String process[] = addingdefaultperformaction.get("Perform these actions:").get("Process");

				if (process.length == 0) {
					TLM.accessTLM()
							.addReport(" [ REPORT | DefaultSmartFolder ] :No Priority set for Profiling the file  ", 1);
				}
				if (process.length > 0) {
					// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
					// "With priority:", "Combo",
					// profile[0], "Forward");
					String executeScript[] = addingdefaultperformaction.get("Perform these actions:").get("Process");

					int flag = 0;
					WebUtility.accessWebUtility()
							.clickElement(SmartFolderOR.getDisplayedElement("OVERSELECT"));
					for (int i = 0; i < executeScript.length; i++) {

						xpath = "//div[@class='checkboxes']//label[text()='" + executeScript[i] + "']";
						report = WebUtility.accessWebUtility().clickElement(driver.findElement(By.xpath(xpath)));
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on  label of "
								+ executeScript[i] + " of virtual Smart folder  .. ", 1, "EQ", report, 1);

						flag += 1;

					}

				}

			}

			// For Move operation

			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Move")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				// Move COde
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Move Location........ ",
						1);
				String move[] = addingdefaultperformaction.get("Perform these actions:").get("Move");
				// for (WebElement el :
				// ElementParser.accessParser().getListOfElements("input",
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
				// {
				// if (null != el.getAttribute("placeholder")
				// && el.getAttribute("placeholder").equals("Move file to..."))
				// {
				// el.sendKeys(move[0]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the Location for
				// Move........ ", 1);
				// break;
				// }
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText((SmartFolderOR.getElement("MOVEPLACEHOLDER_DEFAULTACTION")), move[0]);
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Adding the Location for Move........ ", 1,
						"EQ", report, 1);

				if (move.length == 2) {
					int flag = 0;
					// for (WebElement el :
					// ElementParser.accessParser().getListOfElements("input",
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
					// {
					// if (null != el.getAttribute("placeholder")
					// && el.getAttribute("placeholder").equals("Move file
					// to...")) {
					// flag = 1;
					// continue;
					// }
					// if (null != el.getAttribute("value") &&
					// el.getAttribute("value").equals("Choose")
					// && flag == 1) {
					// TLM.accessTLM().addReport(
					// " [ REPORT | Testcase ] : Clicking done on label of " + "
					// Move Choose Button .. ",
					// 1, "EQ", WebUtility.accessWebUtility().clickElement(el)
					// == 1 ? 1 : 0, 1);
					// break;
					// }
					//
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getElement("MOVEPLACEHOLDER_CHOOSE_DEFAULTACTION"));

					SmartFolder.accessSmartFolder().fileConvention(move[1]);
				}

			}

			// For Copy
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Copy")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();

				// Copy COde
				String copy[] = addingdefaultperformaction.get("Perform these actions:").get("Copy");

				// for (WebElement el :
				// ElementParser.accessParser().getListOfElements("input",
				// formobj)) {
				// if (null != el.getAttribute("placeholder")
				// && el.getAttribute("placeholder").equals("Copy file to..."))
				// {
				// WebUtility.accessWebUtility().clickElement(el);
				// el.sendKeys(copy[0]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the Location for
				// Copy........ ", 1);
				// break;
				// }
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText((SmartFolderOR.getElement("COPYPLACEHOLDER_DEFAULTACTION")), copy[0]);
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Adding the Location for Move........ ", 1,
						"EQ", report, 1);
				if (copy.length == 2) {
					// int flag = 0;
					// for (WebElement el :
					// ElementParser.accessParser().getListOfElements("input",
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
					// {
					// if (null != el.getAttribute("placeholder")
					// && el.getAttribute("placeholder").equals("Copy file
					// to...")) {
					// flag = 1;
					// continue;
					// }
					// if (null != el.getAttribute("value") &&
					// el.getAttribute("value").equals("Choose")
					// && flag == 1) {
					// TLM.accessTLM().addReport(
					// " [ REPORT | Testcase ] : Clicking done on label of " + "
					// Copy Choose Button .. ",
					// 1, "EQ", WebUtility.accessWebUtility().clickElement(el)
					// == 1 ? 1 : 0, 1);
					// break;
					// }
					//
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getElement("COPYREPORTPLACEHOLDER_DEFAULTACTION"));
					SmartFolder.accessSmartFolder().fileConvention(copy[1]);
				}

			}

			// For Execute Script
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Execute Script")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				TLM.accessTLM()
						.addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Exceute Script........ ", 1);
				// Execute Script COde
				String execute[] = addingdefaultperformaction.get("Perform these actions:").get("Execute Script");
				// Mode:
				// Select Mode thorugh xpath
				xpath = "//option[@value='" + execute[0] + "']";
				report = WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Clicked on " + execute[0], 1, "EQ", report,
						1);
				// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
				// "Mode:", "Combo", execute[0], "Forward");

				if (execute[0].equalsIgnoreCase("Synchronous")) {
					// formobj =
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
					// for (WebElement ele :
					// ElementParser.accessParser().getListOfElements("input",
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
					// {
					// if (null != ele.getAttribute("data-dojo-attach-point")
					// &&
					// ele.getAttribute("data-dojo-attach-point").equals("executiontimeout"))
					// {
					// ele.sendKeys(execute[1]);
					// TLM.accessTLM().addReport(
					// " [ REPORT | DefaultSmartFolder ] :Adding the TimeOut for
					// Synchronus ........ ", 1);
					// }
					//
					// if (null != ele.getAttribute("data-dojo-attach-point")
					// &&
					// ele.getAttribute("data-dojo-attach-point").equals("scriptpath"))
					// {
					// ele.sendKeys(execute[2]);
					// TLM.accessTLM().addReport(
					// " [ REPORT | DefaultSmartFolder ] :Adding the Script Path
					// for Synchronous mode........ ",
					// 1);
					// }
					//
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("EXECUTIONTIMEOUT_EXECUTESCRIPT"), execute[1]);
					TLM.accessTLM().addReport(
							" [ REPORT | DefaultSmartFolder ] :Adding the TimeOut for Synchronus ........ ", 1, "EQ",
							report, 1);

					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("EXECUTIONPATH_EXECUTESCRIPT"), execute[2]);
					TLM.accessTLM().addReport(
							" [ REPORT | DefaultSmartFolder ] :Adding the Script Path for Synchronous mode ........ ",
							1, "EQ", report, 1);

					if (execute.length == 4) {
						// for (WebElement ele :
						// ElementParser.accessParser().getListOfElements("input",
						// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
						// {
						//
						// if (null !=
						// ele.getAttribute("data-dojo-attach-point")
						// &&
						// ele.getAttribute("data-dojo-attach-point").equals("scriptarguments"))
						// {
						// ele.sendKeys(execute[3]);
						// TLM.accessTLM().addReport(
						// " [ REPORT | DefaultSmartFolder ] :Adding the Script
						// Argument for Excution script........ ",
						// 1);
						// }
						// }
						report = WebUtilityNew.accessWebUtilityNew()
								.setElementText(SmartFolderOR.getElement("SCRIPTARGUMENTS_EXECUTESCRIPT"), execute[3]);
						TLM.accessTLM().addReport(
								" [ REPORT | DefaultSmartFolder ] :Adding the Script Argument for Excution script ........ ",
								1, "EQ", report, 1);
					}

				} else {
					// formobj =
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
					// for (WebElement ele :
					// ElementParser.accessParser().getListOfElements("input",
					// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
					// {
					//
					// if (null != ele.getAttribute("data-dojo-attach-point")
					// &&
					// ele.getAttribute("data-dojo-attach-point").equals("scriptpath"))
					// {
					// ele.sendKeys(execute[1]);
					// TLM.accessTLM().addReport(
					// " [ REPORT | DefaultSmartFolder ] :Adding the Script Path
					// for Asynchronus ........ ",
					// 1);
					// }
					//
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("EXECUTIONPATH_EXECUTESCRIPT"), execute[1]);
					TLM.accessTLM().addReport(
							" [ REPORT | DefaultSmartFolder ] :Adding the Script Path for ASynchronous mode ........ ",
							1, "EQ", report, 1);
					if (execute.length == 3) {

						// for (WebElement ele :
						// ElementParser.accessParser().getListOfElements("input",
						// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
						// {
						//
						// if (null !=
						// ele.getAttribute("data-dojo-attach-point")
						// &&
						// ele.getAttribute("data-dojo-attach-point").equals("scriptarguments"))
						// {
						// ele.sendKeys(execute[2]);
						// TLM.accessTLM().addReport(
						// " [ REPORT | DefaultSmartFolder ] :Adding the Script
						// Argument for Asynchronus script........ ",
						// 1);
						// }
						// }

						report = WebUtilityNew.accessWebUtilityNew()
								.setElementText(SmartFolderOR.getElement("SCRIPTARGUMENTS_EXECUTESCRIPT"), execute[2]);
						TLM.accessTLM().addReport(
								" [ REPORT | DefaultSmartFolder ] :Adding the Script Argument for Asynchronus script ........ ",
								1, "EQ", report, 1);

					}
				}
			}

			// For Delete
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Delete")) {
				// Delete COde

				xpath = "//option[@value='delete']";
				report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));

				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Delete........ ", 1,
						"EQ", report, 1);
			}

			// Do Nothing COde
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Do Nothing")) {

				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Do Nothing.........  ",
						1);
			}

			// For Post QC
			// For Correct
			if (addingdefaultperformaction.get("Perform these actions:").containsKey("Correct")) {
				// formobj =
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj();
				String correct[] = addingdefaultperformaction.get("Perform these actions:").get("Correct");

				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Correct........ ", 1);

				xpath = "//option[text()='" + correct[0] + "']";
				report = WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Clicked on " + correct[0], 1, "EQ", report,
						1);
				// for (WebElement ele :
				// ElementParser.accessParser().getListOfElements("select",
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
				// {
				// if (null != ele.getAttribute("data-dojo-attach-point")
				// &&
				// ele.getAttribute("data-dojo-attach-point").equals("library"))
				// {
				// List<WebElement> optionlist = new ArrayList<WebElement>();
				// optionlist =
				// ElementParser.accessParser().getListOfChildElements(ele);
				// for (WebElement e : optionlist) {
				// if (e.getText().equals(correct[0])) {
				// TLM.accessTLM().addReport(
				// " [ REPORT | Testcase ] : Clicking done on label of " +
				// e.getText()
				// + "...... .. ",
				// 1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ?
				// 1 : 0, 1);
				// break;
				// }
				// }
				// }
				// }

				// for (WebElement ele :
				// ElementParser.accessParser().getListOfElements("input",
				// ElementParser.accessParser().processElementAsForm(formName).getElementObj()))
				// {
				// if (null != ele.getAttribute("placeholder")
				// && ele.getAttribute("placeholder").equals("Copy corrected
				// content to..")) {
				// ele.sendKeys(correct[1]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the The path to
				// move for Copy Correct content to........ ",
				// 1);
				// break;
				// }
				//
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText((SmartFolderOR.getElement("CORRECT_DEFAULTACTION")), correct[1]);
				TLM.accessTLM().addReport(
						" [ REPORT | DefaultSmartFolder ] : Adding the The path to move for Copy Correct content to........ ",
						1, "EQ", report, 1);
			}
			if(addingdefaultperformaction.get("Perform these actions:").containsKey("Rename")) {
				
				xpath = "//option[@value='rename']";
				report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));

				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Rename........ ", 1,
						"EQ", report, 1);
				
				if (addingdefaultperformaction.get("Perform these actions:").get("Rename").length > 0) {
					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getElement("MOVEPLACEHOLDER_CHOOSE_DEFAULTACTION"));
					this.objBrowser.objTLM.addReport(
							"MESS :Clicked on choose button to open File Name convention popup..", 1, "EQ", report, 1);

					SmartFolder.accessSmartFolder().fileConvention(addingdefaultperformaction.get("Perform these actions:").get("Rename")[0]);
				}
				
			}

		}
		// This Code is used for copy report
		if (addingdefaultperformaction.containsKey("Copy Report")) {

			int keyindex1 = 0;
			int reporttemplateflag = 0;
			for (String s : addingdefaultperformaction.get("Copy Report").keySet()) {
				int index = 0;
				int flag = 0;
				for (WebElement element : ElementParser.accessParser().getListOfElements("select",
						ElementParser.accessParser().processElementAsForm(formName).getElementObj())) {
					if (null != element.getAttribute("data-dojo-attach-point")
							&& element.getAttribute("data-dojo-attach-point").equals("reportformat")) {
						if (index == keyindex1) {

							List<WebElement> optionlist = new ArrayList<WebElement>();
							optionlist = ElementParser.accessParser().getListOfChildElements(element);
							for (WebElement optionElement : optionlist) {
								if (optionElement.getText().equals(s)) {
									TLM.accessTLM().addReport(
											" [ REPORT | Testcase ] : Clicking done on the drop down  "
													+ optionElement.getText() + " ....... ",
											1, "EQ",
											WebUtility.accessWebUtility().clickElement(optionElement) == 1 ? 1 : 0, 1);
									String location[] = new String[] {};
									location = addingdefaultperformaction.get("Copy Report").get(s);

									// Content Location
									int reportadding = 0;
									int reportbreak = 0;
									if (location[0].equals("With File")) {
										for (WebElement e : ElementParser.accessParser().getListOfElements("label",
												ElementParser.accessParser().processElementAsForm(formName)
														.getElementObj())) {

											if (null != e.getAttribute("data-dojo-attach-point")
													&& e.getAttribute("data-dojo-attach-point")
															.equals("withfilechecklabel")) {
												if (reportadding == keyindex1) {

													// TODO:Verify the
													// functionality here
													// e.sendKeys(location[0]);
													TLM.accessTLM().addReport(
															" [ REPORT | Testcase ] : Clicking done on the With File    "
																	+ e.getAttribute("data-dojo-attach-point")
																	+ " ....... ",
															1, "EQ",
															WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0,
															1);
													keyindex1 += 1;
													flag += 1;
													break;
												} else {
													reportadding += 1;
												}
											}
										}
									} else {
										for (WebElement e : ElementParser.accessParser().getListOfElements("input",
												ElementParser.accessParser().processElementAsForm(formName)
														.getElementObj())) {

											if (null != e.getAttribute("placeholder")
													&& e.getAttribute("placeholder").equals("Report to location...")) {
												if (reportadding == keyindex1) {
													e.sendKeys(location[0]);
													TLM.accessTLM().addReport(
															" [ REPORT | DefaultSmartFolder ] :Adding the The path for Copy Repoort "
																	+ location[0] + "........ ",
															1);

													keyindex1 += 1;
													flag += 1;
													break;
												} else {
													reportadding += 1;
												}
											}
										}
									}

									// ###################################################################
									if (location.length == 2) {
										try {
											List<WebElement> selectList = ElementParser.accessParser()
													.getListOfElements("select", ElementParser.accessParser()
															.processElementAsForm(formName).getElementObj());

											for (int i = 0; i < selectList.size(); i++) {
												WebElement reporttem = selectList.get(i);
												if (null != reporttem.getAttribute("data-dojo-attach-point")
														&& reporttem.getAttribute("data-dojo-attach-point")
																.equals("reporttemplate")
														&& reporttem.isDisplayed()) {
													if (reporttemplateflag == 1) {
														reporttemplateflag = 0;
														continue;
													} else {
														// Report Template code
														List<WebElement> reporttemplte = new ArrayList<WebElement>();
														reporttemplte = null;
														reporttemplte = ElementParser.accessParser()
																.getListOfChildElements(reporttem);
														for (WebElement reporttemplteElement : reporttemplte) {
															if (reporttemplteElement.getText().equals(location[1])) {
																// reporttemplteElement.click();
																TLM.accessTLM().addReport(
																		" [ REPORT | Testcase ] : Clicking done on the drop down  "
																				+ reporttemplteElement.getText()
																				+ " ....... ",
																		1, "EQ",
																		WebUtility.accessWebUtility()
																				.clickElement(reporttemplteElement) == 1
																						? 1 : 0,
																		1);
																reporttemplateflag = 1;
																reportbreak = 1;

															}

														}
														if (reportbreak == 1) {
															break;
														}

													}
												}
											}
										} catch (Exception exception) {
										}

									}
								}

							}
						} else {
							index += 1;
							continue;
						}

					}
					if (flag == 1)
						break;
				}
			}

			// If Closes
		}

		// Method Close
	}

	/**
	 * #########################################################################
	 * ######################
	 * ###################################################
	 * ###############################################
	 */
	/**
	 * This APi is used to add pre or post qc default alerts with alerts
	 * 
	 * @param outermap
	 * @param AlertMap
	 * @param Path
	 * @param filterType
	 */
	public void addPrePostDefaultActionWithAlerts(TreeMap<String, TreeMap<String, String[]>> outermap,
			TreeMap<String, TreeMap<String, String[]>> AlertMap, String Path, String filterType) {

		if (Path.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				Path = Path.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + Path);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::Default Action] : This API is used to register Smart Folder in Default Action With Alerts..",
				1);
		this.objBrowser.setAPIStepMark(1);
		SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap, Path, filterType);
		registersmartFolderDefaultAlertsSection(AlertMap);
		Browser.getBrowserInstance().delay(6);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("addActionsButton");
		
//		WebElement element = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
//		WebUtility.accessWebUtility().selectPopupFormButton(element, "button", "addActionsButton");
	}

	/**
	 * This Api is used to Default Alert Sections this method is called in
	 * addPrePostDefaultActionWithAlerts
	 * 
	 * @param map
	 */
	public void registersmartFolderDefaultAlertsSection(TreeMap<String, TreeMap<String, String[]>> map) {
		
		int a = map.size();
		if (a > 1) {
			for (int i = 1; i < a; i++) {
				int flag = 0;
				for (WebElement e : ElementParser.accessParser().getListOfElements("div",
						ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTALERT").getElementObj())) {

					if (e.getAttribute("class") != null && e.getAttribute("class").equals("wbPlusIcon")
							&& e.isDisplayed()) {
						e.click();
						break;
					}
				}
			}
		}
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTALERT").getElementObj());
		int keyindex = 0;
		for (String s : map.keySet()) {
			int index = 0;
			int flag = 0;
			for (WebElement element : list) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("alertrow")) {
					if (index == keyindex) {
						List<WebElement> wb = ElementParser.accessParser().getListOfElements("table", element);
						for (WebElement tableobj : wb) {
							for (WebElement ele : ElementParser.accessParser().getListOfElements("ALL", tableobj)) {
								if (ele.getTagName().equals("option")) {
									if (ele.getText().equals(s)) {
										ele.click();
									}
								}
								if (ele.getTagName().equals("input")
										&& ele.getAttribute("data-dojo-attach-point") != null
										&& ele.getAttribute("data-dojo-attach-point").equals("configureBtn")) {
									ele.click();
									this.addingEmailTCPUDPHTTP(map.get(s));
									flag += 1;
									keyindex += 1;
									break;
								}

							}
						}

					} else {
						index += 1;
						continue;
					}
				}
				if (flag == 1)
					break;
			}
		}
	}

	// TODO:The Value has been done for the value to
	/*
	 * This Method is used to Click on Corresponding Radio Button of Test Plan
	 * Usage : Inside another method of class
	 */

	public void clickonRadioButtonTestPlan(WebElement wbObj, String value) {

		report = 0;
		WebUtility.accessWebUtility().clickElement(wbObj.findElement(By.xpath(".//select")));
		
		report = SuiteUtility.accessSuiteUtility().selectTextFromOptions(wbObj, "50");

		TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " + "Row per page 50 selected " + " .. ", 1, "EQ",
				report, 1);

		Browser.getBrowserInstance().delay(2);
		xpath = "//div[text()='" + value + "']";
		report = WebUtilityNew.accessWebUtilityNew()
				.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		TLM.accessTLM().addReport(" [ Smart Folders | clickonRadioButtonTestPlan] : "
				+ "Clicked on the radio button of the correspondng testplan " + " .. ", 1, "EQ", report, 1);

	}

	/**
	 * This method is used to get the Id of the smart folder registered from
	 * backend Api Call
	 */
	public TreeMap<String, String> smartFolderID() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		TreeMap<String, String> smartFolderDetail = new TreeMap<String, String>();

		try {
			String s = AdminBaton.execute("Planner.SmartFolders.getSmartFolders", new Vector()).toString();
			s = s.replace("[{", "");
			s = s.replace("}]", "");
			s = s.replace("\"", "");
			String[] splitarra = s.split(",");
			for (String e : splitarra) {
				Pattern pattern = Pattern.compile("(.*):(.*)");
				Matcher matcher = pattern.matcher(e);
				if (matcher.matches()) {
					if (matcher.group(2) == null || matcher.group(2) == "") {
						smartFolderDetail.put(matcher.group(1), "");
					} else {
						smartFolderDetail.put(matcher.group(1).trim(), matcher.group(2).trim());
					}

				}
			}
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return smartFolderDetail;

	}

	/**
	 * This method is used to delete the scan records for a deleted Smart Folder
	 * Immediately
	 */
	public int deleteScanRecord(TreeMap<String, String> map) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		int flag = 0;
		System.out.println("the value under the map " + map);
		if (map.isEmpty()) {
			TLM.accessTLM().addReport(
					" [ SmartFolder |deleteScanRecord]The map coming for Smart Folder Id is empty ......", 1);
			return flag;
		}
		Vector<String> vector = new Vector<String>();
		vector.add(map.get("id"));
		System.out.println("The value of the Vector   " + vector);
		try {
			AdminBaton.execute("Planner.SmartFolders.deleteScanRecords", vector);
			AdminBaton.execute("Planner.SmartFolders.deleteScanRecords", vector);
			flag = 1;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * *************************************************************************
	 * ***************************************************************** Edit
	 * Smart Folder API
	 * *********************************************************
	 * *****************
	 * ******************************************************************
	 */
	/**
	 * This Api is used to Edit already registered Smart Folder in Advance Mode
	 * with different criteria
	 * 
	 * @param outermap
	 *            TreeMap<String, TreeMap<String,String[]>> outermap= new
	 *            TreeMap<String, TreeMap<String,String[]>>(); TreeMap<String,
	 *            String[]> inneMap1= new TreeMap<String, String[]>();
	 *            TreeMap<String, String[]> inneMap4= new TreeMap<String,
	 *            String[]>(); inneMap4.put("Match Criteria :", new String[]{
	 *            "Match any of the following"}); outermap.put(
	 *            "Basic Information", inneMap4); inneMap1.put("Content", new
	 *            String[]{"Content Type","is not in" ,"Advanced Systems Format"
	 *            ,"AIFF" ,"Audio Video Interleaved File"});
	 *            inneMap1.put("Video", new String[]{"Number of Video tracks"
	 *            ,"between","10","30"}); inneMap1.put("File Properties", new
	 *            String[]{"External Essence","is not","false"});
	 *            inneMap1.put("Audio", new String[]{"Number of Audio tracks"
	 *            ,"between","5","10"}); outermap.put("Criteria selection:",
	 *            inneMap1); TreeMap<String, String[]> inneMap3= new
	 *            TreeMap<String, String[]>(); inneMap1.put("QC", new String[]{
	 *            "Material eXchange Format (MXF) Test Plan" ,"Immediate","4"});
	 *            inneMap3.put("Profile", new String[]{"Immediate"});
	 *            inneMap3.put("Move", new String[]{
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 *            ,"Resolution,Date,Warnings,Errors"}); inneMap3.put("Copy", new
	 *            String[]{
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_5"
	 *            ,"Resolution,Date"}); inneMap3.put("Execute Script", new
	 *            String[]{"Synchronous","100",
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_3"
	 *            ,"ASD"}); outermap.put("Perform these actions", inneMap3);
	 *            TreeMap<String, String[]> inneMap2= new TreeMap<String,
	 *            String[]>(); inneMap2.put("PDF", new String[]{"With File",
	 *            "Flat View Report"}); inneMap2.put("XML", new String[]{
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_1"
	 *            }); inneMap2.put("XLS", new String[]{
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\quar_3"
	 *            ,"Summarized View Report"}); inneMap2.put("BVR", new String[]{
	 *            "With File"}); outermap.put("Copy Report", inneMap2);
	 * 
	 *            Usage: editSmartFolderAdvancemode(outermap,
	 *            "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_2"
	 *            ,"Post");
	 * @return 
	 */

	@SuppressWarnings("unused")
	public String editSmartFolderAdvancemode(TreeMap<String, TreeMap<String, String[]>> outermap, String FilePath,
			String filterName) {
		if (FilePath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				FilePath = FilePath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + FilePath);
			} else {
				System.out.println("Code is running in Mac");
			}
		}

		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::editSmartFolderAdvancemode] : This Api is used to Edit Smart Folder in Advance mode ....",
				1);
		if (master.UI_REST == "UI") {
		if (outermap.containsKey("VirtualSmartFolder")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::addPrePostQC] : This Api is used to Add Pre qc or post QC in Virtual Smart folder...",
					1);

			Browser.getBrowserInstance().delay(1);
			Navigator.navigateTo("TASKS");
			Browser.getBrowserInstance().delay(1);
			Navigator.navigateTo("Virtual Smart Folders");

			SmartFolder.accessSmartFolder()
					.openVirtualSmartFolder(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);

			xpath = "//a[text()='" + filterName + "']";
			report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
			TLM.accessTLM().addReport(
					"[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  "
							+ filterName + "   .. ",
					1, "EQ", report, 1);

			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
		}
		else {

			gotoSmartFolderPage();
			SmartFolder.accessSmartFolder().openSmartFolder(FilePath);

			xpath = "//a[text()='" + filterName + "']";
			report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
			TLM.accessTLM().addReport(
					"[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  "
							+ filterName + "   .. ",
					1, "EQ", report, 1);
			/**
			 * This code is used to edit the button
			 */
			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
		}
		int total = 0;
		if (outermap.containsKey("Perform these actions")) {
			total = outermap.get("Perform these actions").size();
		}
		TreeMap<String, TreeMap<String, String[]>> outermap1 = deepCopy(outermap);

		/**
		 * Now checking the keys Present in the map so that the function can be
		 * performed
		 */
		if (outermap.containsKey("Basic Information")) {
			this.clickonLabel(outermap.get("Basic Information").get("Match Criteria :")[0]);
		}

		if (outermap.containsKey("Criteria selection:")) {
			int number = outermap.get("Criteria selection:").size();
			for (int i = 1; i <= number; i++) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + "plus icon of Critera Section " + " .. ", 1,
						"EQ",
						WebUtilityNew.accessWebUtilityNew()
								.clickElement(SmartFolderOR.getElement("PLUSICON_CRITERIA_ADVANCEMODE")) == 1 ? 1 : 0,
						1);
			}
			for (WebElement elem : driver
					.findElements(By.xpath("//div[@data-dojo-attach-point='criteriawidgetdom']//table"))) {
				List<WebElement> trlist = new ArrayList<WebElement>();
				trlist = elem.findElements(By.tagName("tr"));
				trlist.remove(0);
				for (WebElement rowElem : trlist) {
					for (String s : outermap.get("Criteria selection:").keySet()) {
						SmartFolder.accessSmartFolder().optionvalue(rowElem, s);
						try {
							this.editingConditionSmartFolderCriteriaSection(outermap.get("Criteria selection:"), s,
									rowElem);
						} catch (Exception e) {
							e.printStackTrace();
						}
						outermap.get("Criteria selection:").remove(s);
						break;

					}
				}
			}

		}

		if (outermap.containsKey("Copy Report")) {

			int list_size_before = 0;
			WebElement elem1 = SmartFolderOR.getElement(("SMARTFOLDER_EDIT_ACTION_WIDGETTABLE"));
			// for (WebElement elem1 :
			// driver.findElements(By.xpath("//div[@data-dojo-attach-point='actionswidgetdom']//table")))
			// {
			List<WebElement> trlist = new ArrayList<WebElement>();
			// if (null != elem1.getAttribute("data-dojo-attach-point")
			// &&
			// elem1.getAttribute("data-dojo-attach-point").equals("widgetstable"))
			// {
			trlist = elem1.findElements(By.tagName("tr"));
			list_size_before = trlist.size();
			// break;
			// }

			// }

			int number = outermap.get("Copy Report").size();
			// List<WebElement> elementplus = new ArrayList<WebElement>();
			// elementplus =
			// ElementParser.accessParser().getListOfElements("div",
			// ElementParser.accessParser()
			// .processElementAsForm("SMARTFOLDEREDITPERFORMTHESEACTION").getElementObj());
			for (int i = 1; i <= number; i++) {
				// for (WebElement elem : elementplus) {
				// if (elem.getAttribute("class") != null &&
				// elem.getAttribute("class").equals("wbPlusIcon")) {

				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ "plus icon of Perform these actions: Section " + " .. ",
								1, "EQ",
								WebUtilityNew.accessWebUtilityNew()
										.clickElement(SmartFolderOR
												.getElement("PLUSICON_PERFORMTHESEACTION_ADVANCEMODE")) == 1 ? 1 : 0,
								1);
				// break;
				// }
				// }
			}
			/**
			 * Now Using the total concept here for leaving the row
			 */
			trlist.clear();
			elem1 = SmartFolderOR.getElement(("SMARTFOLDER_EDIT_ACTION_WIDGETTABLE"));
			trlist = elem1.findElements(By.tagName("tr"));
			for (int i = 0; i < list_size_before; i++) {
				trlist.remove(0);
			}
			for (WebElement rowElem : trlist) {
				for (String s : outermap.get("Copy Report").keySet()) {
					SmartFolder.accessSmartFolder().optionvalue(rowElem, "Copy Report");
					SmartFolder.accessSmartFolder().optionvalue(rowElem, s);
					try {
						this.addingCopyReportParameter(outermap.get("Copy Report"), s, rowElem);
					} catch (Exception e) {
						e.printStackTrace();
					}
					outermap.get("Copy Report").remove(s);
					break;

				}
			}
		}

		if (outermap.containsKey("Perform these actions")) {
			int list_size_before = 0;
			List<WebElement> trlist = new ArrayList<WebElement>();
			WebElement elem1 = SmartFolderOR.getElement(("SMARTFOLDER_EDIT_ACTION_WIDGETTABLE"));
			trlist.clear();
			trlist = elem1.findElements(By.tagName("tr"));
			list_size_before = trlist.size();
			int number = outermap.get("Perform these actions").size();
			for (int i = 1; i <= number; i++) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ "plus icon of Perform these actions: Section " + " .. ",
								1, "EQ",
								WebUtilityNew.accessWebUtilityNew()
										.clickElement(SmartFolderOR
												.getElement("PLUSICON_PERFORMTHESEACTION_ADVANCEMODE")) == 1 ? 1 : 0,
								1);

			}
			// }
			WebElement elem = SmartFolderOR.getElement(("SMARTFOLDER_EDIT_ACTION_WIDGETTABLE"));
			// for (WebElement elem :
			// ElementParser.accessParser().getListOfElements("table",
			// ElementParser.accessParser()
			// .processElementAsForm("SMARTFOLDEREDITPERFORMTHESEACTION").getElementObj()))
			// {
			// List<WebElement> trlist = new ArrayList<WebElement>();
			// if (null != elem.getAttribute("data-dojo-attach-point")
			// &&
			// elem.getAttribute("data-dojo-attach-point").equals("widgetstable"))
			// {
			trlist = elem.findElements(By.tagName("tr"));
			// trlist.remove(0);

			// remove the above elements from the list
			for (int i = 0; i < list_size_before; i++) {
				trlist.remove(0);
			}
			for (WebElement rowElem : trlist) {
				for (String s : outermap.get("Perform these actions").keySet()) {
					SmartFolder.accessSmartFolder().optionvalue(rowElem, s);
					try {
						this.addingPerformTheseActionValue(outermap.get("Perform these actions"), s, rowElem);
					} catch (Exception e) {

						e.printStackTrace();
					}
					outermap.get("Perform these actions").remove(s);

					break;

				}
			}

		}
		
		/**
		 * Adding a code to save the condition
		 */
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("updateFilterButton");
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Clicking done on the Save button After Adding all the condition by the User.. ",
				1, "EQ", report, 1);
		}
		else if (master.UI_REST == "REST") {
			
			String actionSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=actionschema";
			Response actionSchema = null;
			actionSchema = RestCall.accessRestCall().doGet(actionSchemaURL, null);
			String responseBody = actionSchema.getBody().asString();
			JSONParser parser = new JSONParser();
			JSONObject actionJson = null;
			try {
				actionJson = (JSONObject) parser.parse(responseBody);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			String criteriaSchemaURL = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/ui/smartfolders/schemas?schema=criteriaschema";
			Response criteriaSchema = null;
			criteriaSchema = RestCall.accessRestCall().doGet(criteriaSchemaURL, null);
			String responseBody_criteria = criteriaSchema.getBody().asString();
			JSONParser parser_criteria = new JSONParser();
			JSONObject criteriaJson = null;
			try {
				criteriaJson = (JSONObject) parser_criteria.parse(responseBody_criteria);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}


			System.out.println("Action Schema Json >>>  " + actionJson);
			System.out.println("Criteria Schema Json >>>  " + criteriaJson);
			
			
			
			
			Map<String, String> criteriaKeyMap = this.buildKeyMapFromCriteria(criteriaJson);
			Map<String, String> criteriaValueMap = this.buildValueMapFromCriteria(criteriaJson);
			Map<String, String> actionKeyMap = this.buildKeyMapFromAction(actionJson);

//			// --- Move "Copy Report" under "Perform these actions:" without hard-coding subtype names ---
//						final String TARGET_OUTER = "Perform these actions:"; // parent key
//						final String NEW_INNER_KEY = "Copy Report";           // child key name
//
//						TreeMap<String, String[]> performMap =
//						        outermap.computeIfAbsent(TARGET_OUTER, k -> new TreeMap<>());
//
//						// Remove top-level "Copy Report" (avoid ConcurrentModificationException later)
//						TreeMap<String, String[]> copyReportMap = outermap.remove("Copy Report");
//
//						if (copyReportMap != null && !copyReportMap.isEmpty()) {
//						    // Expect exactly one subtype inside (e.g., "PDF" or "XLS" or "XML")
//						    Map.Entry<String, String[]> only = copyReportMap.entrySet().iterator().next();
//
//						    String subtype = only.getKey();      // e.g., "PDF"
//						    String[] options = only.getValue();  // e.g., ["With File","Detailed Report"]
//
//						    // Build ["<subtype>", ...options]
//						    String[] value;
//						    if (options != null && options.length > 0) {
//						        value = new String[1 + options.length];
//						        value[0] = subtype;
//						        System.arraycopy(options, 0, value, 1, options.length);
//						    } else {
//						        value = new String[]{subtype};
//						    }
//
//						    // Add it back under "Perform these actions:"
//						    performMap.put(NEW_INNER_KEY, value);
//						}
			
//			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(outermap);
			TreeMap<String, TreeMap<String, String[]>> updatedMapForRestAPI = this.updateMapKeysForRestCalls(
				    outermap,
				    criteriaKeyMap,
				    criteriaValueMap,
				    actionKeyMap,
				    Collections.emptyMap()
				);
			ArrayList<String> list=new ArrayList<String>();
			list.add(FilePath);
			org.json.JSONArray SFIds =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list);
			String sfId_Local = "";
			
			if (outermap.containsKey("VirtualSmartFolder")) {
				list.add(outermap.get("VirtualSmartFolder").get("NameVirtualSF")[0]);
				sfId_Local =  RestApiCaller.accessRestApiCaller().getListOfVirtualSmartFolderIDs(list).get(0).toString();
			}
			else {
				list.add(FilePath);
				sfId_Local =  RestApiCaller.accessRestApiCaller().getListOfSmartFolderIDs(list).get(0).toString();
			}
			
//			
			
			System.out.println("Updated Map for Rest API  >> " + updatedMapForRestAPI);
			System.out.println("Original Map >> " + updatedMapForRestAPI);
			Response response_UpdateFilters = RestApiCaller.accessRestApiCaller().updatePrePostFilters_RESTAPI(updatedMapForRestAPI,sfId_Local,  filterName, null);
			System.out.println("Status Line: " + response_UpdateFilters.getStatusLine());
			System.out.println("Body Line: " + response_UpdateFilters.getBody().asString());
			System.out.println("Response is >>>" + response_UpdateFilters.getStatusCode());
			int statusCode =  response_UpdateFilters.getStatusCode();
			if(statusCode == 200) {
				return "Filter updated successfully";
			}
			else {
				return "Unable to Update the filter";
			}
			}
		return "";
		}

	/**
	 * This is the internal method called in the value of editSmartFolder API
	 * for criteria Section
	 */

	public void editingConditionSmartFolderCriteriaSection(TreeMap<String, String[]> inneMap1, String Paramter,
			WebElement elemnet) {
		WebElement SuiteBatonPopUp = elemnet;
		if (Paramter.equalsIgnoreCase("Content")) {
			String content[] = inneMap1.get("Content");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, content[0]);

			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, content[1]);
			if(content[1].equals("between")) {
				
				String[] timeCode1 = content[2].split(":") ; 
				
				String[] timeCode2 = content[3].split(":") ; 
				
				String xp = "//div[@data-dojo-attach-point=\"timeCodeInput\"]//child::input[@type=\"text\"]";
				List<WebElement> elements = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
				int i = 0;
			
				for (WebElement e : elements) {
				    if (e.isDisplayed()) {
				        if (i >= 8) { // Start processing from the 8th element
				            e.click();
				            if (i < 12) { // For the 8th to 11th elements
				                e.sendKeys(timeCode1[i - 8]); // timeCode1 values (0 to 3)
				            } else { // For the 12th to 15th elements
				                e.sendKeys(timeCode2[i - 12]); // timeCode2 values (0 to 3)
				            }
				        }
				        i++;
				    }
				}
				
			}else {

			SmartFolder.accessSmartFolder().contenttypecheck(SuiteBatonPopUp, content);
			}
		}
		if (Paramter.equalsIgnoreCase("File Properties")) {
			String FileProperties[] = inneMap1.get("File Properties");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[0]);
			if (FileProperties[0].equals("External Essence")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[1]);
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[2]);
			}
			if (FileProperties[0].equals("File Name") || FileProperties[0].equals("File Path")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[1]);
				SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "textlineinput", FileProperties[2]);
			}
			if (FileProperties[0].equals("File Size")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[1]);
				if (FileProperties[1].equals("between")) {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", FileProperties[2]);
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput2", FileProperties[3]);
					SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[4]);
				} else {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", FileProperties[2]);
					SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, FileProperties[3]);
				}
			}
		}
		if (Paramter.equalsIgnoreCase("Audio")) {
			String Audio[] = inneMap1.get("Audio");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Audio[0]);
			if (Audio[0].equals("Number of Channels") || Audio[0].equals("Number of Audio tracks")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Audio[1]);
				if (Audio[1].equals("between")) {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", Audio[2]);
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput2", Audio[3]);
				} else {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", Audio[2]);
				}
			}
			if (Audio[0].equals("Sampling Rate") || Audio[0].equals("Audio Format")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Audio[1]);
				SmartFolder.accessSmartFolder().contenttypecheck(SuiteBatonPopUp, Audio);
			}
		}
		if (Paramter.equalsIgnoreCase("Video")) {
			String Video[] = inneMap1.get("Video");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Video[0]);
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Video[1]);
			if (Video[0].equals("Number of Video tracks")) {
				if (Video[1].equals("between")) {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", Video[2]);
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput2", Video[3]);
				} else {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", Video[2]);
				}
			} else if (Video[0].equals("Scanning Type")) {
				SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, Video[2]);

			} else if (!Video[0].equals("Number of Video tracks") || !Video[0].equals("Scanning Type")) {
				SmartFolder.accessSmartFolder().contenttypecheck(SuiteBatonPopUp, Video);
			}
		}

		// Adding QC options
		if (Paramter.equalsIgnoreCase("QC Options")) {
			String qcOption[] = inneMap1.get("QC Options");
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, qcOption[0]);
			SmartFolder.accessSmartFolder().optionvalue(SuiteBatonPopUp, qcOption[1]);
			if (qcOption[0].equals("Number of Warnings") || qcOption[0].equals("Number of Errors")) {
				if (qcOption[1].equals("between")) {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", qcOption[2]);
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput2", qcOption[3]);
				} else {
					SmartFolder.accessSmartFolder().editValue(SuiteBatonPopUp, "numericlineinput", qcOption[2]);
				}
			}

			if (qcOption[0].equals("Verification Result") || qcOption[0].equals("Errors")) {
				SmartFolder.accessSmartFolder().contenttypecheck(SuiteBatonPopUp, qcOption);
			}

		}

	}

	/**
	 * This is the internal method to add the Smart Folder Adding condition in
	 * Perform These Action
	 */
	public void addingPerformTheseActionValue(TreeMap<String, String[]> inneMap1, String parameter, WebElement e) {

		WebElement formobj = e;
		// For QC operation
		if (parameter.equalsIgnoreCase("QC")) {
			formobj = e;
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Entering the value for QC operation.... ", 1);
			String qc[] = inneMap1.get("QC");

			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(formobj.findElement(By.xpath("//input[@value='....']")));
			TLM.accessTLM().addReport(
					" [ REPORT | Default Test Plan ] : Clicking done on the Selecting Test Plan  Button ..... .. ", 1,
					"EQ", report, 1);

			// for (WebElement ele :
			// ElementParser.accessParser().getListOfElements("input", e)) {
			// System.out.println("The value enter present is in " +
			// ele.getAttribute("value"));
			// if (null != ele.getAttribute("value") &&
			// ele.getAttribute("value").equals("....")) {
			// TLM.accessTLM().addReport(
			// " [ REPORT | Default Test Plan ] : Clicking done on the Selecting
			// Test Plan Button ..... .. ",
			// 1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1
			// : 0, 1);
			// break;
			// }
			// }

			// Selecting Test Plan
			WebElement elementtitle = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Choose Test Plan");
			String version = qc[0];
			String[] testplanname = version.split(":");
			if (testplanname.length == 2) {
				SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0],
						testplanname[1]);
			} else {
				SmartFolder.accessSmartFolder().clickonRadioButtonTestPlan(elementtitle, testplanname[0]);
			}
			WebUtility.accessWebUtility().selectPopupFormButton(elementtitle, "ok");
			// Now Checking for Core per task and Priority
			if (qc.length == 2) {
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of priority for QC .... ",
						1);
				// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
				// "Priority:", "Combo", qc[1], "Forward");
				xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + qc[1] + "']";
				WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
			}

			if (qc.length == 3) {
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of Core for QC .... ", 1);
				// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
				// "Cores per task:", "Combo", qc[2],
				// "Forward");
				xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + qc[2] + "']";
				WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Setting value of priority for QC .... ",
						1);
				// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
				// "Priority:", "Combo", qc[1], "Forward");

				xpath = "//select[@data-dojo-attach-point='corespertask']//option[text()='" + qc[1] + "']";
				WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

			}

		}

		// For pROFILE
		if (parameter.equalsIgnoreCase("Profile")) {
			formobj = e;
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Entering the Value for Profile  Value ", 1);
			// Profile COde
			String profile[] = inneMap1.get("Profile");

			if (profile.length == 0) {
				TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :No Priority set for Profiling the file  ",
						1);
			}
			if (profile.length > 0) {
				xpath = "//select[@data-dojo-attach-point='preqcpriority']//option[text()='" + profile[0] + "']";
				WebUtilityNew.accessWebUtilityNew()
						.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
				// "With priority:", "Combo", profile[0],
				// "Forward");

			}

		}

		// For Move operation

		if (parameter.equalsIgnoreCase("Move")) {
			formobj = e;
			// Move COde
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Move Location........ ", 1);
			String move[] = inneMap1.get("Move");
			// for (WebElement el :
			// ElementParser.accessParser().getListOfElements("input", e)) {
			// if (null != el.getAttribute("placeholder")
			// && el.getAttribute("placeholder").equals("Move file to...")) {
			// el.sendKeys(move[0]);
			// TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ]
			// :Adding the Location for Move........ ",
			// 1);
			// break;
			// }
			// }
			report = WebUtilityNew.accessWebUtilityNew()
					.setElementText((SmartFolderOR.getElement("MOVEPLACEHOLDER_DEFAULTACTION")), move[0]);
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Adding the Location for Move........ ", 1,
					"EQ", report, 1);

			if (move.length == 2) {
				int flag = 0;
				// for (WebElement el :
				// ElementParser.accessParser().getListOfElements("input", e)) {
				// if (null != el.getAttribute("placeholder")
				// && el.getAttribute("placeholder").equals("Move file to..."))
				// {
				// flag = 1;
				// continue;
				// }
				// if (null != el.getAttribute("value") &&
				// el.getAttribute("value").equals("Choose") && flag == 1) {
				// TLM.accessTLM().addReport(
				// " [ REPORT | Testcase ] : Clicking done on label of " + "
				// Move Choose Button .. ", 1,
				// "EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1
				// : 0, 1);
				// break;
				// }
				//
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.clickElement(SmartFolderOR.getElement("MOVEPLACEHOLDER_CHOOSE_DEFAULTACTION"));

				SmartFolder.accessSmartFolder().fileConvention(move[1]);
			}

		}

		// For Copy
		if (parameter.equalsIgnoreCase("Copy")) {
			formobj = e;

			// Copy COde
			String copy[] = inneMap1.get("Copy");

			// for (WebElement el :
			// ElementParser.accessParser().getListOfElements("input", formobj))
			// {
			// if (null != el.getAttribute("placeholder")
			// && el.getAttribute("placeholder").equals("Copy file to...")) {
			// WebUtility.accessWebUtility().clickElement(el);
			// el.sendKeys(copy[0]);
			// TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ]
			// :Adding the Location for Copy........ ",
			// 1);
			// break;
			// }
			// }

			SmartFolderOR.getElement("COPYPLACEHOLDER_DEFAULTACTION");
			WebElement textelement = formobj.findElement(SmartFolderOR.locator1);
			report = WebUtilityNew.accessWebUtilityNew().setElementText((textelement), copy[0]);
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Adding the Location for Move........ ", 1,
					"EQ", report, 1);

			if (copy.length == 2) {
				int flag = 0;
				// for (WebElement el :
				// ElementParser.accessParser().getListOfElements("input", e)) {
				// if (null != el.getAttribute("placeholder")
				// && el.getAttribute("placeholder").equals("Copy file to..."))
				// {
				// flag = 1;
				// continue;
				// }
				// if (null != el.getAttribute("value") &&
				// el.getAttribute("value").equals("Choose") && flag == 1) {
				// TLM.accessTLM().addReport(
				// " [ REPORT | Testcase ] : Clicking done on label of " + "
				// Copy Choose Button .. ", 1,
				// "EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1
				// : 0, 1);
				// break;
				// }
				//
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.clickElement(SmartFolderOR.getElement("COPYREPORTPLACEHOLDER_DEFAULTACTION"));
				SmartFolder.accessSmartFolder().fileConvention(copy[1]);
			}

		}

		// For Excute Script
		if (parameter.equalsIgnoreCase("Execute Script")) {
			// formobj = e;
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Exceute Script........ ",
					1);
			// Execute Script COde
			String execute[] = inneMap1.get("Execute Script");
			// Mode:
			// WebUtility.accessWebUtility().editFormElementForLabel(formobj,
			// "Mode:", "Combo", execute[0], "Forward");

			xpath = "//option[@value='" + execute[0] + "']";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Clicked on " + execute[0], 1, "EQ", report, 1);

			if (execute[0].equalsIgnoreCase("Synchronous")) {

				// formobj = e;
				// for (WebElement ele :
				// ElementParser.accessParser().getListOfElements("input", e)) {
				// if (null != ele.getAttribute("data-dojo-attach-point")
				// &&
				// ele.getAttribute("data-dojo-attach-point").equals("executiontimeout"))
				// {
				// ele.sendKeys(execute[1]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the TimeOut for
				// Synchronus ........ ", 1);
				// }
				//
				// if (null != ele.getAttribute("data-dojo-attach-point")
				// &&
				// ele.getAttribute("data-dojo-attach-point").equals("scriptpath"))
				// {
				// ele.sendKeys(execute[2]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the Script Path for
				// Synchronous mode........ ",
				// 1);
				// }
				//
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText(SmartFolderOR.getElement("EXECUTIONTIMEOUT_EXECUTESCRIPT"), execute[1]);
				TLM.accessTLM().addReport(
						" [ REPORT | DefaultSmartFolder ] :Adding the TimeOut for Synchronus ........ ", 1, "EQ",
						report, 1);

				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText(SmartFolderOR.getElement("EXECUTIONPATH_EXECUTESCRIPT"), execute[2]);
				TLM.accessTLM().addReport(
						" [ REPORT | DefaultSmartFolder ] :Adding the Script Path for Synchronous mode ........ ", 1,
						"EQ", report, 1);

				if (execute.length == 4) {
					// for (WebElement ele :
					// ElementParser.accessParser().getListOfElements("input",
					// e)) {
					//
					// if (null != ele.getAttribute("data-dojo-attach-point")
					// &&
					// ele.getAttribute("data-dojo-attach-point").equals("scriptarguments"))
					// {
					// ele.sendKeys(execute[3]);
					// TLM.accessTLM().addReport(
					// " [ REPORT | DefaultSmartFolder ] :Adding the Script
					// Argument for Excution script........ ",
					// 1);
					// }
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("SCRIPTARGUMENTS_EXECUTESCRIPT"), execute[3]);
					TLM.accessTLM().addReport(
							" [ REPORT | DefaultSmartFolder ] :Adding the Script Argument for Excution script ........ ",
							1, "EQ", report, 1);
				}

			} else {
				// formobj = e;
				// for (WebElement ele :
				// ElementParser.accessParser().getListOfElements("input", e)) {
				//
				// if (null != ele.getAttribute("data-dojo-attach-point")
				// &&
				// ele.getAttribute("data-dojo-attach-point").equals("scriptpath"))
				// {
				// ele.sendKeys(execute[1]);
				// TLM.accessTLM().addReport(
				// " [ REPORT | DefaultSmartFolder ] :Adding the Script Path for
				// Asynchronus ........ ",
				// 1);
				// }
				// }
				report = WebUtilityNew.accessWebUtilityNew()
						.setElementText(SmartFolderOR.getElement("EXECUTIONPATH_EXECUTESCRIPT"), execute[1]);
				TLM.accessTLM().addReport(
						" [ REPORT | DefaultSmartFolder ] :Adding the Script Path for ASynchronous mode ........ ", 1,
						"EQ", report, 1);
				if (execute.length == 3) {

					// for (WebElement ele :
					// ElementParser.accessParser().getListOfElements("input",
					// e)) {
					//
					// if (null != ele.getAttribute("data-dojo-attach-point")
					// &&
					// ele.getAttribute("data-dojo-attach-point").equals("scriptarguments"))
					// {
					// ele.sendKeys(execute[2]);
					// TLM.accessTLM().addReport(
					// " [ REPORT | DefaultSmartFolder ] :Adding the Script
					// Argument for Asynchronus script........ ",
					// 1);
					// }
					// }
					report = WebUtilityNew.accessWebUtilityNew()
							.setElementText(SmartFolderOR.getElement("SCRIPTARGUMENTS_EXECUTESCRIPT"), execute[2]);
					TLM.accessTLM().addReport(
							" [ REPORT | DefaultSmartFolder ] :Adding the Script Argument for Asynchronus script ........ ",
							1, "EQ", report, 1);
				}
			}
		}

		// For Delete
		if (parameter.equalsIgnoreCase("Delete")) {
			// Delete COde
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Delete........ ", 1);
		}

		// Do Nothing COde
		if (parameter.equalsIgnoreCase("Do Nothing")) {

			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Do Nothing.........  ", 1);
		}

		if (parameter.equalsIgnoreCase("Process")) {
			formobj = e;

			String listOfVirtualFolders[] = inneMap1.get("Process");

			// this.SelectVirtualSmartFolders(e, listOfVirtualFolders);

			this.selectVirtualSmartFolderinDifferentProcessActions(listOfVirtualFolders, formobj);

		}

		// For Post QC
		// For Correct
		if (parameter.equalsIgnoreCase("Correct")) {
			// formobj = e;
			String correct[] = inneMap1.get("Correct");

			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Selected Value for Correct........ ", 1);
			xpath = "//option[text()='" + correct[0] + "']";
			report = WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Clicked on " + correct[0], 1, "EQ", report, 1);
			// for (WebElement ele :
			// ElementParser.accessParser().getListOfElements("select", e)) {
			// if (null != ele.getAttribute("data-dojo-attach-point")
			// && ele.getAttribute("data-dojo-attach-point").equals("library"))
			// {
			// List<WebElement> optionlist = new ArrayList<WebElement>();
			// optionlist =
			// ElementParser.accessParser().getListOfChildElements(ele);
			// for (WebElement e1 : optionlist) {
			// if (e1.getText().equals(correct[0])) {
			// TLM.accessTLM().addReport(
			// " [ REPORT | Testcase ] : Clicking done on label of " +
			// e.getText() + "...... .. ",
			// 1, "EQ", WebUtility.accessWebUtility().clickElement(e1) == 1 ? 1
			// : 0, 1);
			// break;
			// }
			// }
			// }
			// }

			// for (WebElement ele :
			// ElementParser.accessParser().getListOfElements("input", e)) {
			// if (null != ele.getAttribute("placeholder")
			// && ele.getAttribute("placeholder").equals("Copy corrected content
			// to..")) {
			// ele.sendKeys(correct[1]);
			// TLM.accessTLM().addReport(
			// " [ REPORT | DefaultSmartFolder ] :Adding the The path to move
			// for Copy Correct content to........ ",
			// 1);
			// break;
			// }
			//
			// }
			report = WebUtilityNew.accessWebUtilityNew()
					.setElementText((SmartFolderOR.getElement("CORRECT_DEFAULTACTION")), correct[1]);
			TLM.accessTLM().addReport(
					" [ REPORT | DefaultSmartFolder ] : Adding the The path to move for Copy Correct content to........ ",
					1, "EQ", report, 1);
		}

	}

	private void selectVirtualSmartFolderinDifferentProcessActions(String[] listOfVirtualFolders, WebElement rows) {
		int flag = 0;
		String xpath = "div[class='overSelect']";
		WebUtility.accessWebUtility().SelectElement_MouseOver(rows.findElement(By.cssSelector(xpath)));

		// WebElement el =
		// SmartFolderOR.getElement("")//TestplanOR.getElement("MULTISELECT");

		WebElement el = TestplanOR.getDisplayedElement("MULTISELECTCONTENTS");
		System.out.println(el.getText());

		for (int i = 0; i < listOfVirtualFolders.length; i++) {

			for (WebElement e : el.findElements(By.xpath(".//label"))) {
				if (e.getText().trim().equals(listOfVirtualFolders[i])) {

					report = WebUtilityNew.accessWebUtilityNew().clickElement(e);
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on  label of "
							+ listOfVirtualFolders[i] + " Smart folder  .. ", 1, "EQ", report, 1);

					flag += 1;

				}
			}
		}
		// if (flag == (listSmartfolders.length - 2)) {
		//
		// WebUtility.accessWebUtility().SelectElement_MouseOver(SmartFolderOR.getDisplayedElement("OVERSELECT"));
		// }

	}

	/***
	 * This is the code for Handling the value of copy Report
	 */

	public void addingCopyReportParameter(TreeMap<String, String[]> inneMap1, String parameter, WebElement e) {
		String location[] = new String[] {};
		location = inneMap1.get(parameter);
		if (location[0].equalsIgnoreCase("With File")) {
			xpath = "label[data-dojo-attach-point='withfilechecklabel']";
			report = WebUtilityNew.accessWebUtilityNew().clickElement(e.findElement(By.cssSelector(xpath)));
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the With File Lable ....... ", 1, "EQ",
					report, 1);
			// for (WebElement e1 :
			// ElementParser.accessParser().getListOfElements("label", e)) {
			//
			// if (null != e1.getAttribute("data-dojo-attach-point")
			// &&
			// e1.getAttribute("data-dojo-attach-point").equals("withfilechecklabel"))
			// {
			// TLM.accessTLM().addReport(
			// " [ REPORT | Testcase ] : Clicking done on the With File "
			// + e1.getAttribute("data-dojo-attach-point") + " ....... ",
			// 1, "EQ", WebUtility.accessWebUtility().clickElement(e1) == 1 ? 1
			// : 0, 1);
			// }
			//
			// }
		}
		// Add else Condition
		else {
			xpath = "input[placeholder='Report to location...']";

			report = WebUtilityNew.accessWebUtilityNew().setElementText(e.findElement(By.cssSelector(xpath)),
					location[0]);
			TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ] :Adding the The path for Copy Repoort "
					+ location[0] + "........ ", 1, "EQ", report, 1);
			// for (WebElement e1 :
			// ElementParser.accessParser().getListOfElements("input", e)) {
			//
			// if (null != e1.getAttribute("placeholder")
			// && e1.getAttribute("placeholder").equals("Report to
			// location...")) {
			// e1.sendKeys(location[0]);
			// TLM.accessTLM().addReport(" [ REPORT | DefaultSmartFolder ]
			// :Adding the The path for Copy Repoort "
			// + location[0] + "........ ", 1);
			//
			// }
			// }
		}
		// Now Adding for the dropdown case
		if (location.length == 2) {
			// xpath = "//select[@data-dojo-attach-point='reporttemplate']";
			List<WebElement> selectList = ElementParser.accessParser().getListOfElements("select", e);
			for (int i = 0; i < selectList.size(); i++) {
				WebElement reporttem = selectList.get(i);
				if (null != reporttem.getAttribute("data-dojo-attach-point")
						&& reporttem.getAttribute("data-dojo-attach-point").equals("reporttemplate")
						&& reporttem.isDisplayed()) {
					List<WebElement> reporttemplte = new ArrayList<WebElement>();
					reporttemplte = null;
					reporttemplte = ElementParser.accessParser().getListOfChildElements(reporttem);
					for (WebElement reporttemplteElement : reporttemplte) {
						if (reporttemplteElement.getText().equals(location[1])) {
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] : Clicking done on the drop down  "
											+ reporttemplteElement.getText() + " ....... ",
									1, "EQ",
									WebUtility.accessWebUtility().clickElement(reporttemplteElement) == 1 ? 1 : 0, 1);
						}

					}
				}
			}
		}

	}

	/**
	 * Code to Check the deep copy of the map
	 */
	public static TreeMap<String, TreeMap<String, String[]>> deepCopy(
			TreeMap<String, TreeMap<String, String[]>> original) {

		TreeMap<String, TreeMap<String, String[]>> copy = new TreeMap<String, TreeMap<String, String[]>>();
		for (Entry<String, TreeMap<String, String[]>> entry : original.entrySet()) {
			copy.put(entry.getKey(), new TreeMap<String, String[]>(entry.getValue()));
		}
		return copy;
	}

	/**
	 * #########################################################################
	 * #########################
	 * ################################################
	 * ###########################################################
	 */
	/**
	 * This API is used to Enable or disable the filter of PRE QC/Post QC
	 * Parameters Passed: 1.Path of the Smart Folder 2.filterName for which we
	 * need to Enable or Disable the filter 3.enable: "On" or "Off" 4.For the
	 * Filter Type ie is Post QC or Post QC Usage : enableDisableFilter(
	 * "\\\\192.168.4.41\\BatonGuiAutomation_SHARED\\BatonDump\\WatchDump\\play_2"
	 * ,"Request","Off","Post QC");
	 */
	public void enableDisableFilter(String path, String filterName, String enable, String filterType) {
		this.objBrowser.objTLM.addReport("ALB [SmartFolder::enableDisableFilter] : This Api is used to " + enable
				+ "   Smart Folder Filter in " + filterType + " ....", 1);

		SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
		Browser.getBrowserInstance().delay(5);
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (element.getText().equals("Post QC Filters (Applied in the order shown)")) {
				element.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		if (filterType.equals("Post QC")) {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("POSTQCFILTERLIST");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow(filterName, null) != -1) {
					objTable.getCellInstance(0, 0).click();
					break;

				}
			}

		} else {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("PREFILTERSLIST");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow(filterName, null) != -1) {
					objTable.getCellInstance(0, 0).click();
					break;

				}
			}
		}

		String buttonClick;
		if (enable.equalsIgnoreCase("On")) {
			buttonClick = "enableFilterButton";
		} else {
			buttonClick = "disableFilterButton";
		}

		for (WebElement element : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals(buttonClick)) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the "
								+ " Enable/Disable Button for the Requested Filter" + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				return;
			}
		}

	}

	/** This API is used to check whether the smart folder exists or not **/

	public boolean isSmartFolderExists(String smartFolder, int tab) {
		xpath = "//a[text()='" + smartFolder + "']";
		if (driver.findElement(By.id(xpath)).isDisplayed()) {
			return true;
		}

		return false;
		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("a", wb)) {
		// if (elem.getText().contains(smartFolder)) {
		// return true;
		// }
		// }
		// return false;
	}

	public void gotoWatchFolderPage() {
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Watch Folders")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}

	/**
	 * This Api is used to Edit the Particular Setting of the Smart Folder in
	 * the Basic mode or in Advance Mode
	 * 
	 * @Usage TreeMap<String, String> set=new TreeMap<String, String>();
	 *        TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> map=new
	 *        TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
	 *        set.put("Cores per task", "2"); set.put(
	 *        "Maximum number of parallel file transfer operations", "2");
	 *        set.put("Maximum number of parallel content info runs", "14");
	 *        set.put("Report naming convention",
	 *        "Resolution,Date,Warnings,Errors"); set.put("Ignore sub-folders"
	 *        ,"ON"); set.put(
	 *        "Execute pre-qc option after the file is fully written" ,"ON");
	 *        set.put("Retain Smart Folder structure","ON"); set.put(
	 *        "Ignore subfolder if error occurs during scanning","ON"); set.put(
	 *        "Perform remaining actions, if any action fails","ON");
	 *        System.out.println("The setting is that   "+set); TreeMap
	 *        <String,String> inneMap3=new TreeMap<String,String>(); TreeMap
	 *        <String,String> inneMap4=new TreeMap<String,String>(); TreeMap
	 *        <String,String> inneMap1=new TreeMap<String,String>(); TreeMap
	 *        <String,String> inneMap2=new TreeMap<String,String>();
	 *        inneMap3.put("For files","khdjhfd"); inneMap3.put("at","AT");
	 *        inneMap3.put("Auxiliary files","Auxilarry"); inneMap4.put(
	 *        "For files","For Fipfj"); inneMap4.put("at","AT2"); inneMap4.put(
	 *        "Auxiliary files","Auxilarry files in"); TreeMap<Integer,TreeMap
	 *        <String,String>>out=new TreeMap<Integer,TreeMap<String,String>>();
	 *        TreeMap<Integer,TreeMap<String,String>>out1=new
	 *        TreeMap<Integer,TreeMap<String,String>>(); out1.put(1,inneMap3);
	 *        out1.put(2,inneMap4);
	 * 
	 *        inneMap1.put("From", "14:00"); inneMap2.put("From","14:30");
	 *        inneMap1.put("To", "15:00"); inneMap2.put("To","15:30");
	 *        out.put(1, inneMap1); out.put(2,inneMap2); map.put(
	 *        "Scan smart folder between",out); map.put(
	 *        "Auxiliary Files(If any)",out1); System.out.println(
	 *        "The value under the map is    "+map);
	 */

	public void editSmartFolderSettings(String smartFolderPath, TreeMap<String, String> settingmap,
			TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> map) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::editSmartFolderSettings] : This Api is used to Edit  Advance mode Smart Folder Settings ....",
				1);
		if (smartFolderPath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				smartFolderPath = smartFolderPath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + smartFolderPath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		if (settingmap.containsKey("VirtualSmartFolder")) {

			Navigator.navigateTo("Virtual Smart Folders");

			SmartFolder.accessSmartFolder().openVirtualSmartFolder(settingmap.get("VirtualSmartFolder"));

			settingmap.remove("VirtualSmartFolder");

		}

		else {
			// SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
			// Browser.getBrowserInstance().delay(5);
			gotoSmartFolderPage();

			SmartFolder.accessSmartFolder().openSmartFolder(smartFolderPath);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		// Browser.getBrowserInstance().delay(5);
		/** Click on nav tab to open hide bar. **/
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("nav",
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		// break;
		// }
		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));
		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("li",
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		// {
		// if(element.getText().trim().equals("Settings")){
		// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on
		// Setting Page of " + " Smart folder .. ", 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
		// break;
		// }
		// }
		// Browser.getBrowserInstance().delay(1);
		// WebElement editelement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// outerloop: for (WebElement element :
		// ElementParser.accessParser().getListOfElements("button",
		// editelement)) {
		// if (null != element.getAttribute("class") &&
		// element.getAttribute("class").equals("editBtnEnabled")
		// && null != element.getAttribute("data-dojo-attach-point")
		// &&
		// element.getAttribute("data-dojo-attach-point").equals("editSettingsButton"))
		// {
		// TLM.accessTLM().addReport(
		// " [ REPORT | editSetting ] : Clicking done on Edit Setting Button " +
		// " Smart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1
		// : 0, 1);
		// break outerloop;
		// }
		// }
		// Browser.getBrowserInstance().delay(0.5);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSettingsButton");

		WebElement editelement = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		if (!settingmap.isEmpty()) {
			for (String key : settingmap.keySet()) {
				if (key.equalsIgnoreCase("Cores per task")) {
					// WebUtility.accessWebUtility().editFormElementForLabel(editelement,
					// key, "Combo",
					// settingmap.get(key), "Forward");
					xpath = "//select[@data-dojo-attach-point='editcorespertask']//option[text()='"
							+ settingmap.get(key) + "']";
					report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
					TLM.accessTLM().addReport(
							" [ REPORT | editSetting ] : Selecting the option in Core per task setting ", 1, "EQ",
							report, 1);
				} else if (key.equalsIgnoreCase("Maximum number of parallel file transfer operations")
						|| key.equalsIgnoreCase("Maximum number of parallel content info runs")) {
					String s = null;
					if (key.equalsIgnoreCase("Maximum number of parallel file transfer operations")) {
						s = "editparalleloperations";
					} else {
						s = "editparallelcontentinfo";
					}
					editinputvalue(key, s, settingmap.get(key));
				} else if (key.equalsIgnoreCase("Master file type")) {
					String s = null;
					if (settingmap.get(key).equals("CPL")) {
						String xpath = "//label[@for='cplfile']";
						report = WebUtilityNew.accessWebUtilityNew().clickElement(
								Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

						this.objBrowser.objTLM.addReport("MESS :Clicked on CPL radio button", 1, "EQ", report, 1);
					} else {
						String xpath = "//label[@for='pklfile']";
						report = WebUtilityNew.accessWebUtilityNew().clickElement(
								Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

						this.objBrowser.objTLM.addReport("MESS :Clicked on CPL radio button", 1, "EQ", report, 1);
					}

				}

				else if (key.equalsIgnoreCase("Report naming convention")) {
					// outerloop: for (WebElement element :
					// ElementParser.accessParser().getListOfElements("input",
					// editelement)) {
					// if (null != element.getAttribute("value") &&
					// element.getAttribute("value").equals("Choose")) {
					// TLM.accessTLM().addReport(
					report = WebUtilityNew.accessWebUtilityNew()
							.clickElement(SmartFolderOR.getDisplayedElement("FILENAMECONVENTIONBUTTON"));

					this.objBrowser.objTLM.addReport(
							"MESS :Clicked on choose button to open File Name convention popup..", 1, "EQ", report, 1);
					// Made a change here for fileConventionforSetiiong
					SmartFolder.accessSmartFolder().fileConventionforSetiiong(settingmap.get(key));
					// break outerloop;
					// }
					// }

				} else if (key.equalsIgnoreCase("Depth level to traverse sub folders")) {

					WebElement elem = SmartFolderOR.getDisplayedElement("IGNORESUBFOLDER");
					this.objBrowser.objTLM.addReport(
							"MESS :Setting text in the Depth level to traverse sub folders setting", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().setElementText(elem,
									settingmap.get("Depth level to traverse sub folders")),
							1);
				}
				// WebElement elem=null;
				// WebElement el=null;
				// WebElement elem1=null;
				// JavascriptExecutor executor;
				else if (key.equals("with main file regex")) {
					WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By
							.xpath("//th[normalize-space(text())='Consider folder as package']//following::input[2]"));
					WebUtility.accessWebUtility().setElementText(elem, settingmap.get(key));
				} else if (key.equals("For files")) {
					WebElement elem = SuiteUtility.accessSuiteUtility().getSpanElement("For files");
					WebElement el = elem.findElement(By.xpath(".//following::input[2]"));
					WebUtility.accessWebUtility().setElementText(el, settingmap.get(key));
				} else if (key.equals("Related files")) {
					WebElement elem = SuiteUtility.accessSuiteUtility().getSpanElement("Related files");
					WebElement el = elem.findElement(By.xpath(".//following::input[2]"));
					WebUtility.accessWebUtility().setElementText(el, settingmap.get(key));
				} else if (key.equals("Media content")) {
					WebElement elem1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(key);
					Browser.getBrowserInstance().delay(2);
					JavascriptExecutor executor;
					executor = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
					executor.executeScript("arguments[0].click();", elem1);
				} else if (key.equals("check for days")) {
					WebElement elem1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(settingmap.get(key));
					JavascriptExecutor executor;
					executor = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
					executor.executeScript("arguments[0].click();", elem1);
				} else if (key.equals("Locate Original Packages")) {
					WebElement elem1 = SuiteUtility.accessSuiteUtility()
							.getCheckBoxAfterText("Locate Original Packages");
					Browser.getBrowserInstance().delay(2);
					JavascriptExecutor executor;
					executor = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
					executor.executeScript("arguments[0].click();", elem1);
				} else if (key.equals("Enable file operations for Supplemental Package only")) {
					WebElement elem = SuiteUtility.accessSuiteUtility()
							.getSpanElement("Enable file operations for Supplemental Package only");
					WebElement el = elem.findElement(By.xpath(".//following::div[@class='sliderbutton_red round']"));
					WebUtility.accessWebUtility().clickElement(el);
				} else {
					editlabelvalue(key, settingmap.get(key));

				}

			}
		}

		if (!map.isEmpty()) {
			if (map.containsKey("Related Files(If any)")) {
				// Getting the size of the inner map
				int size = map.get("Auxiliary Files(If any)").size();
				if (size > 1) {
					for (int i = 1; i < size; i++) {
						for (WebElement e : ElementParser.accessParser().getListOfElements("span", editelement)) {
							if (null != e.getAttribute("data-dojo-attach-point")
									&& e.getAttribute("data-dojo-attach-point").equals("iconNode")) {

								TLM.accessTLM().addReport(
										" [ REPORT | editSetting ] : Clicking done on plus button for Auxiliary files    "
												+ " Smart folder  .. ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}

				}
				for (WebElement rowputting : ElementParser.accessParser().getListOfElements("div",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (null != rowputting.getAttribute("data-dojo-attach-point") && rowputting
							.getAttribute("data-dojo-attach-point").equals("editAuxiliaryFilesSmartFolder")) {
						for (WebElement t : ElementParser.accessParser().getListOfElements("table", rowputting)) {
							List<WebElement> trlist = new ArrayList<WebElement>();
							trlist = t.findElements(By.tagName("tr"));
							Table objTable = new Table(t);
							try {
								for (WebElement rowElem : trlist) {
									for (Integer innerkey : map.get("Auxiliary Files(If any)").keySet()) {
										addingauxilary(map.get("Auxiliary Files(If any)").get(innerkey), rowElem);
										map.get("Auxiliary Files(If any)").remove(innerkey);
										break;
									}
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}
				}
			}

			if (map.containsKey("Related Files(If any)")) {
				// Getting the size of the inner map
				int size = map.get("Related Files(If any)").size();
				if (size > 1) {
					for (int i = 1; i < size; i++) {
						for (WebElement e : ElementParser.accessParser().getListOfElements("span", editelement)) {
							if (null != e.getAttribute("data-dojo-attach-point")
									&& e.getAttribute("data-dojo-attach-point").equals("iconNode")) {

								TLM.accessTLM().addReport(
										" [ REPORT | editSetting ] : Clicking done on plus button for Related Files(If any)    "
												+ " Smart folder  .. ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}

				}
				for (WebElement rowputting : ElementParser.accessParser().getListOfElements("div",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (null != rowputting.getAttribute("data-dojo-attach-point") && rowputting
							.getAttribute("data-dojo-attach-point").equals("editAuxiliaryFilesSmartFolder")) {
						for (WebElement t : ElementParser.accessParser().getListOfElements("table", rowputting)) {
							List<WebElement> trlist = new ArrayList<WebElement>();
							trlist = t.findElements(By.tagName("tr"));
							Table objTable = new Table(t);
							try {
								for (WebElement rowElem : trlist) {
									for (Integer innerkey : map.get("Related Files(If any)").keySet()) {
										addingauxilary(map.get("Related Files(If any)").get(innerkey), rowElem);
										map.get("Related Files(If any)").remove(innerkey);
										break;
									}
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}
				}
			}

			if (map.containsKey("Scan smart folder between")) {
				int size = map.get("Scan smart folder between").size();
				if (size > 1) {
					for (int i = 1; i < size; i++) {
						int flag = 0;
						for (WebElement e : ElementParser.accessParser().getListOfElements("ALL", editelement)) {
							if (e.getText().equals("Scan smart folder between")) {
								flag = 1;
							}
							if (null != e.getAttribute("class") && e.getAttribute("class").equals("wbPlusIcon")
									&& flag == 1) {
								TLM.accessTLM().addReport(
										" [ REPORT | editSetting ] : Clicking done on plus button for     "
												+ " Scan smart folder between  .. ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}
				}

				for (WebElement rowputting : ElementParser.accessParser().getListOfElements("div",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (null != rowputting.getAttribute("data-dojo-attach-point") && rowputting
							.getAttribute("data-dojo-attach-point").equals("editFromTimeSlotsSmartFolder")) {
						for (WebElement t : ElementParser.accessParser().getListOfElements("table", rowputting)) {
							List<WebElement> trlist = new ArrayList<WebElement>();
							trlist = t.findElements(By.tagName("tr"));
							Table objTable = new Table(t);
							try {
								for (WebElement rowElem : trlist) {
									for (Integer innerkey : map.get("Scan smart folder between").keySet()) {
										addingscan(map.get("Scan smart folder between").get(innerkey), rowElem);
										map.get("Scan smart folder between").remove(innerkey);
										break;
									}
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}
				}
			}
		}
		// editelement =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSettingsButton");
		TLM.accessTLM().addReport(
				" [ REPORT | editSetting ] : Clicking on the Save button for the edit setting page in the Smart Folder.........",
				1, "EQ", report, 1);
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("button",
		// editelement)) {
		// if (null != elem.getAttribute("data-dojo-attach-point")
		// &&
		// elem.getAttribute("data-dojo-attach-point").equals("saveSettingsButton"))
		// {
		// TLM.accessTLM().addReport(
		// " [ REPORT | editSetting ] : Clicking on the Save button for the edit
		// setting page in the Smart Folder.........",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 :
		// 0, 1);
		// break;
		// }
		// }

	}

	public void NavigateToSmartFolderSettings(String smartFolderPath) {

		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SmartFolder.accessSmartFolder().openSmartFolder(smartFolderPath);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));

	}

	public void NavigateToVirtualSmartFolderSettings(String VirtualSmartFolderName) {

		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("Virtual Smart Folders");
		Browser.getBrowserInstance().delay(2);
		SmartFolder.accessSmartFolder().openVirtualSmartFolder(VirtualSmartFolderName);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_SETTINGS"));

	}

	// Adding internal method for setting Edit

	public void editinputvalue(String key, String dataDojoobject, String value) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::editvalue] : This Api is used to edit value for the correspondednt label for edit setting  "
						+ key + "  ....",
				1);

		// WebElement element =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// for (WebElement e :
		// ElementParser.accessParser().getListOfElements("input", element)) {
		// if (null != e.getAttribute("data-dojo-attach-point")
		// && e.getAttribute("data-dojo-attach-point").equals(dataDojoobject)) {
		//
		// TLM.accessTLM().addReport(
		// " [ REPORT | editSetting ] : Editting the value for the
		// corressponding " + key
		// + " key in the SettingSmart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().setElementText(e, value) == 1
		// ? 1 : 0, 1);
		// break;
		//
		// }
		// }
		//
		xpath = "//input[@data-dojo-attach-point='" + dataDojoobject + "']";
		report = WebUtilityNew.accessWebUtilityNew().setElementText(driver.findElement(By.xpath(xpath)), value);
		TLM.accessTLM().addReport(" [ REPORT | editSetting ] : Editting the value for the corressponding   " + key
				+ "  key in the SettingSmart folder  .. ", 1, "EQ", report, 1);
	}

	// Adding internal method for the label handling in the edit smart folder
	// setting

	public void editlabelvalue(String key, String value) {

		// xpath =
		// "//th[normalize-space(text())='"+key+"']//following::label[1]";

		// th[normalize-space(text())='Perform remaining actions, if any action
		// fails']//following::label[1]

		xpath = "//th[normalize-space(text())=\"" + key.trim() + "\"]//following::label[1]";
		WebElement elem = driver.findElement(By.xpath(xpath));

		if (elem.isSelected() && value.equals("ON")) {

			this.objBrowser.objTLM.addReport(
					"ALB [SmartFolder::editvalue] : The Label is already checked in for the corressponding   " + key
							+ "  ....",
					1);
		} else {
			try {
				TLM.accessTLM().addReport(
						" [ REPORT | editSetting ] : Click on corressonding label name     " + key
								+ "  key in the SettingSmart folder  .. ",
						1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem) == 1 ? 1 : 0, 1);
			} catch (Exception e) {
				this.objBrowser.objTLM.addReport(
						"ALB [SmartFolder::editvalue] : Label not found for the corressponding   " + key + "  ....", 1,
						"EQ", 0, 1);
			}
		}

		// this.objBrowser.objTLM.addReport(
		// "ALB [SmartFolder::editvalue] : This Api is used to edit value for
		// the correspondednt label for edit setting "
		// + key + " ....",
		// 1);
		// WebElement element =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		// int flag = 0;
		// for (WebElement e :
		// ElementParser.accessParser().getListOfElements("ALL", element)) {
		// if (e.getText().trim().equals(key)) {
		// flag = 1;
		// }
		// if (e.getTagName().equals("label") && flag == 1 && e.isDisplayed()) {
		// if (e.isSelected() && value.equals("ON")) {
		// this.objBrowser.objTLM.addReport(
		// "ALB [SmartFolder::editvalue] : The Label is already checked in for
		// the corressponding "
		// + key + " ....",
		// 1);
		// return;
		// } else {
		// TLM.accessTLM().addReport(
		// " [ REPORT | editSetting ] : Click on corressonding label name " +
		// key
		// + " key in the SettingSmart folder .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0,
		// 1);
		// return;
		// }
		// }
		// }
		// this.objBrowser.objTLM.addReport(
		// "ALB [SmartFolder::editvalue] : Label not found for the
		// corressponding " + key + " ....", 1, "EQ", 0,
		// 1);
	}

	// Adding method for Auxillary files code
	public void addingauxilary(TreeMap<String, String> auxmap, WebElement element) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::editvalue] : This Api is used to edit value for the correspondednt Auxillary Files any    ....",
				1);
		if (auxmap.containsKey("For files")) {
			WebUtility.accessWebUtility().editFormElementForLabel(element, "For files", "Edit", auxmap.get("For files"),
					"Forward");

		}
		if (auxmap.containsKey("Auxiliary files")) {
			WebUtility.accessWebUtility().editFormElementForLabel(element, "Auxiliary files", "Edit",
					auxmap.get("Auxiliary files"), "Forward");

		}
		if (auxmap.containsKey("at")) {
			WebUtility.accessWebUtility().editFormElementForLabel(element, "at", "Edit", auxmap.get("at"), "Forward");

		}
	}

	// Adding method for the Scan smart folder between
	public void addingscan(TreeMap<String, String> auxmap, WebElement element) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::editvalue] : This Api is used to edit value for the Scan smart folder between any    ....",
				1);

		if (auxmap.containsKey("Day")) {
			// SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(auxmap.get("Day"));
			String xpath = ".//*[normalize-space(text())='" + auxmap.get("Day")
					+ "']//preceding::input[@type='checkbox'][1]";
			WebElement elem = element.findElement(By.xpath(xpath));
			int state = 1;
			if ((!elem.isSelected() && state == 1) || (elem.isSelected() && state == 0)) {
				Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
				action.moveToElement(elem).click().perform();
				System.out.println("IS SELECTED?: " + elem.isSelected());
				TLM.accessTLM().addReport("Check box set.", 1, "EQ", 1, 1);
			} else {
				System.out.println("IS SELECTED?: " + elem.isSelected());
				elem.click();
				elem.click();
				TLM.accessTLM().addReport("Double clicked. Check box set", 1, "EQ", 1, 1);
			}
			// SuiteUtility.accessSuiteUtility()
			// .setCheckBox(element.findElement(By.xpath(xpath)), 1);
		}
		if (auxmap.containsKey("From")) {
			String xpath = ".//*[normalize-space(text())='From']//following::input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')][1]";
			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.xpath(xpath)),
					auxmap.get("From"));
			// WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("From"),
			// auxmap.get("From"));
			// WebUtility.accessWebUtility().editFormElementForLabel(element,
			// "From", "Edit", auxmap.get("From"),
			// "Forward");
		}
		if (auxmap.containsKey("To")) {
			String xpath = ".//*[normalize-space(text())='To']//following::input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')][1]";
			WebUtilityNew.accessWebUtilityNew().setElementText(element.findElement(By.xpath(xpath)), auxmap.get("To"));
			// WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("To"),
			// auxmap.get("To"));
			// WebUtility.accessWebUtility().editFormElementForLabel(element,
			// "To", "Edit", auxmap.get("To"), "Forward");
		}

	}

	/**
	 * This is the method overloading case
	 */
	public void clickonRadioButtonTestPlan(WebElement wbObj, String value, String version) {
		int flag = 0;
		// Adding the code to change the pop up test plan count from 12 to 50

		report = 0;
//		for (WebElement text : wbObj.findElements(By.tagName("option"))) {
//			if (text.getText().equals("50")) {
//				report = WebUtilityNew.accessWebUtilityNew().clickElement(text);
//			}
//		}
		
		WebUtility.accessWebUtility().clickElement(wbObj.findElement(By.xpath(".//select")));
		
		report = SuiteUtility.accessSuiteUtility().selectTextFromOptions(wbObj, "50");

		TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " + "Row per page 50 selected " + " .. ", 1, "EQ",
				report, 1);

		// for (WebElement element :
		// ElementParser.accessParser().getListOfElements("option", wbObj)) {
		// if (element.getText().equals("50")) {
		// TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " +
		// "Row per page 50 selected " + " .. ",
		// 1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1
		// : 0, 1);
		// break;
		// }
		// }

		Browser.getBrowserInstance().delay(1);

		wbObj = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wbObj)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						if (ele.getText().equalsIgnoreCase(value)) {
							try {
								int row = objTable.getRowCount();
								int col = objTable.getColCountOfRow(row - 1);
								for (int i = 0; i < row; i++) {
									for (int j = 0; j < col; j++) {
										for (WebElement elem2 : objTable.getElementObjListOfCell(i, j)) {
											boolean select = false;
											if (elem2.getTagName().equals("input")
													&& elem2.getAttribute("type").equals("radio")) {

												TLM.accessTLM().addReport(
														" [ Folders | Click on Radio Button ] : "
																+ "Clicking done on the " + elem2.getAttribute("type")
																+ " .. ",
														1, "EQ",
														WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0,
														1);

												flag = 1;
												select = elem2.isSelected();
												System.out.println("The value of select is   " + select);
												if (select == false) {
													TLM.accessTLM().addReport(
															" [ REPORT | Testcase ] : Clicking done on Second Time for  label of "
																	+ " Test Plan  .. ",
															1, "EQ",
															WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1
																	: 0,
															1);

												}
											}

											if (elem2.getTagName().equals("span") && elem2.getAttribute("role") != null
													&& elem2.getAttribute("role").equals("option")
													&& elem2.getText().equals("Select Version")) {
												elem2.click();
												WebElement versionitem = ElementParser.accessParser()
														.processElementAsForm("ALERT_MENU_POPUP").getElementObj();
												for (WebElement e : ElementParser.accessParser().getListOfElements("td",
														versionitem)) {
													System.out.println(
															"The value entered in the value is    " + e.getText());
													if (e.getText().equals(version)) {
														TLM.accessTLM().addReport(
																" [ REPORT | Testcase ] : Clicking on the version of the  "
																		+ " Test Plan  .. ",
																1, "EQ",
																WebUtility.accessWebUtility().clickElement(e) == 1 ? 1
																		: 0,
																1);

														return;
													}

												}
											}
										}
									}
								}
							} catch (Exception e) {
							}
						}
					}
				} catch (Exception e) {
				}
			}
			if (flag == 0) {
				TLM.accessTLM().addReport(" [ Folders |Test Plan]Test Plan Does not exist ......", 1, "EQ", 0, 1);
				return;
			}
		} catch (Exception e) {
		}
	}

	///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * This Api is used to Migrate Watch folder to Smart Folder
	 * 
	 * @throws IOException
	 */
	public void migrateWatchFolderToSmartFolderOLD(String watchFolderFolderPath, String conformation) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::migrateWatchFolderToSmartFolder] : This API is used to migrate watch folder to Smart Folder ..",
				1);

		if (watchFolderFolderPath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				watchFolderFolderPath = watchFolderFolderPath.replaceAll("/", "\\\\");
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Watch Folders")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();

		for (WebElement elemet : ElementParser.accessParser().getListOfElements("option", wb)) {
			if (elemet.getText().equals("200")) {
				elemet.click();
				break;
			}
		}

		int foldername = -1;
		int migratorname = -1;
		outerloop1: for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			Table rowtableElement = new Table(tableElem);
			foldername = rowtableElement.getColIdxOfHeader("Folder Path");
			migratorname = rowtableElement.getColIdxOfHeader("Migrate");
			if (foldername > 0 && migratorname > 0)
				break outerloop1;
		}
		outerloop: for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
			Table rowtableElement = new Table(tableElem);
			try {
				for (WebElement hyperElement : ElementParser.accessParser().getListOfElements("a",
						rowtableElement.getCellInstance(0, foldername))) {
					if (hyperElement.getText().trim().equalsIgnoreCase(watchFolderFolderPath)) {
						for (WebElement migrateElement : ElementParser.accessParser().getListOfElements("img",
								rowtableElement.getCellInstance(0, migratorname))) {
							if (null != migrateElement.getAttribute("src") && migrateElement.getAttribute("src")
									.contains("/@@/batonimage/new_image/testplan/rowIcons/export.png")) {
								TLM.accessTLM().addReport(
										" [ REPORT | Testcase ] : Clicking done on the  Migrate Button for the corressponding Path of the Watch Folder"
												+ " .. ",
										1, "EQ",
										WebUtility.accessWebUtility().clickElement(migrateElement) == 1 ? 1 : 0, 1);
								try {
									WebUtility.accessWebUtility().clickElement(migrateElement);
								} catch (Exception e) {
								}
								Browser.getBrowserInstance().delay(10);
								break outerloop;
							}
						}

					}
				}
			} catch (Exception e) {

			}

		}

		// Now Delay for 5 second to load another page
		Browser.getBrowserInstance().delay(5);
		ElementParser elementParser = ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE");
		WebElement webElement = elementparser.getElementObj();
		if (conformation.equalsIgnoreCase("Confirm")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on the  Confirm Button of the Open Watch Folder " + " .. ",
					1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(webElement, "migrateConfirmBtn") == 1 ? 1 : 0,
					1);

		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on the  Back Button of the Open Watch Folder " + " .. ", 1,
					"EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(webElement, "migrateBackBtn") == 1 ? 1 : 0, 1);
		}
		// Method Close Braces
	}

	public void migrateWatchFolderToSmartFolder(String watchFolderFolderPath, String conformation) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolder::migrateWatchFolderToSmartFolder] : This API is used to migrate watch folder to Smart Folder ..",
				1);

		if (watchFolderFolderPath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				watchFolderFolderPath = watchFolderFolderPath.replaceAll("/", "\\\\");
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		// SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		//
		// Browser.getBrowserInstance().delay(5);
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("a",
		// ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj()))
		// {
		// if (elem.getText().trim().equals("Watch Folders")) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the " +
		// elem.getText().trim() + " .. ", 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
		// break;
		// }
		// }
		Navigator.navigateTo("Watch Folders");
		//
		Browser.getBrowserInstance().delay(7);
		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		//
		// for (WebElement elemet :
		// ElementParser.accessParser().getListOfElements("option", wb)) {
		// if (elemet.getText().equals("200")) {
		// elemet.click();
		// break;
		// }
		// }

		// int foldername = -1;
		// int migratorname = -1;
		// outerloop1: for (WebElement tableElem :
		// ElementParser.accessParser().getListOfElements("table", wb)) {
		// Table rowtableElement = new Table(tableElem);
		// foldername = rowtableElement.getColIdxOfHeader("Folder Path");
		// migratorname = rowtableElement.getColIdxOfHeader("Migrate");
		// if (foldername > 0 && migratorname > 0)
		// break outerloop1;
		// }
		// outerloop: for (WebElement tableElem :
		// ElementParser.accessParser().getListOfElements("table", wb)) {
		// Table rowtableElement = new Table(tableElem);
		// try {
		// for (WebElement hyperElement :
		// ElementParser.accessParser().getListOfElements("a",
		// rowtableElement.getCellInstance(0, foldername))) {
		// if
		// (hyperElement.getText().trim().equalsIgnoreCase(watchFolderFolderPath))
		// {
		// for (WebElement migrateElement :
		// ElementParser.accessParser().getListOfElements("img",
		// rowtableElement.getCellInstance(0, migratorname))) {
		// if (null != migrateElement.getAttribute("src") &&
		// migrateElement.getAttribute("src")
		// .contains("/@@/batonimage/new_image/testplan/rowIcons/export.png")) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the Migrate Button for the
		// corressponding Path of the Watch Folder"
		// + " .. ",
		// 1, "EQ",
		// WebUtility.accessWebUtility().clickElement(migrateElement) == 1 ? 1 :
		// 0, 1);
		// try{
		// WebUtility.accessWebUtility().clickElement(migrateElement);
		// } catch(Exception e){}
		// Browser.getBrowserInstance().delay(10);
		// break outerloop;
		// }
		// }
		//
		// }
		// }
		// } catch (Exception e) {
		//
		// }
		//
		// }

		try {
			WebElement element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(
					"//a[text()='" + watchFolderFolderPath + "']//following::img[contains(@src,'export.png')][1]"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
			Browser.getBrowserInstance().delay(3);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception in scolling to element", false);
		}

		try {
			Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			actions.moveToElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(
					"//a[text()='" + watchFolderFolderPath + "']//following::img[contains(@src,'export.png')][1]")))
					.perform();
			Browser.getBrowserInstance().delay(3);
			// Validate error message for name
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception on moving over to the element" + e.toString(), 1);
		}

		System.out.println("XP >>>" + "//a[text()='" + watchFolderFolderPath
				+ "']//following::img[contains(@src,'export.png')][1]");

		WebElement element = Browser.getBrowserInstance().getDriverInstance().findElement(By
				.xpath("//a[text()='" + watchFolderFolderPath + "']//following::img[contains(@src,'export.png')][1]"));
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", element);

		// WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+watchFolderFolderPath+"']//following::img[contains(@src,'export.png')][1]")));
		// // Now Delay for 5 second to load another page
		// WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+watchFolderFolderPath+"']//following::td[contains(@class,'field-migrate')][1]")));

		Browser.getBrowserInstance().delay(5);
		// ElementParser elementParser =
		// ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE");
		// WebElement webElement = elementparser.getElementObj();
		// if (conformation.equalsIgnoreCase("Confirm")) {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the Confirm Button of the
		// Open Watch Folder " + " .. ",
		// 1, "EQ",
		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
		// "migrateConfirmBtn") == 1 ? 1 : 0,
		// 1);
		//
		// } else {
		// TLM.accessTLM().addReport(
		// " [ REPORT | Testcase ] : Clicking done on the Back Button of the
		// Open Watch Folder " + " .. ", 1,
		// "EQ",
		// WebUtility.accessWebUtility().selectPopupFormButton(webElement,
		// "migrateBackBtn") == 1 ? 1 : 0, 1);
		// }
		if (conformation.equalsIgnoreCase("Confirm")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on the  Confirm Button of the Open Watch Folder " + " .. ",
					1, "EQ", 1, WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance()
							.getDriverInstance().findElement(By.xpath("//button[text()='Confirm']"))));

		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Clicking done on the  BAck Button of the Open Watch Folder " + " .. ", 1,
					"EQ", 1, WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance()
							.getDriverInstance().findElement(By.xpath("//button[text()='Back']"))));
		}
		// Method Close Braces
	}

	/**
	 * This Api is used to Delete Smart Folder from Back end
	 * 
	 * @throws IOException
	 */
	public void deleteSmartFolderAPI() {
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();

		if (!smartfolderid.isEmpty()) {
			try {
				Vector<String> vectorid = new Vector<String>();
				vectorid.add(smartfolderid.get("id"));
				Object result = AdminBaton.execute("Planner.SmartFolders.delete", vectorid);
				if (result.toString().equals("true")) {
					TLM.accessTLM().addReport(
							" [ SmartFolder | deleteSmartFolder ] :Smart Folder is deleted Form Backened with respect to   .. "
									+ smartfolderid.get("path"),
							1, "EQ", 1, 1);
				} else {
					TLM.accessTLM().addReport(
							" [ SmartFolder | deleteSmartFolder ] :Smart Folder is deleted Form Backened with respect to   .. "
									+ smartfolderid.get("path"),
							1, "EQ", 0, 1);
				}

			} catch (Exception e) {
			}
			try {
				int a = 0;
				a = SmartFolder.accessSmartFolder().deleteScanRecord(smartfolderid);
				TLM.accessTLM().addReport(
						" [ SmartFolder | deleteSmartFolder ] :Scan Record of Deleted Smart Folder Has been deleted Successfully for corressponding path  .. "
								+ smartfolderid.get("path"),
						1, "EQ", a, 1);
			} catch (Exception e) {
			}
		} else {
			// as discussed with varun - change it pass report as delete smart folder api is used in most test cases to check if sf exist then removed,Due to this method , tc should not fail
			TLM.accessTLM().addReport(
					" [ SmartFolder | deleteSmartFolder ] :No Smart Folder is Registered with Baton  .. ", 1, "EQ", 1,
					1);
		}

		// killing contentinfo.exe
		try {
			TLM.accessTLM().addReport(
					" [ SmartFolder | deleteSmartFolder ] : Killing the contentinfo.exe  ", 1);
			Runtime.getRuntime().exec("taskkill /f /t /im contentinfo.exe");
		}
		catch (Exception e) {
			TLM.accessTLM().addReport(
					" [ SmartFolder | deleteSmartFolder ] : Exception occurred in killing the contentinfo.exe  >>>>>  " + e.getMessage(), 1);
		}

//		for (int i = 0; i <= 30; i++) {
//			try {
//				Runtime.getRuntime().exec("taskkill /f /im contentinfo.exe");
//			} 
//			Browser.getBrowserInstance().delay(2);
//		}

	}

	// TODO:For the Testing of Report Naming Convention
	public void fileConventionforSetiiong(String fileconvention) {
		// WebElement popupElement =
		// SuiteUtility.accessSuiteUtility().getBatonPopup("Create naming
		// convention");

		// WebElement popupElement =
		// SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create naming
		// convention");

		report = WebUtilityNew.accessWebUtilityNew().setElementText(SmartFolderOR.getElement("COVENTIONTEXTFIELD"),
				fileconvention);
		TLM.accessTLM().addReport(" [ SmartFolder | fileConventionforSetiiong ] Setting text in Convention", 1, "EQ",
				report, 1);
		// List<WebElement> list = new ArrayList<WebElement>();
		// list = ElementParser.accessParser().getListOfElements("input",
		// popupElement);
		// for (WebElement element : list) {
		// if (null != element.getAttribute("name") &&
		// element.getAttribute("name").equals("convention")) {
		// element.clear();
		// element.sendKeys(fileconvention);
		// break;
		// }
		//
		// }
		// list = ElementParser.accessParser().getListOfElements("input",
		// popupElement);
		// for (WebElement el : list) {
		// if (null != el.getAttribute("value") &&
		// el.getAttribute("value").equals("OK")) {
		// el.click();
		// this.objBrowser.objTLM
		// .addReport("ALB [registerSmartFolderWithReports::fileConvention] :
		// Clicking on OK Button", 1);
		// return;
		// }
		// }

		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getDisplayedElement("OKBUTTON"));
		TLM.accessTLM().addReport(" [ SmartFolder | fileConventionforSetiiong ] Clicking on OK Button", 1, "EQ", report,
				1);
	}

	public void DeleteAllSmartFolder() {
		ArrayList<String> smartfolderids = new ArrayList<String>();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			String s = AdminBaton.execute("Planner.SmartFolders.getSmartFolders", new Vector()).toString();
			org.json.JSONArray array = new org.json.JSONArray(s); 
			for(Object arr : array) {
				org.json.JSONObject obj = new org.json.JSONObject(arr.toString());
				smartfolderids.add(obj.get("id").toString());
			}
		} catch (Exception e1) {
			e1.printStackTrace();
		}

		if (!smartfolderids.isEmpty()) {
			for (String ID : smartfolderids) {

				try {
					Vector<String> vectorid = new Vector<String>();
					vectorid.add(ID);
					AdminBaton.execute("Planner.SmartFolders.delete", vectorid);
				} catch (Exception e) {
				}
			}
		}
	}

	/****
	 * 
	 * This Api is used to Clone the Smart folder
	 */

	public void cloneSmartFolder(TreeMap<String, String> map, String sfPath) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders::cloneSmartFolder] : This Api is used to Clone the Smart Folder .......", 1);

		if (sfPath.startsWith("ftp://btngui@")) {
			System.out.println("Running Smart Folder Test cases is of FTP location");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				sfPath = sfPath.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + sfPath);
			} else {
				System.out.println("Code is running in Mac");
			}

		}

		SmartFolder.accessSmartFolder().gotoSmartFolderPage();

		ClickSmartFolerActionElement(sfPath, "copy");

		WebElement Popelement = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		List<WebElement> allElementList = new ArrayList<WebElement>();
		allElementList = ElementParser.accessParser().getListOfElements("ALL", Popelement);
		for (String s : map.keySet()) {
			if (s.equals("Description:")) {
				for (WebElement e : allElementList) {
					if (null != e.getAttribute("data-dojo-attach-point")
							&& e.getAttribute("data-dojo-attach-point").equals("sfCopyDescText")) {
						e.click();
						e.clear();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Value Entered for   Description: field .. ",
								1, "EQ", WebUtility.accessWebUtility().setElementText(e, map.get(s)) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			if (s.equals("Name:")) {
				for (WebElement e : allElementList) {
					if (null != e.getAttribute("data-dojo-attach-point")
							&& e.getAttribute("data-dojo-attach-point").equals("sfCopyNameText")) {
						e.click();
						Browser.getBrowserInstance().delay(5);
						e.clear();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Value Entered for   Name: field .. ", 1,
								"EQ", WebUtility.accessWebUtility().setElementText(e, map.get(s)) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			if (s.equals("Select folder:")) {
				String path = map.get(s);
				if (path.startsWith("ftp://btngui@")) {
					System.out.println("Running Smart Folder Test cases is of FTP location");
				} else {
					if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
						path = path.replaceAll("/", "\\\\");
						System.out.println("The smart Folder Path is    " + sfPath);
					} else {
						System.out.println("Code is running in Mac");
					}

				}
				for (WebElement e : allElementList) {
					if (null != e.getAttribute("data-dojo-attach-point")
							&& e.getAttribute("data-dojo-attach-point").equals("inputBox")) {
						e.click();
						e.clear();
						TLM.accessTLM().addReport(
								" [ REPORT | Testcase ] : Value Entered for   Select Folder: field .. ", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(e, path) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Clicked on Copy Button for the Clone of the Smart Folder .. ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(Popelement, "input", "copywizardsubmit") == 1 ? 1
						: 0,
				1);
		
		Browser.getBrowserInstance().delay(3);
	}

	/**
	 * Import Smart Folder Api. This Api is used to import Smart Folder from
	 * anylocation
	 * 
	 * @param SmartFolder
	 *            Path which need to be import
	 * 
	 *            Usage SmartFolder.accessSmartFolder().importSmartFolder(
	 *            "SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"\\
	 *            ImportSmartFolder\\SF_GUI_1012.xml")
	 */

	public void importSmartFolder(String smartFolderPath) {

		this.objBrowser.objTLM
				.addReport("ALB [SmartFolder::addPrePostQC] : This Api is used to Import Smart Folder ....", 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();

		// ElementParser elementparser =
		// ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		// WebElement wb = elementparser.getElementObj();
		// for (WebElement elem :
		// ElementParser.accessParser().getListOfElements("button", wb)) {
		// if (null != elem.getAttribute("data-dojo-attach-point")
		// &&
		// elem.getAttribute("data-dojo-attach-point").trim().equalsIgnoreCase("importSmartFolderButton"))
		// {
		// elem.click();
		// break;
		// }
		// }
		report = SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("importSmartFolderButton");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on import smart folder button", 1, "EQ",
				report, 1);

		SmartFolderOR.getElement("INPUT_IMPORT_SF").sendKeys(smartFolderPath);

		// WebUtilityNew.accessWebUtilityNew().setElementText(SmartFolderOR.getElement("INPUT_IMPORT_SF"),
		// smartFolderPath);
		// for (WebElement e :
		// ElementParser.accessParser().getListOfElements("input", suitepop)) {
		// if (null != e.getAttribute("name") &&
		// e.getAttribute("name").equals("import")) {
		// e.sendKeys(smartFolderPath);
		// Browser.getBrowserInstance().delay(3);
		// break;
		// }

		// }
		WebElement suitepop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(suitepop, "importButton");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
	}

	public String registerSmartFolderInAdvanceModeUsing_API(String streampath) {
		String refreshPath = null;
		String temp = streampath;
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
			refreshPath = streampath.substring(0, temp.lastIndexOf("/"));
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
				refreshPath = streampath.substring(0, temp.lastIndexOf("\\"));
			}
		}
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(refreshPath);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(streampath);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);
			return Parser.getKeyValueFromJson(s.toString(), "Smart Folder Id");
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unable to Register Smart Folder>> " + e.getMessage(), 1,
					"EQ", 0, 1);
			return null;
		}

	}

	public void ClickSmartFolerActionElement(String path, String action) {

		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@data-dojo-attach-point='upButton']")));

		xpath = "//td[text()='" + path + "']//following-sibling::td//span[@class = 'threeverticaldots']";

		// xpath =
		// //td[text()='\\192.168.4.181\BatonGuiAutomation_SHARED\BatonDump\WatchDump\watch_1']//following-sibling::td
		WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		xpath = "//div[@class='dijitPopup dijitMenuPopup']//span[@class = 'copysmartfimg']";

		System.out.println(xpath);
		try {
			WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		} catch (Exception e) {
			TLM.accessTLM().addReport("[ REPORT | TestPlan ] Exception in fetching action for Smart Folder:" + path, 1,
					"EQ", 0, 1);

		}

	}

	@SuppressWarnings("unused")
	public void CreateVirtualSmartFolder(TreeMap<String, String[]> map) {
		if (master.UI_REST == "UI") {

		Navigator.navigateTo("Virtual Smart Folders");

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("registerVirtualSfButton");

		for (String s : map.keySet()) {
			if (s.equals("Name")) {
				TLM.accessTLM()
						.addReport("Setting name of Virtual SF...", 1, "EQ",
								WebUtilityNew.accessWebUtilityNew().setElementText(
										SmartFolderOR.getElement("INPUT_VirtualSmartFolderName"), map.get("Name")[0]),
								1);
			}
			if (s.equals("Description")) {

				TLM.accessTLM().addReport("Setting Description of Virtual SF...", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().setElementText(
								SmartFolderOR.getElement("INPUT_VirtualSmartFolderDescription"),
								map.get("Description")[0]),
						1);
			}
		}

		TLM.accessTLM()
				.addReport("Clicking on the register button of Virtual Smart Folder Pop up ", 1, "EQ", WebUtilityNew
						.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("VIRTUALSMARTFOLDER_REGISTER")),
						1);
		}
		
		else if (master.UI_REST == "REST") {

			String name = map.get("Name")[0];
			String description = "";
			if ( map.get("Description")==null) {
				description = "Virtual Smart Folder Created VIA API";
			}
			else {
				description = map.get("Description")[0];
			}
			
			RestApiCaller.accessRestApiCaller().registerVirtualSmartFolder(name, description, null);
		
		}
		

	}

	public void deleteVirtualSmartFolder(String name) {
		if (master.UI_REST == "UI") {

		Navigator.navigateTo("Virtual Smart Folders");
		// a[text()='rghfhf']//preceding::input[1]
		xpath = "//a[text()='" + name + "']//preceding::input[1]";

		report = WebUtilityNew.accessWebUtilityNew()
				.clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		this.objBrowser.objTLM.addReport("API : Smart Folder | Click to select the check box to delete", 1, "EQ",
				report, 1);

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteVirtualSmartFolderButton");

		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "input", "okButton");
		}
		else if (master.UI_REST == "REST") {
			
			
			
			RestApiCaller.accessRestApiCaller().deleteVirtualSmartFolder(name, null);
			
			
		}
		
	}

	public void cloneVirtualSmartFolder(TreeMap<String, String[]> map, String name) {
		this.objBrowser.objTLM.addReport(
				"ALB [SmartFolders::cloneSmartFolder] : This Api is used to Clone the Smart Folder .......", 1);

		// SmartFolder.accessSmartFolder().gotoSmartFolderPage();

		Navigator.navigateTo("Virtual Smart Folders");

		ClickVirtualSmartFolderActionElement(name, "copy");

		for (String s : map.keySet()) {
			if (s.equals("Name")) {
				TLM.accessTLM().addReport("Setting name of Virtual SF...", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().setElementText(
								SmartFolderOR.getElement("INPUT_VirtualSmartFolderName_CLONE"), map.get("Name")[0]),
						1);
			}
			if (s.equals("Description")) {

				TLM.accessTLM().addReport("Setting Description of Virtual SF...", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().setElementText(
								SmartFolderOR.getElement("INPUT_SmartFolderDescription_CLONE"),
								map.get("Description")[0]),
						1);

			}
		}

		TLM.accessTLM().addReport("Clicking on the copy button of Virtual Smart Folder Pop up ", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("VirtualSmartFolderCOPY")),
				1);

	}

	public void ClickVirtualSmartFolderActionElement(String name, String action) {

		xpath = "//a[text()='" + name + "']/..//following-sibling::td//span[@class = 'threeverticaldots']";
		WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		xpath = "//div[@class='dijitPopup dijitMenuPopup']//span[@class = 'copysmartfimg']";
		// xpath = "//div[@class='dijitPopup
		// dijitMenuPopup']//img[contains(@src, '"+action+".png')]";

		try {
			WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));

		} catch (Exception e) {
			TLM.accessTLM().addReport("[ REPORT | TestPlan ] Exception in fetching action for Smart Folder:" + name, 1,
					"EQ", 0, 1);

		}
	}

	/*
	 * Pass All when you want disable All the virtual smart folders else pass
	 * the list of folders
	 */
	public void disableVirtualSmartFolder(ArrayList<String> list) {
		String xpath = null;
		Navigator.navigateTo("Virtual Smart Folders");

		if (list.contains("ALL")) {
			xpath = "//th[text()='Name']/preceding::input[1]";
			TLM.accessTLM().addReport("Clicking on the check box to select all the Virtual SFs ", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath))), 1);
		} else {
			for (String item : list) {

				xpath = "//a[text()='" + item + "']/preceding::input[1]";
				TLM.accessTLM().addReport("Clicking on the check box for Virtual SF " + item, 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath))), 1);
			}
		}

		// click on disable button
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("disableVirtualSmartFolderButton");

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");

	}

	public void setRowsPerPage(String pages) {
		WebElement elem = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//select[@aria-label='Number of rows per page']//option[@value='200']"));
		TLM.accessTLM().addReport("Clicking on option to set rows per page ", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
	}

	public void ChangeGlobalSettings_SF(TreeMap<String, String> settingsmap) {

		Navigator.navigateTo("Global Settings");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editSmartSettingsButton");
		String xpathinner = null;

		if (settingsmap.containsKey("Advanced")) {
			xpathinner = "//label[@for = 'advancedmodecheck']";
			TLM.accessTLM().addReport("Clicked on Advance Label in S/F global Settings", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpathinner))), 1);
			settingsmap.remove("Advanced");
		} else if (settingsmap.containsKey("Basic")) {
			xpathinner = "//label[@for = 'basicmodecheck']";
			TLM.accessTLM().addReport("Clicked on Basic Label in S/F global Settings", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpathinner))), 1);
			settingsmap.remove("Basic");
		}

		for (String key : settingsmap.keySet()) {
			xpath = "//label[text()='" + key + "']/preceding-sibling::input[@type='checkbox']";
			if (settingsmap.get(key).equals("OFF")) {
				if (driver.findElement(By.xpath(xpath)).isSelected()) {
					xpathinner = "//label[text()='" + key + "']";
					TLM.accessTLM().addReport("Clicking on option " + key + " ", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpathinner))),
							1);
				} else {
					TLM.accessTLM().addReport("Option already disabled", 1);
					return;
				}

			} else {

				if (driver.findElement(By.xpath(xpath)).isEnabled()) {
					TLM.accessTLM().addReport("Option already enabled", 1);
					return;
				} else {
					xpathinner = "//label[text()='" + key + "']";
					TLM.accessTLM().addReport("Clicking on option " + key + " ", 1, "EQ",
							WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpathinner))),
							1);
				}

			}
		}

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("saveSmartSettingsButton");

	}

	public String registerSmartFolderForABR(String path, String copyLocation, String copyReportLocation,
			String ContentType) {

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | executeTestcase ] : Not able to create smart folder for Folder path ..... " + path,

					1, "EQ", 0, 1);
			e.printStackTrace();
			return null;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		list.add(ContentType);
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "content_type");
		array.put("right", list);

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan", "ALLFORMATTESTPLAN_NEW");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		list.add(ContentType);
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "content_type");
		array.put("right", list);

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		param1.put("convention", "%FileName%.%FileExt%");
		param1.put("destination", copyLocation);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "copy");
		// To add copy report action
		JSONObject copyReportparam1 = new JSONObject();
		JSONObject copyReportparam2 = new JSONObject();
		JSONObject copyReportparam3 = new JSONObject();
		JSONObject copyReportparam4 = new JSONObject();
		copyReportparam1.put("destination", copyReportLocation);
		copyReportparam1.put("outputformat", "pdf");
		copyReportparam1.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam2.put("destination", copyReportLocation);
		copyReportparam2.put("outputformat", "xml");
		copyReportparam2.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam3.put("destination", copyReportLocation);
		copyReportparam3.put("outputformat", "xls");
		copyReportparam3.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam4.put("destination", copyReportLocation);
		copyReportparam4.put("outputformat", "bvr");
		copyReportparam4.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		JSONObject action1 = new JSONObject();
		JSONObject action2 = new JSONObject();
		JSONObject action3 = new JSONObject();
		JSONObject action4 = new JSONObject();
		action1.put("params", copyReportparam1);
		action1.put("type", "copy report");

		action2.put("params", copyReportparam2);
		action2.put("type", "copy report");
		action3.put("params", copyReportparam3);
		action3.put("type", "copy report");
		action4.put("params", copyReportparam4);
		action4.put("type", "copy report");

		actionarray = new JSONArray();
		actionarray.add(action);
		actionarray.add(action1);
		actionarray.add(action2);
		actionarray.add(action3);
		actionarray.add(action4);
		main = new JSONObject();
		main.put("name", "PostQC");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		return smartfolderid.get("id");

	}

	public String registerSmartFolderwithFiltersUsingAPI(TreeMap<String, String[]> smartFolderAttributes) {

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(smartFolderAttributes.get("Path")[0]);
		SharedStream.addElement(1);

		ArrayList<Object> auxFiles = new ArrayList<>();
		JSONObject auxData = new JSONObject();

		if (smartFolderAttributes.containsKey("Related Files")) {
			for (int i = 1; i < smartFolderAttributes.get("Related Files").length; i++) {
				auxData.put("auxfiles", smartFolderAttributes.get("Related Files")[i]);
				auxData.put("location", "");
				auxData.put("file", smartFolderAttributes.get("Related Files")[0]);
				auxData.put("userelatedav", true);
				if (smartFolderAttributes.containsKey("Media Content"))
					auxData.put("userelatedav", Boolean.parseBoolean(smartFolderAttributes.get("Media Content")[0]));
				auxFiles.add(auxData);
				auxData = new JSONObject();

			}
			SharedStream.addElement(auxFiles.toString());

		}

		System.out.println(SharedStream);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | executeTestcase ] : Not able to create smart folder for Folder path ..... "
							+ smartFolderAttributes.get("Path"),

					1, "EQ", 0, 1);
			e.printStackTrace();
			return null;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		JSONArray criteria = new JSONArray();

		if (smartFolderAttributes.containsKey("Content")) {

			list.add(smartFolderAttributes.get("Content")[2]);
			array.put("operator", smartFolderAttributes.get("Content")[1]);
			array.put("left", smartFolderAttributes.get("Content")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Video")) {

			list.add(smartFolderAttributes.get("Video")[2]);
			array.put("operator", smartFolderAttributes.get("Video")[1]);
			array.put("left", smartFolderAttributes.get("Video")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Audio")) {

			list.add(smartFolderAttributes.get("Audio")[2]);
			array.put("operator", smartFolderAttributes.get("Audio")[1]);
			array.put("left", smartFolderAttributes.get("Audio")[0]);
			array.put("right", list);

			criteria.add(array);
		}

		if (smartFolderAttributes.containsKey("File Properties")) {

			array.put("operator", smartFolderAttributes.get("File Properties")[1]);
			array.put("left", smartFolderAttributes.get("File Properties")[0]);
			array.put("right", smartFolderAttributes.get("File Properties")[2]);
			criteria.add(array);
		}
		JSONObject param1 = new JSONObject();

		param1.put("coresPerTask", "");
		param1.put("priority", "high");
		param1.put("testplan", smartFolderAttributes.get("QC")[0]);

		// if(smartFolderAttributes.containsKey("Related Files")){
		// for(int i = 1; i<smartFolderAttributes.get("Related Files").length
		// ;i++){
		// auxData.put("auxfiles", smartFolderAttributes.get("Related
		// Files")[i]);
		// auxData.put("location", "");
		// auxData.put("file", smartFolderAttributes.get("Related Files")[0]);
		// auxData.put("userelatedav", true);
		// auxFiles.add(auxData);
		// auxData = new JSONObject();
		//
		// }
		// param1.put("auxiliaryFiles", auxFiles);
		// }

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC");
		main.put("match", "all");
		main.put("criteria", criteria);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		obj = new JSONObject();
		array = new JSONObject();
		criteria = new JSONArray();

		if (smartFolderAttributes.containsKey("Content")) {

			list.add(smartFolderAttributes.get("Content")[2]);
			array.put("operator", smartFolderAttributes.get("Content")[1]);
			array.put("left", smartFolderAttributes.get("Content")[0]);
			array.put("right", list);
			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("File Properties")) {

			array.put("operator", smartFolderAttributes.get("File Properties")[1]);
			array.put("left", smartFolderAttributes.get("File Properties")[0]);
			array.put("right", smartFolderAttributes.get("File Properties")[2]);
			criteria.add(array);
		}

		if (smartFolderAttributes.containsKey("Video")) {

			list.add(smartFolderAttributes.get("Video")[2]);
			array.put("operator", smartFolderAttributes.get("Video")[1]);
			array.put("left", smartFolderAttributes.get("Video")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Audio")) {

			list.add(smartFolderAttributes.get("Audio")[2]);
			array.put("operator", smartFolderAttributes.get("Audio")[1]);
			array.put("left", smartFolderAttributes.get("Audio")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Copy")) {
			param1 = new JSONObject();
			param1.put("convention", "%FileName%.%FileExt%");
			param1.put("destination", smartFolderAttributes.get("Copy")[0]);
			action = new JSONObject();
			action.put("params", param1);
			action.put("type", "copy");
		}

		if (smartFolderAttributes.containsKey("Move")) {
			param1 = new JSONObject();
			param1.put("convention", "%FileName%.%FileExt%");
			param1.put("destination", smartFolderAttributes.get("Move")[0]);
			action = new JSONObject();
			action.put("params", param1);
			action.put("type", "move");
		}
		actionarray = new JSONArray();
		if (smartFolderAttributes.containsKey("Copy Report")) {
			// To add copy report action
			JSONObject copyReportparam1 = new JSONObject();
			JSONObject copyReportparam2 = new JSONObject();
			JSONObject copyReportparam3 = new JSONObject();
			JSONObject copyReportparam4 = new JSONObject();

			copyReportparam1.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam1.put("outputformat", "pdf");
			copyReportparam1.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);

			copyReportparam2.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam2.put("outputformat", "xml");
			copyReportparam2.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);

			copyReportparam3.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam3.put("outputformat", "xls");
			copyReportparam3.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);

			copyReportparam4.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam4.put("outputformat", "bvr");
			copyReportparam4.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);

			JSONObject action1 = new JSONObject();
			JSONObject action2 = new JSONObject();
			JSONObject action3 = new JSONObject();
			JSONObject action4 = new JSONObject();
			action1.put("params", copyReportparam1);
			action1.put("type", "copy report");
			action2.put("params", copyReportparam2);
			action2.put("type", "copy report");
			action3.put("params", copyReportparam3);
			action3.put("type", "copy report");
			action4.put("params", copyReportparam4);
			action4.put("type", "copy report");
			actionarray.add(action1);
			actionarray.add(action2);
			actionarray.add(action3);
			actionarray.add(action4);
		}
		actionarray.add(action);
		main = new JSONObject();
		main.put("name", "PostQC");
		main.put("match", "any");
		main.put("criteria", criteria);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		return smartfolderid.get("id");

	}

	public String registerSmartFolderForNonABR(String path, String copyLocation, String copyReportLocation) {

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | executeTestcase ] : Not able to create smart folder for Folder path ..... " + path,

					1, "EQ", 0, 1);
			e.printStackTrace();
			return null;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id " + smartfolderid.get("id"));

		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "matches");
		array.put("left", "file_name");
		array.put("right", "*.*");

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan", "ALLFORMATTESTPLAN_NEW");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "matches");
		array.put("left", "file_name");
		array.put("right", "*.*");

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		param1.put("convention", "%FileName%.%FileExt%");
		param1.put("destination", copyLocation);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "copy");
		// To add copy report action
		JSONObject copyReportparam1 = new JSONObject();
		JSONObject copyReportparam2 = new JSONObject();
		JSONObject copyReportparam3 = new JSONObject();
		JSONObject copyReportparam4 = new JSONObject();
		copyReportparam1.put("destination", copyReportLocation);
		copyReportparam1.put("outputformat", "pdf");
		copyReportparam1.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam2.put("destination", copyReportLocation);
		copyReportparam2.put("outputformat", "xml");
		copyReportparam2.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam3.put("destination", copyReportLocation);
		copyReportparam3.put("outputformat", "xls");
		copyReportparam3.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam4.put("destination", copyReportLocation);
		copyReportparam4.put("outputformat", "bvr");
		copyReportparam4.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		JSONObject action1 = new JSONObject();
		JSONObject action2 = new JSONObject();
		JSONObject action3 = new JSONObject();
		JSONObject action4 = new JSONObject();
		action1.put("params", copyReportparam1);
		action1.put("type", "copy report");

		action2.put("params", copyReportparam2);
		action2.put("type", "copy report");
		action3.put("params", copyReportparam3);
		action3.put("type", "copy report");
		action4.put("params", copyReportparam4);
		action4.put("type", "copy report");

		actionarray = new JSONArray();
		actionarray.add(action);
		actionarray.add(action1);
		actionarray.add(action2);
		actionarray.add(action3);
		actionarray.add(action4);
		main = new JSONObject();
		main.put("name", "PostQC_LPCM");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		return smartfolderid.get("id");

	}

	public void smartFolderResumeWatchingUsingAPI(String smartFolderId) {
		Vector<Object> v = new Vector<Object>();
		v.add(smartFolderId.toString());
		v.add(true);
		try {
			AdminBaton.execute("Planner.SmartFolders.resumeWatchingByID", v);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	public String checkForFilesOnTaskPage() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		ArrayList<String> dest = new ArrayList<String>();
		Object taskIdList = null;

		int limitWaitTime = 0;
		while (limitWaitTime < 100) {

			try {
				taskIdList = AdminBaton.execute("Tasks.allTasks", new Vector());
				dest.add(taskIdList.toString());
				if (!dest.get(0).equals("[]")) {
					break;
				} else {
					Browser.getBrowserInstance().delay(10);
					limitWaitTime += 1;
					dest.clear();
				}

			} catch (Exception e) {
				System.out.println("Exception : ");
			}

		}

		if (dest.size() > 2) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Multiple files didnt get scheduled" + " .. ", 1, "EQ", 0, 1);
			return null;
		}

		String taskid = dest.get(0).replace("[", "").replace("]", "");
		System.out.println("The Task Id value is   " + taskid);
		return taskid;
	}

	public String getBVRReport(String taskID) throws XmlRpcException, IOException {
		Object TaskReport = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement(taskID);
		TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		String report = TaskReport.toString();
		return report;

	}

	public String registerSmartFolderForABR_VideoFormat(String path, String copyLocation, String copyReportLocation,
			String VideoFromat) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement(path);
		try {
			Object s = AdminBaton.execute("Planner.SmartFolders.register", SharedStream);

		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | executeTestcase ] : Not able to create smart folder for Folder path ..... " + path,

					1, "EQ", 0, 1);
			e.printStackTrace();
			return null;
		}

		// Getting the smart folder id
		TreeMap<String, String> smartfolderid = new TreeMap<String, String>();
		smartfolderid = SmartFolder.accessSmartFolder().smartFolderID();
		System.out.println("The value of the id " + smartfolderid.get("id"));

		ArrayList<String> list = new ArrayList<String>();
		list.add(VideoFromat);
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		JSONArray ja = new JSONArray();
		ja.add(array);

		JSONObject param1 = new JSONObject();
		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan", "ALLFORMATTESTPLAN_NEW");

		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", "PreQC");
		main.put("match", "all");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());
		try {
			AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		list = new ArrayList<String>();
		list.add(VideoFromat);
		obj = new JSONObject();
		array = new JSONObject();
		array.put("operator", "is_in");
		array.put("left", "video_format");
		array.put("right", list);

		ja = new JSONArray();
		ja.add(array);
		param1 = new JSONObject();
		param1.put("convention", "%FileName%.%FileExt%");
		param1.put("destination", copyLocation);
		action = new JSONObject();
		action.put("params", param1);
		action.put("type", "copy");
		// To add copy report action
		JSONObject copyReportparam1 = new JSONObject();
		JSONObject copyReportparam2 = new JSONObject();
		JSONObject copyReportparam3 = new JSONObject();
		JSONObject copyReportparam4 = new JSONObject();
		copyReportparam1.put("destination", copyReportLocation);
		copyReportparam1.put("outputformat", "pdf");
		copyReportparam1.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam2.put("destination", copyReportLocation);
		copyReportparam2.put("outputformat", "xml");
		copyReportparam2.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam3.put("destination", copyReportLocation);
		copyReportparam3.put("outputformat", "xls");
		copyReportparam3.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		copyReportparam4.put("destination", copyReportLocation);
		copyReportparam4.put("outputformat", "bvr");
		copyReportparam4.put("reportTemplate", Configuration.accessConfiguration().getReportTemplateID());

		JSONObject action1 = new JSONObject();
		JSONObject action2 = new JSONObject();
		JSONObject action3 = new JSONObject();
		JSONObject action4 = new JSONObject();
		action1.put("params", copyReportparam1);
		action1.put("type", "copy report");

		action2.put("params", copyReportparam2);
		action2.put("type", "copy report");
		action3.put("params", copyReportparam3);
		action3.put("type", "copy report");
		action4.put("params", copyReportparam4);
		action4.put("type", "copy report");

		actionarray = new JSONArray();
		actionarray.add(action);
		actionarray.add(action1);
		actionarray.add(action2);
		actionarray.add(action3);
		actionarray.add(action4);
		main = new JSONObject();
		main.put("name", "PostQC");
		main.put("match", "any");
		main.put("criteria", ja);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		filteradd = new Vector<String>();
		filteradd.add(smartfolderid.get("id"));
		filteradd.add(main.toJSONString());

		try {
			AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		return smartfolderid.get("id");
	}

	/**
	 * This API helps to create a new directory/folder irrespective if it
	 * already exists or not.
	 * 
	 * @param dirPath
	 *            : Provide the path of new directory to be created.
	 * @Usage int flag =
	 *        SmartFolder.accessSmartFolder.createNewDirectorywithPath(
	 *        SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+
	 *        "/WatchDump/SF_E_104")
	 * @return 1 if directory is successfully created else 0.
	 */
	public int createNewDirectorywithPath(String dirPath) {
		if (dirPath == null) {
			TLM.accessTLM().addReport("[API | Smart Folder] : Path is null. ", 1);
			return 0;
		}
		File directory = new File(dirPath);
		if (directory.exists()) {
			try {
				TLM.accessTLM()
						.addReport("[API | Smart Folder] : Deleting the existing directory and creating new one. ", 1);
				FileUtils.cleanDirectory(directory);
				TLM.accessTLM().addReport(
						"Contents of directory [" + directory.getAbsolutePath() + "] deleted successfully .", 1);
				Browser.getBrowserInstance().delay(2);
				directory.delete();
				TLM.accessTLM().addReport("Directory has been deleted successfully .", 1);
			} catch (Exception e) {
				TLM.accessTLM().addReport("Exception occured as : [" + e.getMessage() + "] while deleting files . ", 1,
						"EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("[API | Smart Folder] : Directory does not exists initially, creating a new one. ",
				1);
		directory.mkdir();
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[API | Smart Folder] : Directory has been created. ", 1);
		return 1;
	}

	/**
	 * This API helps to Delete created folder for Smart Folder
	 * 
	 * @param dirPath
	 *            : Provide the path of new directory to be Deleted.
	 * @Usage int flag =
	 *        SmartFolder.accessSmartFolder.deletecreatedDirectory(SuiteUtility.
	 *        accessSuiteUtility().getFTPAsSharedLocation()+
	 *        "/WatchDump/SF_E_104")
	 */

	public void deleteCreatedDirectory(String dirPath) {
		File file = new File(dirPath);
		if (!file.exists()) {
			TLM.accessTLM().addReport("Given" + dirPath + " directory is not created", 1);
		}
		try {
			TLM.accessTLM().addReport("Deleting given Folder " + dirPath, 1);
			FileUtils.deleteDirectory(new File(dirPath));
		} catch (IOException e) {
			TLM.accessTLM().addReport("Reason :" + e.getMessage(), 1);
		}

	}

	/**
	 * This API will return any created Folder PathName
	 * 
	 * @param dirPath
	 *            : Provide the Foldername .
	 * @Usage String Path =
	 *        SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_959");
	 */
	public String getSmartFolderPath(String TempFolder_Name) {
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "WatchDump" + File.separator + TempFolder_Name;
		return path;
	}

	public void NavigateToSFActivityLogs(String path) {
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(element).build().perform();
		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_ACTIVITYLOGS"));

	}

	public void NavigateToSFExplorer(String path) {
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement element = SmartFolderOR.getElement("SMART_MENU");
		WebUtilityNew.accessWebUtilityNew().clickElement(element);
		// Actions actions = new
		// Actions(Browser.getBrowserInstance().getDriverInstance());
		// actions.moveToElement(element).build().perform();
		Browser.getBrowserInstance().delay(3);
		report = WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("SMART_MENU_EXPLORER"));

	}

	public void openSmartFolderFilter(String filterName) {
		xpath = "//a[text()='" + filterName + "']";
		report = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
		TLM.accessTLM().addReport(
				"[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  "
						+ filterName + "   .. ",
				1, "EQ", report, 1);

	}

	public void validateTaskInfoAttributes(String taskID, String fileName) throws XmlRpcException, IOException {
		TreeMap<String, String> taskinfoAttributes = SuiteUtility.accessSuiteUtility().getTaskInfoAttributes(taskID);

		TreeMap<String, TreeMap<String, String>> taskInfoMap = SuiteUtility.accessSuiteUtility()
				.readXMLtogetTaskInfo(taskID, fileName);

		TreeMap<String, String> taskInfoAPI = this
				.getTransferAttributesmapFromTaskInfo(taskinfoAttributes.get("transfers"));
		TreeMap<String, String> taskInfoBVR = this
				.getTransferAttributesmapFromTaskInfoOfBVR(taskInfoMap.get("taskinfo").get("transfers"));
		if (null != taskInfoAPI && null != taskInfoBVR && taskInfoAPI.equals(taskInfoBVR)) {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Transfers Tag is same in Task Info from API and BVR.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Transfers Tag is NOT same in Task Info from API and BVR.", 1, "EQ", 1,
					0);
		}

		if (taskInfoMap.get("taskinfo").get("filePath").equals(taskInfoAPI.get("dst"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct filePath attribute has been found in BVR " + " .. ", 1, "EQ",
					1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct filePath attribute has been found in BVR " + " .. ", 1, "EQ",
					0, 1);
		}
		if (taskInfoMap.get("taskinfo").get("growing").equalsIgnoreCase(taskinfoAttributes.get("growing"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct growing attribute True has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct growing attribute True has been found in BVR " + " .. ", 1,
					"EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("reportFolder").equals(taskinfoAttributes.get("reportFolder"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct reportFolder attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct reportFolder attribute has been found in BVR " + " .. ", 1,
					"EQ", 0, 1);
		}
		if (taskInfoMap.get("taskinfo").get("fileDisplayName").equals(taskinfoAttributes.get("fileDisplayName"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileDisplayName attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileDisplayName attribute has been found in BVR " + " .. ", 1,
					"EQ", 0, 1);
		}
		if (taskInfoMap.get("taskinfo").get("smartFolderPath").equals(taskinfoAttributes.get("smartFolderPath"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct smartFolderPath attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct smartFolderPath attribute has been found in BVR " + " .. ", 1,
					"EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("contentLocation").equals(taskinfoAttributes.get("contentLocation"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct contentLocation attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct contentLocation attribute has been found in BVR ", 1, "EQ", 0,
					1);
		}

		if (taskInfoMap.get("taskinfo").get("reportAvailable").toLowerCase()
				.equals(taskinfoAttributes.get("reportAvailable").toLowerCase())) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct reportAvailable attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct reportAvailable attribute has been found in BVR ", 1, "EQ", 0,
					1);
		}

		if (taskInfoMap.get("taskinfo").get("errors").equals(taskinfoAttributes.get("errors"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct Error attribute has been found in BVR " + " .. ", 1, "EQ", 1,
					1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct Error attribute has been found in BVR ", 1, "EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("warnings").equals(taskinfoAttributes.get("warnings"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct Warning attribute has been found in BVR " + " .. ", 1, "EQ",
					1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct Warning attribute has been found in BVR ", 1, "EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("fileFormat").equals(taskinfoAttributes.get("fileFormat"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileFormat attribute has been found in BVR " + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileFormat attribute has been found in BVR ", 1, "EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("resultDescription").equals(taskinfoAttributes.get("resultDescription"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct resultDescription attribute has been found in BVR " + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct resultDescription attribute has been found in BVR ", 1, "EQ",
					0, 1);
		}
	}

	private TreeMap<String, String> getTransferAttributesmapFromTaskInfoOfBVR(String transferString) {
		System.out.println(transferString);
		TreeMap<String, String> attri = new TreeMap<>();
		String[] arr = transferString.split(",");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].contains("password") || arr[i].contains("login") || arr[i].contains("secretkey")
					|| arr[i].contains("accesskey") || arr[i].contains("address")) {
				continue;
			}
			String value = arr[i].replace("[", "").replace("{", "").replace("]", "").replace("}", "").replace(" u'", "")
					.replace("'", "");
			attri.put(value.split(":")[0].toString().trim(), value.substring(value.indexOf(":") + 1).toString().trim());

		}
		return attri;

	}

	private TreeMap<String, String> getTransferAttributesmapFromTaskInfo(String transferString) {
		System.out.println(transferString);
		TreeMap<String, String> attri = new TreeMap<>();
		String[] arr = transferString.split(",");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].contains("password") || arr[i].contains("login") || arr[i].contains("secretkey")
					|| arr[i].contains("accesskey") || arr[i].contains("address")) {
				continue;
			}
			String value = arr[i].replace("[", "").replace("{", "").replace("]", "").replace("}", ""); 
			if(value.split("=").length == 1)
				attri.put(value.split("=")[0].toString().trim(), "");
			else
				attri.put(value.split("=")[0].toString().trim(), value.split("=")[1].toString().trim());

		}
		return attri;
	}

	public void validateGoldenData(String taskID, String fileName, HashMap<String, String> goldenAttributes)
			throws XmlRpcException, IOException {

		TreeMap<String, TreeMap<String, String>> taskInfoMap = SuiteUtility.accessSuiteUtility()
				.readXMLtogetTaskInfo(taskID, fileName);

		TreeMap<String, String> taskInfoBVR = this
				.getTransferAttributesmapFromTaskInfoOfBVR(taskInfoMap.get("taskinfo").get("transfers"));

		System.out.println(taskInfoBVR.get("dst"));
		if (taskInfoBVR.get("dst").contains(goldenAttributes.get("dst"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct dst attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct dst attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 0, 1);
		}

		if (taskInfoBVR.get("method").equals(goldenAttributes.get("method"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct method attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct method attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 0, 1);
		}

		System.out.println(taskInfoMap.get("taskinfo").get("filePath"));
		// if(taskInfoMap.get("taskinfo").get("filePath").contains(goldenAttributes.get("filePath"))){
		// this.objBrowser.objTLM.addReport(
		// "[ REPORT | Smart Folder ] :: Correct filePath attribute has been
		// found in Golden and Release BVR "
		// + " .. ",
		// 1, "EQ", 1, 1);
		// }
		// else{this.objBrowser.objTLM.addReport(
		// "[ REPORT | Smart Folder ] :: Correct filePath attribute has been
		// found in Golden and Release BVR "
		// + " .. ",
		// 1, "EQ", 0, 1);}
		if (taskInfoMap.get("taskinfo").get("growing").equalsIgnoreCase(goldenAttributes.get("growing"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct growing attribute True has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct growing attribute True has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 0, 1);
		}

		System.out.println(taskInfoMap.get("taskinfo").get("fileDisplayName"));
		if (taskInfoMap.get("taskinfo").get("fileDisplayName").contains(goldenAttributes.get("fileDisplayName"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileDisplayName attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct fileDisplayName attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 0, 1);
		}
		System.out.println(taskInfoMap.get("taskinfo").get("smartFolderPath"));
		if (taskInfoMap.get("taskinfo").get("smartFolderPath").equals(goldenAttributes.get("smartFolderPath"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct smartFolderPath attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct smartFolderPath attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 0, 1);
		}

		if (taskInfoMap.get("taskinfo").get("contentLocation").equals(goldenAttributes.get("contentLocation"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct contentLocation attribute has been found in Golden and Release BVR "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct contentLocation attribute has been found in BVR ", 1, "EQ", 0,
					1);
		}
	}

	public String ValidateLocalDownloadforVerification(String taskID) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Hashtable<String, String> TaskData = new Hashtable<>();
		Vector ID = new Vector();
		ID.addElement(taskID);
		String status = "";
		String progress = "";
		String filename = "";
		int time = 0;
		int flag = 1;
		String finishTask = "";
		try {
			while (!status.equals("Finished") && !progress.equals("100") && time <= 900) {
				TaskData = (Hashtable<String, String>) AdminBaton.execute("Tasks.taskInfo", ID);
				status = TaskData.get("status");
				progress = String.valueOf(TaskData.get("progress"));
				filename = TaskData.get("fileDisplayName").replace(".", "_") + "_";
//				if (filename.contains("dpx"))
//					filename = filename.replace(" ", "_32");
				Path path = Paths.get("C:\\Baton\\projects\\" + filename + taskID + "\\downloads");
				if (Files.exists(path)) {
					flag = 0;
					break;
				}
				if(status.equals("Aborted") || status.equals("Cancelled")){
						break;
				}
				System.out.println(path +"\n time : "+ time);
				Browser.getBrowserInstance().delay(1);
				time = time + 1;
			}
			if (flag == 0)
				TLM.accessTLM().addReport("Local Download folder exists", 1, "EQ", flag, Base_State.localdownload);
			if (flag == 1)
				TLM.accessTLM().addReport("Local Download folder does not exists", 1, "EQ", flag,
						Base_State.localdownload);
			finishTask = SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
			System.out.println("C:\\Baton\\projects\\" + filename + taskID + "\\monitorlog.txt");
			String data = new String(Files.readAllBytes(
					Paths.get("C:\\Baton\\projects\\" + filename + taskID + "\\monitorlog.txt")));
			int flag1 = -1;
			if (data.contains("Download job added to queue") && data.contains("Removing local copy of media file")
					&& data.contains("Local copy of media file removed")) {
				flag1 = 0;
				TLM.accessTLM().addReport("File gets locally downloaded", 1);
			}
			if (data.contains("checkerApp will directly work on file. No need to download")) {
				flag1 = 1;
				TLM.accessTLM().addReport("File is not locally downloaded", 1);
			}
			TLM.accessTLM().addReport("Do not copy files for verification working", 1, "EQ", flag1,
					Base_State.localdownload);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return finishTask;

	}

	public void DumpFileVerificationDuration(String TestCaseID, String taskID) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Hashtable<String, String> TaskData = new Hashtable<>();

		Vector ID = new Vector();
		ID.addElement(taskID);

		try {
			TaskData = (Hashtable<String, String>) AdminBaton.execute("Tasks.taskInfo", ID);
		} catch (XmlRpcException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String duration = String.valueOf(TaskData.get("taskDuration"));

		row = spreadsheet.createRow(0);
		int cellid = 0;
		XSSFCell cell = row.createCell(cellid++);
		cell.setCellValue("TASK_ID");

		cell = row.createCell(cellid++);
		cell.setCellValue("Verification_Duaration");

		row = spreadsheet.createRow(rowid++);
		cellid = 0;

		cell = row.createCell(cellid++);
		cell.setCellValue(TestCaseID);

		String Filename = "";
		if (Base_State.localdownload == 0) {
			Filename = "FileVerficationDuration_LocalDownload_" + TRM.feature + "_"
					+ Browser.getBrowserInstance().getBrowserURL().split(":")[0] + ".xlsx";
			cell = row.createCell(cellid++);
			cell.setCellValue(duration);
		}

		if (Base_State.localdownload == 1) {
			Filename = "FileVerficationDuration_NoLocalDownload_" + TRM.feature + "_"
					+ Browser.getBrowserInstance().getBrowserURL().split(":")[0] + ".xlsx";
			cell = row.createCell(cellid++);
			cell.setCellValue(duration);
		}

		FileOutputStream out = null;
		try {
			out = new FileOutputStream(new File(Browser.getBrowserInstance().getQuadPath()
					+ "AutomatedBatonSuite\\src\\com\\interra\\baton_automation\\batonDump\\" + Filename));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			workbook.write(out);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			out.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void DumpProjectFolders() {

		String source = "C:\\Baton\\projects";
		File srcDir = new File(source);

		String Foldername = "";
		if (Base_State.localdownload == 0)
			Foldername = TRM.edition_Version_Build + "_" + Browser.getBrowserInstance().getBrowserURL().split(":")[0]
					+ "_" + TRM.feature + "_LocalDownload";

		if (Base_State.localdownload == 1)
			Foldername = TRM.edition_Version_Build + "_" + Browser.getBrowserInstance().getBrowserURL().split(":")[0]
					+ "_" + TRM.feature + "_NoLocalDownload";

		String destination = Browser.getBrowserInstance().getQuadPath()
				+ "AutomatedBatonSuite\\src\\com\\interra\\baton_automation\\projects\\" + Foldername;
		File destDir = new File(destination);

		if (!destDir.exists()) {
			destDir.mkdirs();
		}

		try {
			FileUtils.copyDirectory(srcDir, destDir);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void CompareXMLandBVR(String taskID) {

		TreeMap<String, TreeMap<String, String>> XMLInfo = SuiteUtility.accessSuiteUtility()
				.readXMLtogetAttributes(taskID);

		TreeMap<String, TreeMap<String, String>> BVRInfo = SuiteUtility.accessSuiteUtility()
				.readBVRtogetAttributes(taskID);

		if (XMLInfo.get("toplevelinfo").equals(BVRInfo.get("toplevelinfo"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct toplevelinfo has been found in BVR " + " .. ", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport("[ REPORT | Smart Folder ] :: Correct toplevelinfo has been found in BVR ",
					1, "EQ", 0, 1);
		}

		if (XMLInfo.get("streamnode").get("name").equals(BVRInfo.get("streamnode").get("name"))) {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct streamnode names has been found in BVR " + " .. ", 1, "EQ", 1,
					1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :: Correct streamnode names has been found in BVR ", 1, "EQ", 0, 1);
		}
	}

	public void selectvaluefromOpenDropdownInPreQC(String value) {
		String xpath = "//table[@data-dojo-attach-point='widgetstable']//tr[1]//option[text()=\"" + value + "\"]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if (elem.isDisplayed()) {
			WebUtility.accessWebUtility().clickElement(elem);
		}
	}

	public String registerSmartFolderBasicModeWithoutFiltersRestAPI(HashMap<String, String> params) {
		HashMap<String, String> hm = Folders.accessFolders().getLocationAndPathIdRestAPI(params.get("Path"));
		HashMap formdata = new HashMap();
		HashMap args = new HashMap();
		if (params.containsKey("Name"))
			args.put("sfNameText", params.get("Name"));
		else
			args.put("sfNameText", "");
		if (params.containsKey("Description"))
			args.put("sfDescText", params.get("Description"));
		else
			args.put("sfDescText", "");
		args.put("skipfilters", true);
		args.put("path", params.get("Path").replace("/", "\\"));
		args.put("advancedmode", false);
		args.put("locationId", hm.get("locationId"));
		args.put("pathId", hm.get("pathId"));

		String formdatajson = JSONValue.toJSONString(args);
		ArrayList<NameValuePair> postParameters = new ArrayList<NameValuePair>();
		postParameters = new ArrayList<NameValuePair>();
		postParameters.add(new BasicNameValuePair("formdata", formdatajson));
		postParameters.add(new BasicNameValuePair("action", "addfolder"));

		String response = PureRest.accessPureRest()
				.postWithFormData(SuiteUtility.baseURL + "Planner/SmartFolders/SmartFolders/Actions", postParameters);

		System.out.println(response);

		Object obj = JSONValue.parse(response);
		JSONObject jsonObject = (JSONObject) obj;

		TLM.accessTLM().addReport("[ REPORT | Smart Folder ] :: Smart Folder created successfully", 1, "EQ",
				(jsonObject.get("result").toString().equals("true") && jsonObject.containsKey("sfId")) ? 1 : 0, 1);

		return jsonObject.get("sfId").toString();
	}

	public String addPrePostQcBasicModeRestAPI(HashMap<String, HashMap<String, String[]>> filters, String sfId) {
		String jsonText = null;
		HashMap prepostqc = new HashMap();
		if (filters.containsKey("PreQC")) {
			HashMap<String, String[]> preparam = filters.get("PreQC");
			prepostqc.put("smartfolderid", sfId);
			prepostqc.put("preqccriteria", preparam.get("criteria")[0]);
			prepostqc.put("preqcfilename", preparam.get("criteria")[1]);
			prepostqc.put("qcpriority", preparam.get("priority")[0]);
			prepostqc.put("isProfileFilter", false);
			prepostqc.put("qctestplan", preparam.get("testplan")[0]);
			prepostqc.put("tpVersion", preparam.get("testplan")[1]);
		}
		if (filters.containsKey("PostQC")) {
			HashMap<String, String[]> postparam = filters.get("PostQC");
			prepostqc.put("addpostqc", true);
			if (postparam.containsKey("quarcopy") || postparam.containsKey("quarmove"))
				prepostqc.put("addquarantine", true);
			else
				prepostqc.put("addquarantine", false);
			if (postparam.containsKey("playcopy") || postparam.containsKey("playmove"))
				prepostqc.put("addplayout", true);
			else
				prepostqc.put("addplayout", false);
			if (postparam.containsKey("report"))
				prepostqc.put("addreport", true);
			else
				prepostqc.put("addreport", false);
			if (postparam.containsKey("quarwarning"))
				prepostqc.put("warningasquarantine", true);
			else
				prepostqc.put("warningasquarantine", false);
			if (postparam.containsKey("playwarning"))
				prepostqc.put("warningasplayout", true);
			else
				prepostqc.put("warningasplayout", false);
			if (postparam.containsKey("quarcopy") || postparam.containsKey("quarmove")) {
				JSONArray arr = new JSONArray();
				if (postparam.containsKey("quarcopy")) {
					for (String strarr : postparam.get("quarcopy")) {
						HashMap pram = new HashMap();
						HashMap hm = new HashMap();
						hm.put("destination", strarr.replace("/", "\\"));
						if (postparam.containsKey("convention"))
							hm.put("convention", postparam.get("convention"));
						else
							hm.put("convention", "%FileName%.%FileExt%");
						pram.put("params", hm);
						pram.put("type", "copy");
						arr.add(pram);
					}
				}
				if (postparam.containsKey("quarmove")) {
					for (String strarr : postparam.get("quarmove")) {
						HashMap pram = new HashMap();
						HashMap hm = new HashMap();
						hm.put("destination", strarr.replace("/", "\\"));
						if (postparam.containsKey("convention"))
							hm.put("convention", postparam.get("convention"));
						else
							hm.put("convention", "%FileName%.%FileExt%");
						pram.put("params", hm);
						pram.put("type", "move");
						arr.add(pram);
					}
				}
				prepostqc.put("quarantine", arr);
			} else {
				JSONArray arr = new JSONArray();
				prepostqc.put("quarantine", arr);
			}
			if (postparam.containsKey("playcopy") || postparam.containsKey("playmove")) {
				JSONArray arr = new JSONArray();
				if (postparam.containsKey("playcopy")) {
					for (String strarr : postparam.get("playcopy")) {
						HashMap pram = new HashMap();
						HashMap hm = new HashMap();
						hm.put("destination", strarr.replace("/", "\\"));
						if (postparam.containsKey("convention"))
							hm.put("convention", postparam.get("convention"));
						else
							hm.put("convention", "%FileName%.%FileExt%");
						pram.put("params", hm);
						pram.put("type", "copy");
						arr.add(pram);
					}
				}
				if (postparam.containsKey("playmove")) {
					for (String strarr : postparam.get("playmove")) {
						HashMap pram = new HashMap();
						HashMap hm = new HashMap();
						hm.put("destination", strarr.replace("/", "\\"));
						if (postparam.containsKey("convention"))
							hm.put("convention", postparam.get("convention"));
						else
							hm.put("convention", "%FileName%.%FileExt%");
						pram.put("params", hm);
						pram.put("type", "move");
						arr.add(pram);
					}
				}
				prepostqc.put("playout", arr);
			} else {
				JSONArray arr = new JSONArray();
				prepostqc.put("playout", arr);
			}
			if (postparam.containsKey("report")) {
				HashMap hm = new HashMap<>();
				hm.put("pdfreport", false);
				hm.put("xlsreport", false);
				hm.put("bvrreport", false);
				hm.put("jsonreport", false);
				hm.put("xmlreport", false);
				hm.put("customlocation", "");
				String reporttypes = postparam.get("report")[0];
				String loc = postparam.get("report")[1];
				if (reporttypes.contains(",")) {
					String[] arr = reporttypes.split(",");
					for (String report : arr) {
						if (report.trim().equals("PDF"))
							hm.put("pdfreport", true);
						if (report.trim().equals("XLS"))
							hm.put("xlsreport", true);
						if (report.trim().equals("BVR"))
							hm.put("bvrreport", true);
						if (report.trim().equals("JSON"))
							hm.put("jsonreport", true);
						if (report.trim().equals("XML"))
							hm.put("xmlreport", true);
					}
				}
				if (loc.equals("with file")) {
					hm.put("customreportlocationcheck", false);
					hm.put("reportwithfilecheck", true);
				}
				if (!loc.contains("with file")) {
					hm.put("customreportlocationcheck", true);
					hm.put("reportwithfilecheck", false);
					hm.put("customlocation", postparam.get("report")[1].replace("/", "//"));
				}
				hm.put("reporttemplate",
						SuiteUtility.accessSuiteUtility().getreporttemplateIDusingAPI(postparam.get("report")[2]));
				hm.put("reportcriteria", postparam.get("report")[3]);
				prepostqc.put("report", hm);
			} else {
				HashMap hm = new HashMap<>();
				hm.put("pdfreport", false);
				hm.put("xlsreport", false);
				hm.put("bvrreport", false);
				hm.put("jsonreport", false);
				hm.put("xmlreport", false);
				hm.put("customreportlocationcheck", false);
				hm.put("reportwithfilecheck", true);
				hm.put("customlocation", "");
				hm.put("reporttemplate",
						SuiteUtility.accessSuiteUtility().getreporttemplateIDusingAPI("Detailed Report"));
				hm.put("reportcriteria", "Always");
				prepostqc.put("report", hm);
			}
			if (postparam.containsKey("Alert type")) {
				prepostqc.put("addalerts", true);
				HashMap hm = new HashMap<>();
				HashMap param = new HashMap<>();
				hm.put("emailTemplate", SuiteUtility.accessSuiteUtility()
						.getemailtemplateIDusingRESTAPI(postparam.get("Email Alert Template")[0]));
				if (postparam.containsKey("Email Alert")) {
					hm.put("email", postparam.get("Email Alert")[0]);
					hm.put("cc", "");
				} else {
					hm.put("emailTemplate",
							SuiteUtility.accessSuiteUtility().getemailtemplateIDusingRESTAPI("Detailed Alert E-mail"));
					hm.put("email", "");
					hm.put("cc", "");
				}
				if (postparam.containsKey("TCP Alert")) {
					hm.put("tcpAddress", postparam.get("TCP Alert")[0]);
					hm.put("tcpPort", postparam.get("TCP Alert")[1]);
				} else {
					hm.put("tcpAddress", "");
					hm.put("tcpPort", "");
				}
				if (postparam.containsKey("UDP Alert")) {
					hm.put("udpAddress", postparam.get("UDP Alert")[0]);
					hm.put("udpPort", postparam.get("UDP Alert")[1]);
				} else {
					hm.put("udpAddress", "");
					hm.put("udpPort", "");
				}
				if (postparam.containsKey("HTTP Alert"))
					hm.put("httpAddress", postparam.get("HTTP Alert")[0].replace("\\", ""));
				else
					hm.put("httpAddress", "");
				param.put("params", hm);
				param.put("type", postparam.get("Alert type")[0]);
				JSONArray arr = new JSONArray();
				arr.add(param);
				prepostqc.put("filteralerts", arr);
			} else {
				prepostqc.put("addalerts", false);
				JSONArray arr = new JSONArray();
				prepostqc.put("filteralerts", arr);
			}
			prepostqc.put("action", "savebasicfilters");
			jsonText = JSONValue.toJSONString(prepostqc);
			System.out.print(jsonText);
		}
		if (!filters.containsKey("PostQC")) {
			prepostqc.put("addpostqc", false);
			prepostqc.put("addquarantine", false);
			prepostqc.put("addplayout", false);
			prepostqc.put("addreport", false);
			prepostqc.put("addalerts", false);
			prepostqc.put("warningasquarantine", false);
			prepostqc.put("warningasplayout", false);
			prepostqc.put("quarantine", new JSONArray());
			prepostqc.put("playout", new JSONArray());
			HashMap hm = new HashMap<>();
			hm.put("pdfreport", false);
			hm.put("xlsreport", false);
			hm.put("bvrreport", false);
			hm.put("jsonreport", false);
			hm.put("xmlreport", false);
			hm.put("customreportlocationcheck", false);
			hm.put("reportwithfilecheck", true);
			hm.put("customlocation", "");
			hm.put("reporttemplate", SuiteUtility.accessSuiteUtility().getreporttemplateIDusingAPI("Detailed Report"));
			hm.put("reportcriteria", "Always");
			prepostqc.put("report", hm);
			prepostqc.put("filteralerts", new JSONArray());
			prepostqc.put("action", "savebasicfilters");
			jsonText = JSONValue.toJSONString(prepostqc);
			System.out.print(jsonText);
		}

		ArrayList<NameValuePair> postParameters = new ArrayList<NameValuePair>();
		postParameters = new ArrayList<NameValuePair>();
		postParameters.add(new BasicNameValuePair("formdata", jsonText));
		postParameters.add(new BasicNameValuePair("action", "savebasicfilters"));
		String response = PureRest.postWithFormData(SuiteUtility.baseURL + "Planner/SmartFolders/SmartFolders/Actions",
				postParameters);

		System.out.println(response);

		Object obj = JSONValue.parse(response);
		JSONObject jsonObject = (JSONObject) obj;

		TLM.accessTLM().addReport("[ REPORT | Smart Folder ] :: Pre/Post QC edited successfully", 1, "EQ",
				jsonObject.get("msg").equals("Filters edited successfully") ? 1 : 0, 1);

		return response;
	}

	public String exportSmartFolder_XMLRPC(String sfId) {

		String exportSF = null;
		Vector<String> vect = new Vector<String>();
		vect.add(sfId);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			exportSF = (String) AdminBaton.execute("Planner.SmartFolders.exportSmartFolder", vect);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return exportSF;

	}

	public void importMultiSmartFolders(ArrayList<String> filepaths) {
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		for (String path : filepaths) {
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
			for (WebElement Elem : List1) {
				if (null != Elem.getAttribute("type") && Elem.isDisplayed() && Elem.isEnabled()
						&& Elem.getAttribute("type").equals("file")
						&& Elem.getAttribute("name").contains("uploadedFiles")) {
					Elem.sendKeys(path);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		}
		
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
			return;
		}


		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				SuiteUtility.accessSuiteUtility().getBatonPopup())) {
			if (null != elem.getAttribute("value") && null != elem.getAttribute("name")
					&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")) {
				elem.click();
				break;
			}
		}
		
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(2)){
			return;
		}
		
		
		String[] tp = new String[filepaths.size()];
		int ctr = 0;
		for (; ctr < filepaths.size(); ctr++) {

			File theFile = new File(filepaths.get(ctr));
			tp[ctr] = theFile.getName().replace(".xml", "");

			WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			List<WebElement> List1 = ElementParser.accessParser().getListOfElements("span", pop);
			for (WebElement Elem : List1) {
				System.out.println(Elem.getText());
				if (Elem.getText() != null && Elem.getText().contains(tp[ctr])) {
					int errors = Integer.parseInt(Elem.getText().split("errors")[0].split(" ")[1].replace("(", ""));
					if (errors==0){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported SmartFolder " + tp[ctr] + " successfully",
								1, "EQ", 1, 1);
						break;
					}else{
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Imported SmartFolder " + tp[ctr] + " successfully",
								1, "EQ", 0, 1);
						break;
					}
				}

			}
		}

		/*
		 * for (WebElement Elem1 :
		 * ElementParser.accessParser().getListOfElements("input",
		 * SuiteUtility.accessSuiteUtility().getBatonPopup())){
		 * if(Elem1.getText().trim().contains("OK")){ TLM.accessTLM().addReport(
		 * " [ REPORT | Testcase ] : Closing Pop up for Import testplan",1,
		 * "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 :
		 * 0,1); break; } } }
		 */

		try {
			WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(),
					"closeButtonNode");
		} catch (Exception e) {
			System.out.println(e.toString());
		}

	}

	public String cloneSmartFolderRestAPI(HashMap<String,String> params) {
		HashMap<String,String> hm = Folders.accessFolders().getLocationAndPathIdRestAPI(params.get("Path"));
		HashMap formdata = new HashMap();
		HashMap args = new HashMap();
		if(params.containsKey("Name")) 
			args.put("sfNameText", params.get("Name"));
		else
			args.put("sfNameText", "");
		if(params.containsKey("Description"))
			args.put("sfDescText", params.get("Description"));
		else
			args.put("sfDescText", "");
		args.put("path", params.get("Path").replace("/", "\\"));
		args.put("locationId", hm.get("locationId"));
		args.put("sfId", params.get("SF_ID"));
		
		String formdatajson = JSONValue.toJSONString(args); 
		ArrayList<NameValuePair> postParameters = new ArrayList<NameValuePair>();	
		postParameters = new ArrayList<NameValuePair>();
		postParameters.add(new BasicNameValuePair("formdata", formdatajson));
		postParameters.add(new BasicNameValuePair("action", "copyfolder"));

		String response =  PureRest.accessPureRest().postWithFormData(SuiteUtility.baseURL+"Planner/SmartFolders/SmartFolders/Actions", postParameters);
		
		System.out.println(response);
		
		Object obj=JSONValue.parse(response);  
	    JSONObject jsonObject = (JSONObject) obj;
	    
	    TLM.accessTLM().addReport("[ REPORT | Smart Folder ] :: Smart Folder created successfully", 1, "EQ", (jsonObject.get("result").toString().equals("true") && jsonObject.containsKey("sfId"))?1:0, 1);
		
	    return jsonObject.get("sfId").toString();
	}
	
	public boolean addPreQcAdvancedMode(String smartfolderid,HashMap<String, String[]> smartFolderAttributes) {
		
		System.out.println("The value of the id " + smartfolderid);

		ArrayList<String> list = new ArrayList<String>();
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		JSONArray criteria = new JSONArray();

		if (smartFolderAttributes.containsKey("Content")) {

			list.add(smartFolderAttributes.get("Content")[2]);
			array.put("operator", smartFolderAttributes.get("Content")[1]);
			array.put("left", smartFolderAttributes.get("Content")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Video")) {

			list.add(smartFolderAttributes.get("Video")[2]);
			array.put("operator", smartFolderAttributes.get("Video")[1]);
			array.put("left", smartFolderAttributes.get("Video")[0]);
			array.put("right", list);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Audio")) {

			list.add(smartFolderAttributes.get("Audio")[2]);
			array.put("operator", smartFolderAttributes.get("Audio")[1]);
			array.put("left", smartFolderAttributes.get("Audio")[0]);
			array.put("right", list);

			criteria.add(array);
		}

		if (smartFolderAttributes.containsKey("File Properties")) {

			array.put("operator", smartFolderAttributes.get("File Properties")[1]);
			array.put("left", smartFolderAttributes.get("File Properties")[0]);
			array.put("right", smartFolderAttributes.get("File Properties")[2]);
			criteria.add(array);
		}
		JSONObject param1 = new JSONObject();

		param1.put("coresPerTask", "4");
		param1.put("priority", "high");
		param1.put("testplan", smartFolderAttributes.get("QC")[0]);
		
		JSONObject action = new JSONObject();
		action.put("params", param1);
		action.put("type", "qc");

		JSONArray actionarray = new JSONArray();
		actionarray.add(action);

		JSONObject main = new JSONObject();

		main.put("name", smartFolderAttributes.get("Name")[0]);
		main.put("match", "all");
		main.put("criteria", criteria);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid);
		filteradd.add(main.toJSONString());
		Boolean Response = false;
		try {
			Response = (Boolean) AdminBaton.execute("Planner.SmartFolders.addPreQCFilter", filteradd);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		return Response;
	}
	
	public boolean addPostQcAdvancedMode(String smartfolderid,HashMap<String, String[]> smartFolderAttributes) {
		
		ArrayList<String> list = new ArrayList<String>();
		JSONObject obj = new JSONObject();
		JSONObject array = new JSONObject();
		JSONArray criteria = new JSONArray();
		JSONObject action = new JSONObject();

		if (smartFolderAttributes.containsKey("QC Options")) {

			list.add(smartFolderAttributes.get("QC Options")[2]);
			array.put("operator", smartFolderAttributes.get("QC Options")[1]);
			array.put("left", smartFolderAttributes.get("QC Options")[0]);
			array.put("right", list);
			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Content")) {

			list.add(smartFolderAttributes.get("Content")[2]);
			array.put("operator", smartFolderAttributes.get("Content")[1]);
			array.put("left", smartFolderAttributes.get("Content")[0]);
			array.put("right", list);
			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("File Properties")) {

			array.put("operator", smartFolderAttributes.get("File Properties")[1]);
			array.put("left", smartFolderAttributes.get("File Properties")[0]);
			array.put("right", smartFolderAttributes.get("File Properties")[2]);
			criteria.add(array);
		}

		if (smartFolderAttributes.containsKey("Video")) {

			//list.add(smartFolderAttributes.get("Video")[2]);
			array.put("operator", smartFolderAttributes.get("Video")[1]);
			array.put("left", smartFolderAttributes.get("Video")[0]);
			array.put("right", smartFolderAttributes.get("Video")[2]);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Audio")) {

			//list.add(smartFolderAttributes.get("Audio")[2]);
			array.put("operator", smartFolderAttributes.get("Audio")[1]);
			array.put("left", smartFolderAttributes.get("Audio")[0]);
			array.put("right", smartFolderAttributes.get("Audio")[2]);

			criteria.add(array);
		}
		if (smartFolderAttributes.containsKey("Copy")) {
			JSONObject param1 = new JSONObject();
			param1.put("convention", "%FileName%.%FileExt%");
			param1.put("destination", smartFolderAttributes.get("Copy")[0]);
			action = new JSONObject();
			action.put("params", param1);
			action.put("type", "copy");
		}

		if (smartFolderAttributes.containsKey("Move")) {
			JSONObject param1 = new JSONObject();
			param1.put("convention", "%FileName%.%FileExt%");
			param1.put("destination", smartFolderAttributes.get("Move")[0]);
			action = new JSONObject();
			action.put("params", param1);
			action.put("type", "move");
		}
		JSONArray actionarray = new JSONArray();
		if (smartFolderAttributes.containsKey("Copy Report")) {
			// To add copy report action
			JSONObject copyReportparam1 = new JSONObject();
			JSONObject copyReportparam2 = new JSONObject();
			JSONObject copyReportparam3 = new JSONObject();
			JSONObject copyReportparam4 = new JSONObject();

			copyReportparam1.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam1.put("outputformat", "pdf");
			copyReportparam1.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);
			if(smartFolderAttributes.get("Copy Report")[2].equals("With File"))
				copyReportparam1.put("withFile", true);
			else
				copyReportparam1.put("withFile", false);
				

			copyReportparam2.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam2.put("outputformat", "xml");
			copyReportparam2.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);
			if(smartFolderAttributes.get("Copy Report")[2].equals("With File"))
				copyReportparam2.put("withFile", true);
			else
				copyReportparam2.put("withFile", false);

			copyReportparam3.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam3.put("outputformat", "xls");
			copyReportparam3.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);
			if(smartFolderAttributes.get("Copy Report")[2].equals("With File"))
				copyReportparam3.put("withFile", true);
			else
				copyReportparam3.put("withFile", false);

			copyReportparam4.put("destination", smartFolderAttributes.get("Copy Report")[0]);
			copyReportparam4.put("outputformat", "bvr");
			copyReportparam4.put("reportTemplate", smartFolderAttributes.get("Copy Report")[1]);
			if(smartFolderAttributes.get("Copy Report")[2].equals("With File"))
				copyReportparam4.put("withFile", true);
			else
				copyReportparam4.put("withFile", false);

			JSONObject action1 = new JSONObject();
			JSONObject action2 = new JSONObject();
			JSONObject action3 = new JSONObject();
			JSONObject action4 = new JSONObject();
			action1.put("params", copyReportparam1);
			action1.put("type", "copy report");
			action2.put("params", copyReportparam2);
			action2.put("type", "copy report");
			action3.put("params", copyReportparam3);
			action3.put("type", "copy report");
			action4.put("params", copyReportparam4);
			action4.put("type", "copy report");
			actionarray.add(action1);
			actionarray.add(action2);
			actionarray.add(action3);
			actionarray.add(action4);
		}
		actionarray.add(action);
		JSONObject main = new JSONObject();
		main.put("name", smartFolderAttributes.get("Name")[0]);
		main.put("match", "any");
		main.put("criteria", criteria);
		main.put("actions", actionarray);
		main.put("alerts", new JSONArray());

		Vector<String> filteradd = new Vector<String>();
		filteradd.add(smartfolderid);
		filteradd.add(main.toJSONString());

		Boolean Response = false;
		try {
			System.out.println("Filteradd" + filteradd);
			Response = (Boolean) AdminBaton.execute("Planner.SmartFolders.addPostQCFilter", filteradd);

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
		return Response;
	}
	
	
	//  *************************** REST API's Method *************************************
	/* author : Garima
	 * Method : register sf using rest api
	 * param  : folderPath , foldernName , folderDescription
	 * return : response of register sf
	 */
	
	public Response registerSFUsingRESTAPI(String streampath, String folderName, String folderDescription) throws UnsupportedEncodingException {
		String refreshPath = null;
		String temp = streampath;
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
			}
		}
		streampath = temp;
		
        Response response = null;        
        JSONObject json = new JSONObject();
        
        String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
        
        try {
            // Create the JSON object with the provided parameters
            json.put("path", streampath);
            json.put("name", folderName);
            json.put("description", folderDescription);
            
            String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders";        
            response = PureRest.accessPureRest()
                .getRestRequestAuthorization(token)
                .contentType(ContentType.JSON)
                .body(json.toString()) // Convert JSONObject to string
                .when()
                .post(url);
                
            System.out.println(response.asString());
        } catch (Exception e) {
            System.out.println("Smart Folder Register" + e.getMessage());
            e.printStackTrace();
        }
        
        return response;
    }


	public Response addFilterUsingRESTAPI(String sfid , org.json.JSONObject  json) throws UnsupportedEncodingException {
        Response response = null;        
       // JSONObject json = new JSONObject();
        String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
        try {
        	String url = PureRest.RestAPIBaseURL + "smartfolders/"+sfid+"/actions";    
        	
            response = PureRest.accessPureRest()
                .getRestRequestAuthorization(token)
                .contentType(ContentType.JSON)
                .body(json.toString()) // Convert JSONObject to string
                .when()
                .post(url);
            
        	
            } catch (Exception e) {
            System.out.println("Fil = " + e.getMessage());
            e.printStackTrace();
        }
        
        return response;
    }

	public void deleteAllScanRecords() {
		String query = "DELETE FROM smartfolders_scanrecord";
		try {
			Object rowsaffected = PostgresUtil.accessPostgresUtil().runQuery(query);
			this.objBrowser.objTLM
			.addReport(" [SmartFolder] : Rows Have been successfully deleted. Number of Rows deleted are >>" + rowsaffected.toString()  , 1,"EQ",1,1);
		} catch (Exception e1) {
			this.objBrowser.objTLM
			.addReport(" [SmartFolder] : Exception Occurred while deleting all rows"  , 1,"EQ",0,1);
		}
		
	}
	



	
}
