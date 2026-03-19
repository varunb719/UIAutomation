package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG11 {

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
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that company name edit box can accept unicode char successfully");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG11");
		attributeMap.put("SVN_REVISION", "84604");
	}

	public POS_GUI_AG11(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG11", 1);

		Navigator.navigateTo("Baton System Settings");
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+"batonDump"+ File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		
		driver = this.objBrowser.getDriverInstance();
		// CLick on edit button
		int flag1 = 0;
//		WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : EDIT BUTTON IS SHOWING  ",1,
				"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		// click on change link
		List<WebElement> ChangeLink = SuiteUtility.accessSuiteUtility().getlinkText("Change");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Change link. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(ChangeLink.get(0)), 1);//send path in choose file path
		driver.findElement(By.xpath("//input[@data-dojo-attach-point='logoFile']")).sendKeys(filepath);
		// Click on upload button
		int value = WebUtility.accessWebUtility()
				.clickElement(driver.findElement(By.xpath("//a[@data-dojo-attach-point='upload']")));
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on UPLOAD button ", 1, "EQ", value,1);

		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").clear();
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").sendKeys("복사");;
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").sendKeys("주기");
		
		
//		int save = WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("save"));
		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ", save, 1);
		
		ArrayList<WebElement> arr =(ArrayList<WebElement>) driver.findElements(By.xpath("//img[contains(@src, 'no_thumbnail')]"));
		
		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : User is able to upload LOGO", 1,"EQ", arr.size()==0?1:0, 1);
		int flag=0;
		String  CompanyName1  = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Company name").getAttribute("value");
		String FooterText1 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Footer text").getAttribute("value");
		
		System.out.println("CompanyNAme  =  " + CompanyName1);
		System.out.println("Footer tect  =  " + FooterText1);
		if(CompanyName1.contains("복사") && FooterText1.contains("주기")){
			flag++;
		}
		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : Field FOOTER adn Company Name accepts KOREAN characters", 1,"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG11 ..... ", 1);
		ReportTemplates.accessReportTemplates().gotoPDFReportSettings();
		int value = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on Edit Button ", 1, "EQ", value,1);
		
		//click on delete button 
		driver.findElement(By.xpath("//input[@name='footer' and @value='주기']")).clear();
		driver.findElement(By.xpath("//input[@name='companyName' and @value='복사']")).clear();
		
		value = WebUtility.accessWebUtility().clickElement(driver.findElement(By.xpath("//div[@title='Delete']")));
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on Delete Button ", 1, "EQ", value,1);
		
		 value = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		 this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ", value, 1);
	}

}
