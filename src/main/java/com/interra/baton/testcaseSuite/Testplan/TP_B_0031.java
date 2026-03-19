package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_B_0031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton shows correct log/check status and restriction field in 'Version viewer' if test plan name and version name are in Unicode chars ."
				+ "Verify that user can save a test plan  as a different version with version name in UNICODE");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0030,TP_B_0031, TP_B_0032");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0031 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		int flag =0;
		//TP_B_32
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "뮻ㅇㄷㄹ호", "OK");
		Browser.getBrowserInstance().delay(10);
		TestplanNew.accessTestplanNew().openTestplan("뮻ㅇㄷㄹ호");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("Active Format");
		TestplanNew.accessTestplanNew().setLogForFeature("Active Format");
		TestplanNew.accessTestplanNew().setCheckForFeature("Active Pixels");
		TestplanNew.accessTestplanNew().setLogForFeature("Active Pixels");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		TestplanNew.accessTestplanNew().openTestPlanTab("Supported Formats");
		
		String Xpath = "//span[text()='Containers']";
		WebElement el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		el1.click();
		Browser.getBrowserInstance().delay(5);
		Xpath = "//span[text()='Elementary Video Formats']";
		el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		el1.click();
		Browser.getBrowserInstance().delay(3);
		WebElement el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Cineon Video");
		
	//	SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
//		el = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("DPX Video");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 0);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TLM.accessTLM().addReport("Clicking on button to save the changes in formats", 1, "EQ",1, 1);
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().openTestplan("뮻ㅇㄷㄹ호");
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		TestplanNew.accessTestplanNew().openTestPlanTab("Versions");
		
		//text box
		el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='commentBox']"));
		if(WebUtilityNew.accessWebUtilityNew().setElementText(el, "뮻ㅇㄷㄹ호")==1)
			flag++;
		
		//btn-1
		if(1==WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@value='Save new version' and @type='button']"))))
			flag++;
		
//		SuiteUtility.accessSuiteUtility().verifyToastContent("saved successfully");
					
		//btn-2
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//input[@value='Export Test Plan with all versions' and @type='button']")).size()>0)
			flag++;
				
		//actions
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@class='darkdelete']")).size()>0)
			flag++;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@class='versionretrieve']")).size()>0)
			flag++;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@class='exportimg']")).size()>0)
			flag++;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@class='versionimg']")).size()>0)
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF ALL UI ELEMENTS", 1, "EQ", flag ,7);
		//TP_B_30
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setCheckboxWithName("Active Format", 1);
		TestplanNew.accessTestplanNew().setCheckboxWithName("Active Pixels", 0);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		TestplanNew.accessTestplanNew().openTestPlanTab("Supported Formats");
	    Xpath = "//span[text()='Containers']";
		el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		el1.click();
		Browser.getBrowserInstance().delay(5);
		Xpath = "//span[text()='Elementary Video Formats']";
		el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		el1.click();
		el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Cineon Video");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);

		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TLM.accessTLM().addReport("Clicking on button to save the changes in formats", 1, "EQ",1, 1);
		Browser.getBrowserInstance().delay(2);
		
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		TestplanNew.accessTestplanNew().openTestPlanTab("Versions");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().clickOnTestPlanVersionAction("뮻ㅇㄷㄹ호", "View Version");
		//	verifying the value in version viewer
		
//		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[@alt='Expand All']")));
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@alt='Expand All']")));
		
		Browser.getBrowserInstance().delay(2);
		flag = 0;
//		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@name ='Active Pixels']/td[2]/img")).getAttribute("src").contains("yes.png"))
//			flag++;
//			
//		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@name ='Active Format']/td[2]/img")).getAttribute("src").contains("yes.png"))
//			flag++;
//		
		
		List<WebElement> xpath = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@data-dojo-attach-point='mainContent']//span[@id='VideoEncoding.Common.Active Format']//parent::td//following-sibling::td//span[contains(.,'Log') and contains(.,'Active Format')]"));

		List<WebElement> xpath1  = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@data-dojo-attach-point='mainContent']//span[@id='VideoEncoding.Common.Active Pixels']//parent::td//following-sibling::td//span[contains(.,'Log') and contains(.,'Active Pixels')]"));

		System.out.println(xpath.size());
		if(xpath.size() == 1 && xpath1.size() ==1) {
			flag++;
		}
		else {
			
		}
		
		TLM.accessTLM().addReport("VERIFICATION OF THE CHECK STATE BEING SAVED FOR THE VERSION OF THE TEST PLAN !", 1, "EQ", flag, 1);
		flag = 0;
		
		if(SuiteUtility.accessSuiteUtility().getBatonPopup().getText().contains("Cineon Video"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF THE SUPPORTED FORMATS BEING SAVED FOR THE VERSION OF THE TEST PLAN !", 1, "EQ", flag, 0);
} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0030 ..... ",1); 
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Navigator.navigateTo("Test Plans");
		TestplanNew.accessTestplanNew().deleteTestPlan("뮻ㅇㄷㄹ호");
     }
}