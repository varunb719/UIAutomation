package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.stream.Collectors;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_A_768 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on one content location: Verify that custom values added for Frame rate in smart folder are shown in ascending order for  Pre qc filter.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_768");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_768(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_768 ..... ",

				1);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_768");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_768", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		
		
		SmartFolder.accessSmartFolder().clickonAddFilter(path);
		
		
		WebDriver driver = this.objBrowser.getDriverInstance();
		WebElement filterInput = driver.findElement(By.xpath("//input[@data-dojo-attach-point='filtername']"));
		filterInput.clear();
		filterInput.sendKeys("PREQC");
		
		WebElement categoryDropdown = driver.findElement(By.xpath("//select[@data-dojo-attach-point='categorydom']"));
		Select select = new Select(categoryDropdown);
		select.selectByVisibleText("Video");
		WebElement subcategoryDropdown = driver.findElement(By.xpath("//select[@data-dojo-attach-point='subcategorydom']"));
		select = new Select(subcategoryDropdown);
		select.selectByVisibleText("Frame Rate");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement addCustomBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-dojo-attach-point='addcustominput']//div[@class='folder_edit_click']")));

		addCustomBtn.click();
		
		WebElement customInput = driver.findElement(By.xpath("//input[@data-dojo-attach-point='custominput']"));
		customInput.clear();
		customInput.sendKeys("2");
		customInput.sendKeys(Keys.ENTER);
		
		customInput = driver.findElement(By.xpath("//input[@data-dojo-attach-point='custominput']"));
		customInput.clear();
		customInput.sendKeys("45");
		customInput.sendKeys(Keys.ENTER);
		selectMultiValue(driver, "2");
		selectMultiValue(driver, "14.985 Frames/s");
		selectMultiValue(driver, "45");

		
		
		
		
		
		
		
		
		
		
		WebElement actionTypeDropdown = driver.findElement(By.xpath("//select[@data-dojo-attach-point='actiontypeselect']"));

		select = new Select(actionTypeDropdown);
		select.selectByVisibleText("Do Nothing");
		
		WebElement addButton = driver.findElement(By.xpath("//input[@data-dojo-attach-point='saveBtn']"));
		addButton.click();
		
		SmartFolder.accessSmartFolder().openSmartFolderFilter("PREQC");
		
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement editButton = wait.until(
		        ExpectedConditions.elementToBeClickable(
		            By.xpath("//button[@data-dojo-attach-point='editFilterButton']")
		        )
		);

		editButton.click();
		
		
		
		int finalValue = assertSelectedValuesExactOrder(driver);
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : The Values found in ascending Order. ",1, "EQ", finalValue==1?1:0 , 1);
		
		
		
		
	}
	
	public void openFrameRateDropdownIfNeeded(WebDriver driver) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    By panelLocator = By.xpath("//div[@data-dojo-attach-point='multiselecteditablechecks']");

	    boolean isOpen = false;
	    try {
	        WebElement panel = driver.findElement(panelLocator);
	        isOpen = panel.isDisplayed();
	    } catch (Exception ignore) {}

	    if (!isOpen) {
	        WebElement dropdown = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[@data-dojo-attach-point='multiselecteditablecontainer']")
	            )
	        );
	        dropdown.click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));
	    }
	}

	
	
	public int assertSelectedValuesExactOrder(WebDriver driver) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Ensure dropdown is open
	    openFrameRateDropdownIfNeeded(driver);

	    // 1️⃣ Collect labels in the FIRST span block (selected items)
	    List<WebElement> selectedLabels = wait.until(
	        ExpectedConditions.visibilityOfAllElementsLocatedBy(
	           By.xpath("//div[@data-dojo-attach-point='multiselecteditablechecks']/span[1]//label")
	        )
	    );

	    List<String> actualTexts = selectedLabels.stream()
	            .map(el -> el.getText().trim())
	            .collect(Collectors.toList());

	    List<String> expectedTexts = Arrays.asList(
	            "2",
	            "14.985 Frames/s",
	            "45"
	    );
	    int flag = 1;
	    if (!actualTexts.equals(expectedTexts)) {
//	        throw new AssertionError("Selected values are not in correct ascending order.\n" +
//	                                 "Expected: " + expectedTexts + "\n" +
//	                                 "Actual:   " + actualTexts);
//	        
	    	flag=0;
	    }

	    return flag;
	}

	
	
	
	
	
	public void selectMultiValue(WebDriver driver, String labelText) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    By panelLocator = By.xpath("//div[@data-dojo-attach-point='multiselecteditablechecks']");

	    boolean isOpen = false;
	    try {
	        WebElement panel = driver.findElement(panelLocator);
	        isOpen = panel.isDisplayed();
	    } catch (Exception ignore) {}

	    if (!isOpen) {
	        WebElement dropdown = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[@data-dojo-attach-point='multiselecteditablecontainer']")
	            )
	        );
	        dropdown.click();
	    }

	    wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));

	    String xpath = String.format(
	        "//div[@data-dojo-attach-point='multiselecteditablechecks']//label[normalize-space(text())='%s']",
	        labelText
	    );

	    WebElement label = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
	    label.click();
	}


	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_768 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_768";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);

	}

}
