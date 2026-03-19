package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG008 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that footer text edit box can accept combination of alphanumeric char with special car successfully");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG008");
		attributeMap.put("SVN_REVISION", "84604");
	}

	public POS_GUI_AG008(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG008", 1);
		Navigator.navigateTo("Baton System Settings");
		
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()  + "batonDump"+ File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		
		driver = this.objBrowser.getDriverInstance();
		// CLick on edit button
		//WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");
		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on Edit Button ", 1, "EQ", editBtn,1);
				
		// click on change link
		List<WebElement> ChangeLink = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink.get(0)), 1);//send path in choose file path
		driver.findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(filepath);
		// Click on upload button
		int value = WebUtility.accessWebUtility()
				.clickElement(driver.findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value,1);

		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").clear();		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").sendKeys("FOOTER@!#$");
		
		//WebElement SaveBtn = SuiteUtility.accessSuiteUtility().getDivElement("save");
		int SaveBtn = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ",SaveBtn, 1);
		
		ArrayList<WebElement> arr =(ArrayList<WebElement>) driver.findElements(By.xpath("//img[contains(@src, 'no_thumbnail')]"));
		
		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : User is able to upload LOGO", 1,"EQ", arr.size()==0?1:0, 1);
		int flag=0;
		
		Browser.getBrowserInstance().delay(5);
		String FooterText = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Footer text").getAttribute("value");
		System.out.println("Footer tect  =  " + FooterText);
		if(FooterText.contains("FOOTER@!#$")){
			flag++;
		}
		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : Field FOOTER accepts different alpha numberic combinationsload LOGO", 1,"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG008 ..... ", 1);
		RestApiCaller.accessRestApiCaller().updatePDFReportSetting("", "", "");
	}

}
