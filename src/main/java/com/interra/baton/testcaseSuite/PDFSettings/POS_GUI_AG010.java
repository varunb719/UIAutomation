package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that application prompt error message when user enter non-existing path of company logo.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG010");
	}

	public POS_GUI_AG010(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG010", 1);
		Navigator.navigateTo("Baton System Settings");
		
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()  + "batonDump"+ File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		String copyImagePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()  + "batonDump"+ File.separator + "Bitmap"
				+ File.separator + "photo_copy.jpg";
		Path source = Path.of(filepath);
        Path destination = Path.of(copyImagePath);

        try {
			Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			e.printStackTrace();
		}

        System.out.println("Image copied successfully!");
		
		WebDriver driver = this.objBrowser.getDriverInstance();
		// CLick on edit button
		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on Edit Button ", 1, "EQ", editBtn,1);
				
		// click on change link
		List<WebElement> ChangeLink = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink.get(0)), 1);//send path in choose file path
		driver.findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(copyImagePath);
		
		File file = new File(copyImagePath);

        if (file.exists() && file.delete()) {
            System.out.println("Image deleted successfully");
        } else {
            System.out.println("Failed to delete image or file not found");
        }
		// Click on upload button
		int value = WebUtility.accessWebUtility()
				.clickElement(driver.findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value,1);

		String toasterMsg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[Testcase | POS_GUI_AG010] : Unable to read the file.....", 1,"EQ", toasterMsg.equals("Unable to read the file: photo_copy.jpg")? 1: 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG010 ..... ", 1);
	}
}
