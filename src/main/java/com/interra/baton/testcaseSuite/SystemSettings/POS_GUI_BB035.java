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

public class POS_GUI_BB035 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if Setting Enable Database Profiling is disabled but Enable Debug Messages in logs setting enabled then also no data of profiling should be logged");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB035");
		attributeMap.put("JIRA_ID", "BTN-52323");
	}

	public POS_GUI_BB035(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB035", 1);
		
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", false);
		obj_hidden_settings.put("show_debug_msgs", true);
		String msg = RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
		System.out.println(msg);
		
		//clear previous all silk db data
		String returnMsg = SuiteUtility.accessSuiteUtility().clearSilkDB();
		System.out.println(returnMsg);
		
		RestApiCaller.accessRestApiCaller().getListOfAllCheckers(null);
		
		String silkURL = "http://localhost:8080/Baton/silk/requests/";
		Browser.getBrowserInstance().getDriverInstance().get(silkURL);
		
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='data']"));
		int flag = 0;
		for (WebElement webElem : elem.findElements(By.xpath("//div[@class='path-div']"))) {
			if(webElem.getText().contains("/api/v1/checkers")) {
				flag = 1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Data of XML-rpc and Other OLd Rest API data is dumped if setting is enabled. ", 1, "EQ",
				flag == 0 ? 0 : 1, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB035", 1);
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("show_debug_msgs", false);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
	}
}