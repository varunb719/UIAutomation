package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.List;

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

public class POS_GUI_BD003 {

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
				.put("SCENARIO","Verify while registering Azure storage account name and account key can not be left blank."
						+ "Verify while registering Azure storage name and storage type are mandatory and auto filled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BD003, POS_GUI_BD002");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_BD003(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BD003, POS_GUI_BD002 ..... ",
						1);

		// Go to Content Location Page
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Azure Storage");
		
		
		
		String xpath = "//span[text()='Blob Storage']";
		
		WebElement text_visible = this.objBrowser.getDriverInstance().findElement(By.xpath(xpath));

	    boolean text_displayed = text_visible.isDisplayed();
		
	    this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : Blob Storage is by default selected. ",1, "EQ",text_displayed?1:0, 1 );
	    
		
		String accountName = Configuration.accessConfiguration().getAZURELocationCredentials("accountname");
//		WebElement accountNameInput = this.objBrowser.getDriverInstance().findElement(
//		        By.name("account_name")
//		);
//		accountNameInput.sendKeys(accountName);
//
//		String accountKey = Configuration.accessConfiguration().getAZURELocationCredentials("accountkey");
//		WebElement accountKeyInput = this.objBrowser.getDriverInstance().findElement(
//		        By.name("account_key")
//		);
//		accountKeyInput.sendKeys(accountKey);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Register");
		
		int validationIconCount = 0;


		List<WebElement> rows = this.objBrowser.getDriverInstance().findElements(
		        By.xpath("//table[contains(@class,'locationFormTable')]//tr")
		);

		for (WebElement row : rows) {

		    List<WebElement> labelElements = row.findElements(
		            By.xpath(".//td[@class='label']")
		    );

		    if (labelElements.isEmpty()) {
		        continue;
		    }

		    String labelText = labelElements.get(0).getText().trim();

		    List<WebElement> icons = row.findElements(
		            By.xpath(".//input[contains(@class,'dijitValidationInner') and @readonly]")
		    );

		    boolean iconVisible = !icons.isEmpty() && icons.get(0).isDisplayed();

		    if ((labelText.equals("Account Name *") || labelText.equals("Account Key *"))
		            && iconVisible) {

		        validationIconCount++;
		        System.out.println("Visible validation icon for: " + labelText);
		    }
		}
		
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : Account Name and Key is mandatory to register Azure Location. ",1, "EQ",validationIconCount==2?1:0, 1 );
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Back");
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BD003 ..... ",
						1);
	}
}
