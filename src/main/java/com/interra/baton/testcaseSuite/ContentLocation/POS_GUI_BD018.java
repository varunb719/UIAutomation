package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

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

public class POS_GUI_BD018 {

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
						"Verify same content location can not be added twice."
						+ "Verify task limit is optional field while registering Azure storage and out of range pop up should appear if user try to enter task limit more than '999999999999999'");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID",  "POS_GUI_BD18, POS_GUI_BD21, POS_GUI_BD20");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_BD018(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BD018 ..... ",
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
		
		WebElement azureLocation = this.objBrowser.getDriverInstance().findElement(By.xpath("//a[text()='azure://"+accountName+"']"));
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : Able to register Azure Content Location..... ",1, "EQ",azureLocation.isDisplayed()?1:0, 1 );
		
		
//		POS_GUI_BD18
		TreeMap<String, String> map = new TreeMap<String, String>();
	    /** S storage Location.*/
		map.put("Name *", "AZURE2");
		map.put("Account Name *", accountName);
		map.put("Account Key *", accountKey);
		/** Register a Shared location */
		Object response_Azure = RestApiCaller.accessRestApiCaller().registerContentLocation("azure", map, null);
		System.out.println(response_Azure);
		
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : User Cannot Register Azure Content Location twice..... ",1, "EQ",response_Azure.toString().contains("Content Location with same path already exists")?1:0, 1 );
		
		String contentLoc_path = "azure://"+Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(contentLoc_path, null);
//		POS_GUI_BD21
		map = new TreeMap<String, String>();
	    /** S storage Location.*/
		map.put("Name *", "AZURE2");
		map.put("Account Name *", accountName);
		map.put("Account Key *", accountKey);
		map.put("Account Key *", accountKey);
		map.put("Task Limit", "0");
		
		/** Register a Shared location */
		response_Azure = RestApiCaller.accessRestApiCaller().registerContentLocation("azure", map, null);
		System.out.println(response_Azure);
		
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : User Cannot Register Azure Content Location with Task Limit set as 0..... ",1, "EQ",response_Azure.toString().contains("Tasklimit should be greater than 1.")?1:0, 1 );
		
		
//		POS_GUI_BD20
		map = new TreeMap<String, String>();
	    /** S storage Location.*/
		map.put("Name *", "AZURE2");
		map.put("Account Name *", accountName);
		map.put("Account Key *", accountKey);
		map.put("Account Key *", accountKey);
		map.put("Task Limit", "999999999999999");
		
		/** Register a Shared location */
		response_Azure = RestApiCaller.accessRestApiCaller().registerContentLocation("azure", map, null);
		System.out.println(response_Azure);
		
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : User Cannot Register Azure Content Location with task limit more than 999999999999999..... ",1, "EQ",response_Azure.toString().contains("[task_limit cannot be more than 2147483647]")?1:0, 1 );
		
		
		
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BD018 ..... ",
						1);
		String contentLoc_path = "azure://"+Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(contentLoc_path, null);

	}

}

