package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0048 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify conformance check id 3052 is added in conformance check list and also displayed properly conformance section under testplan setting ");
		attributeMap.put("JIRA_ID", "BTN-30976");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0048");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_O_0048(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_O_0048", 1);
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_AllFormatTestPlan1");
		Navigator.navigateTo("Conformance Checks");
		
		SuiteUtility.accessSuiteUtility().setRowsPerPage("50");
		
		TLM.accessTLM().addReport("Clicking on the link for MPEG-2 Transport ", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickOnLink("MPEG-2 Transport"),1);
		
		Browser.getBrowserInstance().delay(3);
		ArrayList<String > lt = new ArrayList<>();
		lt.add("3015");lt.add("3052");
		for(String itr : lt) {
			WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='"+itr+"']"));
			JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", ele1);
		}
		Browser.getBrowserInstance().delay(10);
		String xpath = "//span[text()='3052']//following::span[1][text()='DTS value found to be greater than PTS value.']";
		if(objBrowser.getDriverInstance().findElements(By.xpath(xpath)).size()>0)
			flag =1;
		
		TLM.accessTLM().addReport(" Verification of label DTS value found to be greater than PTS value.", 1, "EQ",flag,1);
		flag =0;
//		xpath = "//span[text()='3052']//following::img[1][@alt='True']";
		xpath = "//span[text()='3052']//parent::*//parent::*//div[1][@alt='True']";
		if(objBrowser.getDriverInstance().findElements(By.xpath(xpath)).size()>0)
			flag =1;
		
		TLM.accessTLM().addReport(" Verification of check being enabled. ", 1, "EQ",flag,1);
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan1");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Conformance Checks settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().setCheckBox(TestplanSettingsOR.getElement("CONFORMANCE_CHECKS_CHECK"), 1);
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Custom"));
		
		Select select = new Select(TestplanSettingsOR.getElement("OverRideConformanceChecks_Format_Dropdown"));
		select.selectByVisibleText("MPEG-2 Transport");
	
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("OverrideConformanceChecks_ExpandChecks"));
		flag =0;															   
		if(objBrowser.getDriverInstance().findElements(By.xpath("//div[text()='3052: DTS value found to be greater than PTS value.']")).size()>0)
		{	
			flag++;
		}
		
		TLM.accessTLM().addReport("Verificaition done for 3052 being shown with correct msg in the test plan settings for a test plan",1,"EQ",
				flag,1);
		
				
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0048.",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_AllFormatTestPlan1");
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
