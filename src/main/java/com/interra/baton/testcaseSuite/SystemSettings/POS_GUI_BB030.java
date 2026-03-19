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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BB030 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if Setting \"Enable Database Profiling\" is Enabled then profile"
				+ " data of REST API is captured in Silk profile Tool in http://localhost:8080/Baton/silk/ under Resource Section");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("JIRA_ID", "BTN-52765");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB030");
	}

	public POS_GUI_BB030(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB030", 1);
		//clear previous all silk db data
		String returnMsg = RestApiCaller.accessRestApiCaller().clearALLSilkDB();
		System.out.println(returnMsg);
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", true);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().getListOfAllCheckers(null);
		RestApiCaller.accessRestApiCaller().getTaskInfoOfAllTask(null);
		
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
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : REST call data in request page. ", 1, "EQ",
				flag == 1 ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB030", 1);
		JSONObject obj_hidden_settings = new JSONObject();
		obj_hidden_settings.put("enable_db_profile", false);
		RestApiCaller.accessRestApiCaller().updateHiddenSetting(obj_hidden_settings, null);
	}
}