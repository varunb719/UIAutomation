package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import io.restassured.response.Response;

import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class POS_GUI_C024 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify if “Disable validation of registered UNC/Shared locations“check is enable so CL will be registered without login/password>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C024");
	}

	public POS_GUI_C024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A001 ..... ", 1);
		/**** Goto Baton Hidden settings page > Baton settings. ****/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		WebElement check = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Disable authentication for registered UNC/Shared Locations");
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance())
				.executeScript("arguments[0].scrollIntoView(true);", check);
		if (check.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already checked ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box. ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}

		WebElement click = CommonUtility.getElement("SAVE");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(click), 1);
		WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);
		/* Delete existing Content Location */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, tokenID);

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "UncLocationPOS_GUI_C024");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath());
		map.put("Login", "");
		map.put("Password", "");
		/** Register a Shared location */
		/* Validate Content Location is registered or not */
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		if (ContentLoc.accessContentLoc().isContentLocationExists(path, 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_C026 ] : CL registered without login/password", 1);
		} else {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_C026 ] : CL registered without login/password", 0);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A001 ..... ", 1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, tokenID);
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		WebElement check = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Disable authentication for registered UNC/Shared Locations");
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance())
				.executeScript("arguments[0].scrollIntoView(true);", check);
		if (check.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box. ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}

		WebElement click = CommonUtility.getElement("SAVE");

	}
}
