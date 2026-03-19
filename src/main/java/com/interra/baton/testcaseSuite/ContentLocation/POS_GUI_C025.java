package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_C025 {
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
				"<Verify if “Disable validation of registered UNC/Shared locations” check is disable the also CL will be registered without login/password>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C025");
	}

	public POS_GUI_C025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		objBrowser.objTLM.addReport("[Testcase | executeTestcase] : Execution initiated for POS_GUI_C025...", 1);

		try {
			// Step 1: Disable UNC validation
			JSONObject objHiddenSettings = new JSONObject();
			objHiddenSettings.put("disable_unc_validation", false);
			RestApiCaller.accessRestApiCaller().updateHiddenSetting(objHiddenSettings, null);

			// Step 2: Navigate to Tasks
			WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);

			// Step 3: Delete existing Content Location
			String path = "\\\\" + SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
			RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, tokenID);

			// Step 4: Prepare Content Location registration data
			TreeMap<String, String> map = new TreeMap<>();
			map.put("Name *", "UncLocationPOS_GUI_C025");
			map.put("Location *", path);
			map.put("Login", "");
			map.put("Password", "");

			// Step 5: Register Content Location
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);

			// Step 6: Validate if Content Location exists
			boolean exists = ContentLoc.accessContentLoc().isContentLocationExists(path, 1);


		    TLM.accessTLM().addReport("[Testcase | POS_GUI_C025] : User is not able to register Content Location without providing"
		    		+ " login/password as expected.",1, "EQ", exists ? 1 : 0, 0);
	
		} catch (Exception e) {
			objBrowser.objTLM.addReport(
					"[Testcase | POS_GUI_C025] : Exception occurred during execution - " + e.getMessage(), 0);
			e.printStackTrace();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public void cleanState() {
		try {
			JSONObject objHiddenSettings = new JSONObject();
			// Not changing hidden setting as by default it should be unchecked
			objBrowser.objTLM.addReport("[Testcase | POS_GUI_C025] : Hidden settings reverted to default.", 1);
		} catch (Exception e) {
			objBrowser.objTLM.addReport(
					"[Testcase | POS_GUI_C025] : Exception occurred while cleaning state - " + e.getMessage(), 0);
			e.printStackTrace();
			}
	}
	
}
