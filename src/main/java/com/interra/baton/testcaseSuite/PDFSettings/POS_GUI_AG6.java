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

public class POS_GUI_AG6 {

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
		attributeMap.put("SCENARIO", "Verify that logo can be browsed from a Shared location."
				+ "Verify that company name edit box can accept combination of alphanumeric char & special char successfully");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG6, POS_GUI_AG7");
		attributeMap.put("SVN_REVISION", "84604");
	}

	public POS_GUI_AG6(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG6, POS_GUI_AG7", 1);

		Navigator.navigateTo("Baton System Settings");
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump" + File.separator + "Bitmap"
				+ File.separator + "Tom_AllQualityErr64.jpg";
		String sharedpath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator+"BatonDump"+ File.separator+"WatchDump"+ File.separator+"play_1";
		SuiteUtility.accessSuiteUtility().filecopy(filepath, sharedpath);
		sharedpath = sharedpath+File.separator+"Tom_AllQualityErr64.jpg";
		driver = this.objBrowser.getDriverInstance();
		// CLick on edit button
		int flag1 = 0;
//		WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");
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
		
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").sendKeys("INTERRA@123");;
		//value = WebUtility.accessWebUtility().clickElement(driver.findElement(By.xpath("//div[@data-dojo-attach-point='save']")));
		value = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ", value, 1);

		ArrayList<WebElement> arr =(ArrayList<WebElement>) driver.findElements(By.xpath("//img[contains(@src, 'no_thumbnail')]"));

		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : User is able to upload LOGO", 1,"EQ", arr.size()==0?1:0, 1);
		int flag=0;
		String CName = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Company name").getAttribute("value");
		
		if(CName.contains("INTERRA@123")){
			flag++;
		}
		
		this.objBrowser.objTLM.addReport("[Testcase | executeTestcase] : Field Company Name accepts different alpha numberic combinationsload LOGO", 1,"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG6 ..... ", 1);
		Navigator.navigateTo("Baton System Settings");
		int flag1 = 0;
//		WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");
		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : EDIT BUTTON IS SHOWING  ",1,
				"EQ", editBtn, 1);
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").clear();
//		int SaveBtn = SuiteUtility.accessSuiteUtility().checkButtonExist("save");
		int SaveBtn = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ", SaveBtn, 1);
		}

}
