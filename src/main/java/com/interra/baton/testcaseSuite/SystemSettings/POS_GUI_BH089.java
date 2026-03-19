package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class POS_GUI_BH089 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the system name is displayed in the bottom-right corner after refreshing the UI or reopening the browser");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH089");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_BH089(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH089", 1);

		List<HashMap<String, Object>> settingsList = new ArrayList<>();
		HashMap<String, Object> generalValueSettings = new HashMap<>();
	    HashMap<String, Object> generalValue = new HashMap<>();
	        
        // Correct way to add the key-value pair (no need for escape characters)
	    generalValue.put("system_name", "Interra TEST");
	    generalValueSettings.put("name", "general");
	    generalValueSettings.put("value", generalValue);

        // Add task_manager setting to the list
        settingsList.add(generalValueSettings);

        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
	    
	    WebUtility.accessWebUtility().refreshBrowser();
	    WebElement footerElem= Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='systemName']"));
	    TLM.accessTLM().addReport("<Interra Test> is displayed at the bottom-right corner of the page..", 1, "EQ", footerElem.getText().equals("Interra TEST")? 1: 0, 1);
		
	    
	    // Correct way to add the key-value pair (no need for escape characters)
	    settingsList = new ArrayList<>();
	    generalValue.put("system_name", "");
	    generalValueSettings.put("name", "general");
	    generalValueSettings.put("value", generalValue);

        // Add task_manager setting to the list
        settingsList.add(generalValueSettings);
        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH089", 1);
	}
}