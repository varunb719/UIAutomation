package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BB029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a hidden setting  \"Enable Database Profiling\" has been added in Hidden setting to dump Profiling Data of REST APIs of Baton");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB029");
	}

	public POS_GUI_BB029(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB029", 1);
		//clear previous all silk db data
		String returnMsg = SuiteUtility.accessSuiteUtility().clearSilkDB();
		
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		Map<String, Map<String, String>> hiddenSettingMap = WebUtility.accessWebUtility().getDefaultHiddenSettings();
		for (String key : hiddenSettingMap.keySet()) {
			if(key.equals("Baton Setting")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Default setting is OFF for [Enable Database Profiling]...", 1, "EQ",
						hiddenSettingMap.get("Baton Setting").get("Enable Database Profiling").equals("OFF") ? 1 : 0, 1);
				break;
			}
		}
		String silkURL = "http://localhost:8080/Baton/silk/requests/";
		Browser.getBrowserInstance().getDriverInstance().get(silkURL);
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("h2"));
		if(elem != null){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : No data in request page. ", 1, "EQ",
					elem.getText().equals("No matches found") ? 1 : 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB029", 1);
	}
}