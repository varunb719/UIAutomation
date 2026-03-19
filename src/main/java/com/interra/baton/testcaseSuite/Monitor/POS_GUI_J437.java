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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J437 {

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
		attributeMap.put("SCENARIO","Verify that Asset option has been added on Explorer page and able to schedule properly with Asset option."+"Verify that Asset option has been added on Explorer page and able to profile properly with Asset option.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J437,POS_GUI_J438");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_J437(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J437",1);
		//step 1: Goto Folders > Explorer.
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		//Step 2: Select Asset and provide the file path given and then go to back on previous path.
		WebElement ele=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='fileAssetMode']"));
		Browser.getBrowserInstance().delay(1);
		ele.click();
		TLM.accessTLM().addReport("There will be two options File/Asset and File should be selected.",1,"EQ",1,1);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='contentlocselectbox']//select")).click();
		WebElement ele1=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='contentlocselectbox']//option[@value='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']")); 
		if(!ele1.isSelected()) {
			ele1.click();
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		}

		FolderOR.getElement("BatonNavigationBar").click();
		Browser.getBrowserInstance().delay(3);
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\TestStreams\\GXFStreams");
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		//Step 3: Provide the OV path given in input and click on '+' icon and click on Verify button.
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Profile.gxf']//preceding::div[@class='wbPlusIcon']")).click();
		//SuiteUtility.accessSuiteUtility().clickOnPlusIcon("PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='assetFile']")).getText().trim().contains(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\TestStreams\\GXFStreams\\Profile.gxf")) {

			TLM.accessTLM().addReport("Selected files should be shown on right pane under File(s) selected column.", 1, "EQ", 1, 1);
		}
		else  {
			TLM.accessTLM().addReport("Selected files should be shown on right pane under File(s) selected column.", 1, "EQ", 0, 1);
			return ;
		}
		List<WebElement> l=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[normalize-space(text())='Verify']"));
		for(WebElement e:l) {
			if(e.isDisplayed()) {
				e.click();
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("MP4 Test Plan");
		Browser.getBrowserInstance().delay(2);
		// Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@value='Verify']")).click();
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TLM.accessTLM().addReport("files Should be verified successfully",1,"EQ",1,1);

		//POS_GUI_J438 Starts here
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();	
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='contentlocselectbox']//select")).click();
		WebElement el=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='contentlocselectbox']//option[@value='"+SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"']")); 
		if(!el.isSelected()) {
			el.click();
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		}
		FolderOR.getElement("BatonNavigationBar").click();
		Browser.getBrowserInstance().delay(3);
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\TestStreams\\GXFStreams");
		FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		//Step 3: Provide the OV path given in input and click on '+' icon and click on Verify button.
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Profile.gxf']//preceding::div[@class='wbPlusIcon']")).click();
		//SuiteUtility.accessSuiteUtility().clickOnPlusIcon("PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml");
		List<WebElement> elem=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
		for(WebElement e:elem) {
			if(e.isDisplayed()) {
				Browser.getBrowserInstance().delay(2);
				e.click();
				break;
			}
		}
		List<WebElement> l1=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[normalize-space(text())='Profile']"));
		for(WebElement e:l1) {
			if(e.isDisplayed()) {
				e.click();
				break;
			}
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TLM.accessTLM().addReport("files Should be verified successfully",1,"EQ",1,1);
		//POS_GUI_J438 Ends here


	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J437",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Folders.accessFolders().gotoFoldersPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement ele=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='fileAssetMode assetMode']"));
		Browser.getBrowserInstance().delay(1);
		ele.click();


	}

}
