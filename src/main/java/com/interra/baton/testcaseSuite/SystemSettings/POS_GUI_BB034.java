package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;
import java.util.Vector;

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

public class POS_GUI_BB034 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that No Data of XML-rpc and Other OLd Rest API data is dumped if setting is enabled");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB034");
	}

	public POS_GUI_BB034(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB034", 1);
		//clear previous all silk db data
		String returnMsg = RestApiCaller.accessRestApiCaller().clearALLSilkDB();
		System.out.println(returnMsg);
		
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", true);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
		//Call XMLRPC API
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			System.out.println("No Task to delete");
		}
		String silkURL = "http://localhost:8080/Baton/silk/requests/";
		Browser.getBrowserInstance().getDriverInstance().get(silkURL);
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='data']"));
		if(elem != null){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Number of REST call data in request page. ", 1, "EQ",
					elem.findElements(By.tagName("a")).size() > 1 ? 1 : 0, 1);
		}
		int flag = 0;
		for (WebElement webElem : elem.findElements(By.xpath("//div[@class='path-div']"))) {
			if(webElem.getText().equals("/Baton")) {
				flag = 1;
			}
			if(webElem.getText().contains("/api/v1/")) {
				flag = 2;
			}
			if(webElem.getText().contains("deleteAllTasks")) {
				flag = 0;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Data of XML-rpc and Other OLd Rest API data is dumped if setting is enabled. ", 1, "EQ",
				flag == 0 ? 0 : 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB034", 1);
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", false);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
	}
}