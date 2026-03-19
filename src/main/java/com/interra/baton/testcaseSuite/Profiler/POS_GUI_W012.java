package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Search on the basis of Stream name.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W012 , POS_GUI_W014 , "
				+ "POS_GUI_W017 , POS_GUI_W023 , POS_GUI_W024 , POS_GUI_W025, POS_GUI_W060");
		attributeMap.put("SVN_REVISION", "67951");
	}

	public POS_GUI_W012(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public final void executeTestcase() {
		
		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W012.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "Astral";

		JSONObject obj = new JSONObject();
		obj.put("locName", "Data5TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
				SharedStream.addElement("unc");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** SATA storage Location. */
		obj = new JSONObject();
		obj.put("locName", "Data6TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()).toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Baton.Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
				SharedStream.addElement("unc");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Baton.Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + File.separator + "C2614501.gxf", new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		/************************ Create TestPlan from profile. ***********************/
		ArrayList<String> list = new ArrayList<String>();
		list.add("C2614501.gxf");
		Profiler.accessProfiler().generateProfiledTestPlan(list, "POS_GUI_W012");

		Testplan.accessTestplan().openTestplan("POS_GUI_W012");
		Browser.getBrowserInstance().delay(5);
		/*************************
		 * Schedule a File
		 ****************************************************/
		Folders.accessFolders().scheduleTask(Path + File.separator + "HD056849.gxf", "POS_GUI_W012", "Normal");
		Browser.getBrowserInstance().delay(5);
		/******************** Disable content location. ********************/
		String[] contentLoc = new String[2];
		contentLoc[0] = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		contentLoc[1] = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		ContentLoc.accessContentLoc().disableConLocation(contentLoc, 1);

		/********************
		 * Validate for Disable content location.
		 ********************/
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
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
				// web.clear();
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM
						.addReport("The File or Folder path is set in Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		/************************
		 * Validate with toaster message.
		 ***********************/
		int flag1 = SuiteUtility.accessSuiteUtility().verifyToastContent("Registered location is disabled");
		TLM.accessTLM().addReport(" REPORT | Toaster Msg ] : Registered location is disabled, file could not profile.",
				1, "EQ", flag1, 1);

		/******************** Delete Content Location. ********************/
		String[] content = new String[2];
		content[0] = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		content[1] = SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation();
		ContentLoc.accessContentLoc().deleteConLocation(content, 1);

		/********************
		 * Validate for Delete content location.
		 ********************/
		Folders.accessFolders().gotoFoldersPage();
		Browser.getBrowserInstance().delay(5);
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
				// web.clear();
				web.sendKeys(Path);
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM
						.addReport("The File or Folder path is set in Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		/************************
		 * Validate with toaster message.
		 ***********************/
		int flag2 = SuiteUtility.accessSuiteUtility().verifyToastContent("Location not registered with Baton");
		TLM.accessTLM().addReport(" REPORT | Toaster Msg ] : Location not registered with Baton, so file not profiled.",
				1, "EQ", flag2, 1);

		/************************
		 * Create TestPlan from profile with same name.
		 ***********************/
		Profiler.accessProfiler().gotoProfiler();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb2 = elementparser.getElementObj();
		for (String element : list) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb2, element, "CheckBox", "ON", "Backward");
		}
		// Clicking on Generate Test Plan button
		elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb2 = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb2, "generatebtn");
		wb2 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);

		Profiler.accessProfiler().enterTestplanName("POS_GUI_W012");
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
		Browser.getBrowserInstance().delay(15);
		try {
			WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
			Browser.getBrowserInstance().delay(2);
		} catch (Exception error) {
		}
		/************************
		 * Validate with toaster message.
		 ***********************/
		/**
		 * Two toaster msg are generated. 1. Please specify a test plan name. 2. A Test
		 * Plan with the same name already exists. Please specify another name. this
		 * scenario only happen with automation not manual. we get 1 toaster msg through
		 * our API.
		 */

		int flag3 = SuiteUtility.accessSuiteUtility().verifyToastContent(
				SuiteUtility.accessSuiteUtility().getValue("\"Test Plan POS_GUI_W012 already exists\""));
		TLM.accessTLM().addReport(" REPORT | Toaster Msg ] : A Test Plan with the same name already exists", 1, "EQ",
				flag3, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		/************************
		 * Create TestPlan from profile with Special character.
		 ***********************/
		// "Test Plan Name is invalid" : is displayed for @ , +
		// "This is not a valid Testplan name. Kindly specify another name" : is
		// displayed for {,[,:,;,",<,>,?
		Profiler.accessProfiler().gotoProfiler();
		ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb3 = elementparser3.getElementObj();
		for (String element : list) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb3, element, "CheckBox", "ON", "Backward");
		}
		// Clicking on Generate Test Plan button
		elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb3 = elementparser3.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb3, "generatebtn");
		wb3 = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);

		WebUtilityNew.accessWebUtilityNew().setElementText(
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Test Plan Name", 2), "@+@+");

		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("VR_GENERATE_POPUP_BUTTON"));
		Browser.getBrowserInstance().delay(15);
		for (WebElement e1 : ElementParser.accessParser().getListOfElements("div", wb3)) {
			System.out.println("The Text of teh pop up is  " + e1.getText());
			if (e1.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Generate"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + e1.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e1) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(2);
				try {
					e1.click();
				} catch (Exception e) {
					TLM.accessTLM().addReport("Exception occured in clicking on GEnerate button " + e.getMessage(), 1,
							"EQ", 1, 0);
				}
				break;
			}
		}
		/************************
		 * Validate with toaster message.
		 ***********************/
		/**
		 * Two toaster msg are generated. 1. Please specify a test plan name. 2. Test
		 * Plan Name is invalid this scenario only happen with automation not manual. we
		 * get 1 toaster msg through our API.
		 */

		int flag4 = SuiteUtility.accessSuiteUtility()
				.verifyToastContent(SuiteUtility.accessSuiteUtility().getValue("\"Test Plan Name is invalid.\""));
		String msgDeleteALLTemplate = null;
		msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Test Plan Name is invalid.\""));
		TLM.accessTLM().addReport(" REPORT | Toaster Msg ] : Test Plan Name is invalid", 1, "EQ", flag4, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopup();

		/*************************
		 * Delete profile File
		 ************************************/
		String[] deleteProfiletask = { "C2614501.gxf" };
		Profiler.accessProfiler().deleteProfileTask(deleteProfiletask, 1);

		int flag = 1;
		try {
			ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
			WebElement wb = parse.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
				if (elem.getText().trim().equals("C2614501.gxf")) {
					flag = 0;
					break;
				}
			}
		} catch (Exception e) {
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : File deleted Successfully", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W012.", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/******************** Register Content Location. ***************************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/******************** Delete Profile file.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveAndImportTestPlan("POS_GUI_W012");
		/** SAS storage Location. */
		JSONObject obj = new JSONObject();
		obj.put("locName", "Data1TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** SATA storage Location. */
		obj = new JSONObject();
		obj.put("locName", "Data1TestStreams");
		obj.put("login", "batonQA");
		obj.put("password", "B@70nQ@D#c17");
		obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()).toString());
		SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				AdminBaton.execute("Baton.Setup.ContentLocations.registerContentLocation", SharedStream);
			} else {
				SharedStream = new Vector();
				obj = new JSONObject();
				obj.put("locName", "Data1TestStreams");
				obj.put("location", new File(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()).toString());
				SharedStream.addElement("san");
				SharedStream.addElement(obj.toJSONString());
				AdminBaton.execute("Baton.Setup.ContentLocations.registerContentLocation", SharedStream);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
