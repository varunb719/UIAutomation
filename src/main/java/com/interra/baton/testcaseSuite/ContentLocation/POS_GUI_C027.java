package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class POS_GUI_C027 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private XmlRpcClient AdminBaton;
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
		attributeMap.put("TESTCASE_ID", "POS_GUI_C027");
	}

	public POS_GUI_C027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C027 ..... ", 1);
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
		
//		JSONObject hiddenSetting = new JSONObject();
//		hiddenSetting.put("disable_unc_validation", "on");
//		RestApiCaller.accessRestApiCaller().updateHiddenSetting(hiddenSetting, null);
		
		
		WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);
		/* Delete existing Content Location */
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, tokenID);
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "UncLocationPOS_GUI_C026");
		map.put("Location *", path);
		map.put("Login", "mediaa");
		map.put("Password", "mediaa");
		/** Register a Shared location */
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
//		Boolean isLocationExist = RestApiCaller.accessRestApiCaller().isContentLocationExists_API(path, 1);
//		if (isLocationExist) {
//			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_C026 ] : CL registered without login/password", 1);
//		} else {
//			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_C026 ] : CL registered without login/password", 0);
//		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(path+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(30);
		WebElement el = MonitorTaskOR.getElement("TASK_STATUS");
		if (el.getAttribute("src").contains("ready")) {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | POS_GUI_C027 ] : CL registered with wrong login/password but unable to verify file",
					1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ Testcase | POS_GUI_C026 ] : CL registered with wrong login/password but unable to verify file",
					0);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A001 ..... ", 1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, tokenID);
		try {
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		WebElement check = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Disable authentication for registered UNC/Shared Locations");
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance())
				.executeScript("arguments[0].scrollIntoView(true);", check);
		if (check.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box. ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}
		}
		catch(Exception e) {
			
		}
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "UncLocationPOS_GUI_C026");
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath());
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		/** Register a Shared location */
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);

	}

}
