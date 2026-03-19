package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J277 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that proper error message is displayed if we try to enter alphabets in the field “Number of Tasks to be dumped in PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J277");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "");
	}

	public POS_GUI_J277(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J277", 1);
		
		Home.accessHome().clickDropdown("My Preferences");
		Browser.getBrowserInstance().delay(2);
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(2);
		List<WebElement> list1 = ElementParser.accessParser().getListOfElements("a", batonPopup);
		for (WebElement wb : list1) {
			if (null != wb.getAttribute("class")
					&& wb.getAttribute("class").equals("testplanBtnEnabled") && wb.getText().contains("Edit")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Edit Button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(wb), 1);
				try {
					wb.click();
				} catch (Exception e) {
				}
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(2);
		WebElement inputField = this.objBrowser.getDriverInstance().findElement(
			    By.xpath("//div[contains(@class,'dijitNumberTextBox')]//input[contains(@class,'dijitInputInner')]")
			);

			inputField.click();
			inputField.clear();
			inputField.sendKeys("ABC123");


		WebDriverWait wait = new WebDriverWait(this.objBrowser.getDriverInstance(), Duration.ofSeconds(10));
		
		WebElement tooltip = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//div[contains(@class,'dijitTooltipContents') and contains(text(),'Invalid Input')]")
		    )
		);
		
		String tooltipText = tooltip.getText();
		this.objBrowser.objTLM.addReport("[ Testcase] : The Invalid input Test is coming upon entering ALphaNumeric string the in My Preferences settings - Number of Tasks to be dumped in PDF", 1, "EQ", tooltipText.equals("Invalid Input")?1:0, 1 );
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J277", 1);
		
	}
}
