package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J439 {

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
		attributeMap.put("SCENARIO", "Verify that duration and start timecode id getting dispalyed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J439");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_J439(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J439",1);
		//step 1: Goto Folders > Explorer.
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		FolderOR.getElement("BatonNavigationBar").click();
		Browser.getBrowserInstance().delay(3);
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\TestStreams\\GXFStreams");
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Profile.gxf");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		System.out.println(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='duration'][1]//following::div[1]")).getText());
		System.out.println(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='Start_Time_Code'][1]//following::div[1]")).getText());
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='duration'][1]//following::div[1]")).getText().contains("0m 12s") && Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='Start_Time_Code'][1]//following::div[1]")).getText().contains("00:00:00:000")) {
			TLM.accessTLM().addReport("StartTimeCodeisverified",1,"EQ",1,1);
		}
		else {
			TLM.accessTLM().addReport("StartTimeCodeisverified",1,"EQ",0,1);
		}
		Testplan.accessTestplan().gotoTestplanPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		FolderOR.getElement("BatonNavigationBar").click();
		Browser.getBrowserInstance().delay(3);
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams/GXFStreams");
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Profile.gxf");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		System.out.println(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='duration'][1]//following::div[1]")).getText());
		System.out.println(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='Start_Time_Code'][1]//following::div[1]")).getText());
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='duration'][1]//following::div[1]")).getText().contains("0m 12s") && Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Summary']//following::td[text()='Start_Time_Code'][1]//following::div[1]")).getText().contains("00:00:00:000")) {
			TLM.accessTLM().addReport("StartTimeCodeisverified",1,"EQ",1,1);
		}
		else {
			TLM.accessTLM().addReport("StartTimeCodeisverified",1,"EQ",0,1);
		}

	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J439",1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
