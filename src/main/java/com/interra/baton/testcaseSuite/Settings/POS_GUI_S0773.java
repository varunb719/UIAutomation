package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0773{

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to add csv file only");
		attributeMap.put("JIRA_ID", "BTN-34841");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0769");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0773(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		try {

			 Navigator.navigateTo("E-mail Address Book");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    String csvPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump" + File.separator
		                        + "EmailAlertTemplate" + File.separator + "POS_GUI_S0773_ContactList.txt";

		   
		    System.out.println(csvPath);
		    WebUtility.accessWebUtility().selectFormButton(null, "Import Contacts");
		    Browser.getBrowserInstance().delay(2);

		    // Locate <input type="file" name="contactsFile"> and upload invalid file
		    WebElement fileInput = Browser.getBrowserInstance().getDriverInstance()
		            .findElement(By.xpath("//input[@type='file' and @name='contactsFile']"));

		    fileInput.sendKeys(csvPath);
		  
		    Browser.getBrowserInstance().delay(2);

		   SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Import");

		   
		    // Validate toast message
		    SuiteUtility.accessSuiteUtility().verifyToastContent("Please upload a CSV file only");

		}
		catch (Exception e) {
		    TLM.accessTLM().addReport(
		        "[Import Contacts] Exception: " + e.getMessage(),
		        0, "EQ", 0, 1
		    );
		    e.printStackTrace();
		}
	
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0769.", 1);
//		
	}
		
	
}

