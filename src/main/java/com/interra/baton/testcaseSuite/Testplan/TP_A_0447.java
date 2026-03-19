package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0447 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Inactive test plan Should not be Selectable During manual Scheduling"
				+ "Verify that Dashboard Alert is Displayed if any Inactive Test plan is Present in Test plans List"
				+ "Inactive test plan Should not be Displayed in Creation And Smart Folder Assignment");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0447, TP_A_0450, TP_A_0459");
		attributeMap.put("SVN_REVISION", "77807");
		attributeMap.put("Edition", "NotStandard");

	}
	public TP_A_0447(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		int flag=0;
		String filepath = "10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1.xml";
		
		Testplan.accessTestplan().importTestplan(filepath);
		objBrowser.delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("SCHEDULE_FILE_BUTTON"));
		objBrowser.delay(1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();	
		System.out.println(SuiteUtility.accessSuiteUtility().getSharedStreamPath());
		System.out.println(Path + "\\MXFStreams\\3Zero2TV" );
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		SmartFolderOR.getElement("BatonNavigationBar").click();
//		SmartFolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Path + "\\MXFStreams\\3Zero2TV");
//		SmartFolderOR.getElement("INPUT_BatonNavigationBar").click();
//		SmartFolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER);

		Folders.accessFolders().searchFilePathUsingBreadCrumb(Path + "\\MXFStreams\\3Zero2TV\\");
		
		String xp = "//div[text()='SV07566.mxf']//preceding::input[1]";
		WebElement checkbox = objBrowser.getDriverInstance().findElement(By.xpath(xp));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(checkbox);
		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("VERIFY_BUTTON"));	
		
		//searches for the radio button with attribute disabled before the fiven inactive test plan name
		flag = objBrowser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[.//div[text()='10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1']]//preceding-sibling::td//input[@disabled]")).size();
		
		TLM.accessTLM().addReport("[ TP_A_0447 | Test case  ]  VERIFICATION OF THE RADIO BUTTON BEING DISABLED BEFORE INACTIVE TP.", 1, "EQ", flag,1);
		objBrowser.delay(0.5);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		objBrowser.delay(1);

		//Other at end///////////////////////////////////////////////////////////////
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		map1= new TreeMap<String, String[]>();
		System.out.println(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator 
				+ "3Zero2TV");
		map1.put("Path",new String[]{SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator 
				+ "3Zero2TV"});
		map1.put("Name:",new String[]{ "SmartFolderUnicode"});
		map1.put("Description:", new String[]{"SmartFolderUnicode without Settings"});
		
		objBrowser.delay(1);
		Browser.getBrowserInstance().setAPIStepMark(4);
		SmartFolder.accessSmartFolder().registerSmartFolder(map1);
		
		Browser.getBrowserInstance().delay(3);
		
		objBrowser.getDriverInstance().findElement(By.xpath("//input[@value='Continue']")).click();
		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='browseBtn']")));	
		flag =0;
		
		flag = objBrowser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[.//div[text()='10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1']]//preceding-sibling::td//input[@disabled]")).size();
		
		TLM.accessTLM().addReport("[ TP_A_0459 | Test case  ]  VERIFICATION OF THE RADIO BUTTON BEING DISABLED BEFORE INACTIVE TP WHILE REGISTERING SF.", 1, "EQ", flag,1);
		
		objBrowser.delay(0.5);
		WebElement pop = objBrowser.getDriverInstance().findElement(By.xpath("//span[text()='Choose Test Plan']//following-sibling::span[@class='dijitDialogCloseIcon']"));
//		System.out.println(pop.getText());
		pop.click();
		
		//WebUtilityNew.accessWebUtilityNew().clickElement(pop.findElement(By.cssSelector(".dijitDialogCloseIcon")));
		objBrowser.delay(0.5);

		pop = objBrowser.getDriverInstance().findElement(By.xpath("//span[text()='Smart Folder : Pre-QC Filter']//following-sibling::span[@class='dijitDialogCloseIcon']"));
//		System.out.println(pop.getText());
		pop.click();
		
		//WebUtilityNew.accessWebUtilityNew().clickElement(pop.findElement(By.cssSelector(".dijitDialogCloseIcon")));
		objBrowser.delay(5);
		
		//TP_A_0450
		flag =0;
//		TLM.accessTLM().addReport("Opening dashboard or Baton health. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("BATON_HEALTH")), 1);
//		objBrowser.delay(1);
//		String sysAlertsContent = CommonUtility.getElement("SYSTEM_ALERTS_BATON_HEALTH").getText();
//		System.out.println("ALERTTEXT>>>" + sysAlertsContent);
		
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		Browser.getBrowserInstance().delay(5);
		
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		
		for (String str : list) {
			if (str.contains(
					"Testplan 10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1 is inactive")) {
				flag = 1;
				break;
			}
		}
		
//		if(sysAlertsContent.contains("Testplan Alllogandcheckenabledwithrestriction_5.4 is inactive"))
//			flag=1;

		TLM.accessTLM().addReport("[ TP_A_0450 | Test case  ]  VERIFICATION OF THE INACTIVE TEST PLAN MESSAGE.", 1, "EQ", flag,1);
	
	}
	
	/*******************
	 * Clean the State
	 * 
	 * @throws XmlRpcException
	 * *
	 *******************/

	public final void cleanState() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0447", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1");
	}

	
}