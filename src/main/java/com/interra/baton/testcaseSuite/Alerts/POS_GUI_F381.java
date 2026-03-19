package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F381 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new setting 'Send progress alert for running tasks periodically' is added in Baton system settings");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F381");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_F381 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F381.", 1);
		
		Navigator.navigateTo("Baton System Settings");
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		WebElement valueElement = this.objBrowser.getDriverInstance().findElement(
			    By.xpath("//th[normalize-space()='Send progress alert for running tasks after every']" +
			             "/following-sibling::td//span[contains(text(),'5')]")
			);
		
		TLM.accessTLM().addReport("[ExecuteTestcase] : Setting 'Send progress alert for running tasks after every' is avaiable and its vaue is set as 5 by default.",1,"EQ",valueElement.isDisplayed()?1:0, 1);
		
		valueElement.click();
		
		List<String> expectedValues = Arrays.asList("1", "2", "5", "10", "20");

		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));

		WebElement popup = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.cssSelector("div.dijitPopup.dijitMenuPopup")
		        )
		);
		
		
		List<WebElement> options = popup.findElements(
		        By.xpath(".//td[contains(@class,'dijitMenuItemLabel')]")
		);

		List<String> actualValues = new ArrayList<>();

		for (WebElement option : options) {
		    actualValues.add(option.getText().trim());
		}
		
		TLM.accessTLM().addReport("[ExecuteTestcase] : All the expected values are available in the dropdown.",1,"EQ",actualValues.equals(expectedValues)?1:0, 1);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F381.", 1);
	}

}
