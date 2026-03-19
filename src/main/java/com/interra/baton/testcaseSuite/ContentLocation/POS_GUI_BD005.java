package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_BD005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"Verify Azure content location is successfully registered by valid credentials."
						+"Verify a new content location Azure storage is added.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BD005, POS_GUI_BD001");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_BD005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BD005 ..... ",
						1);

		// Go to Content Location Page
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Azure Storage");
		String accountName = Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
		WebElement accountNameInput = this.objBrowser.getDriverInstance().findElement(
		        By.name("account_name")
		);
		accountNameInput.sendKeys(accountName);

		String accountKey = Configuration.accessConfiguration().getAZURELocationCredentials("accountkey");
		WebElement accountKeyInput = this.objBrowser.getDriverInstance().findElement(
		        By.name("account_key")
		);
		accountKeyInput.sendKeys(accountKey);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Register");
		
		WebElement azureLocation = this.objBrowser.getDriverInstance().findElement(By.xpath("//a[text()='azure://interraautomationlocal']"));
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : Able to register Azure Content Location..... ",1, "EQ",azureLocation.isDisplayed()?1:0, 1 );
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BD005 ..... ",
						1);
		String contentLoc_path = "azure://"+Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(contentLoc_path, null);

	}

}
