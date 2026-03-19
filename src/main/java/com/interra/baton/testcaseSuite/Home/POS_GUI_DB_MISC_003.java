package com.interra.baton.testcaseSuite.Home;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_DB_MISC_003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that breadcrumbs is working properly in Baton Diagnostic page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_003");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_003(Browser browser) {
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
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_003", 1);

		WebElement element = ElementParser.accessParser().processElementAsForm("TOP_HEADER").getElementObj();
		for (WebElement elem : element.findElements(By.tagName("span"))) {
			if (elem.getAttribute("title").contains("Open Baton Diagnostics")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Successfully clicked on Open Baton Diagnostics.", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

		this.driver = Browser.getBrowserInstance().getDriverInstance();
		ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		String breadcrumbText = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[contains(@class,'breadcrumbs')]")).getText();

		int flag = 0;
		if (breadcrumbText.contains("Baton Health") && breadcrumbText.contains("/")
				&& breadcrumbText.contains("System Health Summary")) {
			flag++;
		}

		element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='System Metrics']"));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on System Metrics tab!!.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(element), 1);		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		breadcrumbText = null;
		breadcrumbText = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[contains(@class,'breadcrumbs')]")).getText();
		if (breadcrumbText.contains("System Metrics") && breadcrumbText.contains("/")
				&& breadcrumbText.contains("Baton Checker Server")) {
			flag++;
		}
		
		element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[@href='#/system-metrics/dashboard']"));
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Home icon on breadcrumb. !!.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(element), 1);
		
		breadcrumbText = null;
		breadcrumbText = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[contains(@class,'breadcrumbs')]")).getText();
		if (breadcrumbText.contains("System Metrics") && breadcrumbText.contains("/")
				&& breadcrumbText.contains("dashboard")) {
			flag++;
		}
		
		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_003 ] : It should open into new tab and directly reach to the details of baton diagnostics and Help Link is working fine  ......",
				1, "EQ", flag, 3);

		driver.close();
		driver.switchTo().window(tabs.get(0));

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_003", 1);
	}
}
