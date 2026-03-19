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
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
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

public class POS_GUI_BB041 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that In Authentication, if wrong token is added  then proper error message is getting displayed");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BB041");
	}

	public POS_GUI_BB041(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BB041", 1);
		
		String token = RestApiCaller.accessRestApiCaller().getAPIToken();
		System.out.println(token);
		
		String urlToRead = this.objBrowser.getBrowserURL() + "/api/docs";
		
		Browser.getBrowserInstance().getDriverInstance().get(urlToRead);
		WebElement rapidoc = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("rapi-doc"));
		SearchContext shadow = rapidoc.getShadowRoot();
		WebElement authLink = shadow.findElement(By.cssSelector("div#link-auth"));

		if(authLink.getText().strip().equals("Authentication")) {
			WebUtility.accessWebUtility().clickElement(authLink);
		}
		// Find input field inside shadow root using CSS selector
		WebElement tokenField = shadow.findElement(By.cssSelector("input[placeholder='api-token']"));

		// Enter the token (replace with your actual token string)
		tokenField.sendKeys(token+"wrongkey");
		// Find button inside shadow root using CSS selector with multiple classes
		List<WebElement> buttonList = shadow.findElements(By.cssSelector("button.m-btn.thin-border"));
		for (WebElement elm : buttonList) {
			if(elm.getText().equals("SET")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on set button for check the API token. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elm), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		// Get text from the span element inside shadow DOM using CSS selector
		String authMsg = shadow.findElement(By.cssSelector("span#auth-msg-tokenAuth")).getText();
		System.out.println(authMsg);
		
		// Read and validate text content
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on set button after applying wrong for API Key token should be invalid.. ", 1, "EQ",
				authMsg.contains("❌ Invalid token") ? 1: 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BB041", 1);

	}
}