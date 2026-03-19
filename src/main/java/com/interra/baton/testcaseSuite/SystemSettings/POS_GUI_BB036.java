package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.RestCall;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import io.restassured.response.Response;

public class POS_GUI_BB036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Now Baton REST API Are displayed in New Rapidoc Document");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB036");
	}

	public POS_GUI_BB036(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB036", 1);
		HashMap<String, String> docMap = new HashMap<>();
		docMap.put("Upload License Files" , "POST /api/v1/license");
		docMap.put("Register a Checker Server" , "POST /api/v1/checkers");
		docMap.put("Register a Content Location" , "POST /api/v1/locations");
		docMap.put("Create a New Test Plan", "POST /api/v1/testplans");
		docMap.put("Create a Task", "POST /api/v1/tasks");
		docMap.put("Get Operation on a Specific Task", "GET /api/v1/tasks/{id}/{actions}");
		docMap.put("Get Requested and Used Cores", "GET /api/v1/tasks/used_cores");
		docMap.put("Search Tasks", "GET /api/v1/tasks/search_tasks");
		docMap.put("Generate Report for a Task", "GET /api/v1/reports/{taskid}");
		docMap.put("Perform Review Actions on Task Report", "PUT /api/v1/reports/{taskid}/actions");
		docMap.put("Manage Task Report Review", "POST /api/v1/reports/{taskid}/actions");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String URL = "http://localhost:8080/api/docs";
		String urlToRead = this.objBrowser.getBrowserURL() + "/api/docs";
		Response resp = RestCall.accessRestCall().doGet(urlToRead, null);
		Browser.getBrowserInstance().getDriverInstance().get(urlToRead);
		WebElement webElem = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//rapi-doc[@spec-url='/docs/Rapidoc/openapi.yaml']"));
		int flag = 0;
		for (String key : docMap.keySet()) {
			if(webElem.getText().contains(docMap.get(key)) && webElem.getText().contains(key)) {
				flag += 1;
			}
		}
		System.out.println(flag);
		
		/*** Validate the REST API Doc displayed. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : REST API Doc displayed. ", 1, "EQ",
				webElem != null ? 1 : 0, 1);
		/*** Validate the REST API Doc displayed. **/
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List of APIs mentioned in Input up to 9.3 Release. ", 1, "EQ",
				flag, 11);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB036", 1);

	}
}