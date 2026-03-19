package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String[]> map1;
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is unable to upload a logo of unspecified type.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG017");
		attributeMap.put("SVN_REVISION", "95026");
	}

	public POS_GUI_AG017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG017", 1);
		
		Navigator.navigateTo("Baton System Settings");
		
		/**Click on Edit button**/
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/***Now look for popup**/
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator + "batonDump"+ File.separator + "Bitmap"
				+ File.separator + "test_upload_AG17.txt";
		// click on change link
        List<WebElement> ChangeLink = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink.get(0)), 1);//send path in choose file path
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(filepath);
		// Click on upload button
		int value = WebUtility.accessWebUtility()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value,1);

		int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid extension. Only jpeg/jpg/png/gif/bmp images are acceptable.");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : .txt format is not valid. Correct toaster message appears. ", 1, "EQ", toaster, 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		/***look for .fs format***/
		filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator + "batonDump" + File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64_Test.fs";
		
		List<WebElement> ChangeLink1 = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		Browser.getBrowserInstance().delay(2);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink1.get(0)), 1);
		Browser.getBrowserInstance().delay(2);
		//send path in choose file path
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(filepath);
		// Click on upload button
//		int value1 = WebUtility.accessWebUtility()
//				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
//		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value1,1);
		toaster =0;
		toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid extension. Only jpeg/jpg/png/gif/bmp images are acceptable.");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : .fs format is not valid. Correct toaster message appears. ", 1, "EQ", toaster, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		/***look for .db format***/
		filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"+File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64_Test_Extn.db";
		Browser.getBrowserInstance().delay(2);
		List<WebElement> ChangeLink2 = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink2.get(0)), 1);//send path in choose file path
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(filepath);
		// Click on upload button
//		int value2 = WebUtility.accessWebUtility()
//				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
//		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value2,1);
		toaster =0;
		toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid extension. Only jpeg/jpg/png/gif/bmp images are acceptable.");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : .db format is not valid. Correct toaster message appears. ", 1, "EQ", toaster, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG017. ", 1);
		/***Delete the existing Report Template**/
//		ArrayList<String> array = new ArrayList<String>();
//		array.add("Copy Baton Container ReportAG17");
//		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}

}
