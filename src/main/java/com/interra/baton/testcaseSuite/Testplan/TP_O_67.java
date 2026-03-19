package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.ModuleExcel;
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

import jcifs.smb.NtlmAuthenticator;

import org.openqa.selenium.By;

public class TP_O_67 {
     
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	//Testcase attributes
	private final void initializeTestcase() {
		attributeMap=new HashMap<String,String>();
		attributeMap.put("SCHENARIO","verify conformance is added under closed caption with check id 16934");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_67");
		attributeMap.put("SVN_REVISION", "");
	}
	public TP_O_67(Browser browser) {
		objBrowser=browser;
		initializeTestcase();
	    this.objBrowser.objTLM.setAttributes(attributeMap);
		
	}
	
	//Execute Test Case
  public final void executeTestcase() {
	 TLM.accessTLM().addReport("[Testcase | ExecuteTestcase] : Execution initiated for TP_O_67.", 1);
	 
	 Navigator.navigateTo("Conformance Checks");
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Closed Caption");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("16934");
//		WebElement el=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
//	    Browser.getBrowserInstance().delay(2);
//	    el.click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='enableBtnDom']")).click();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Testplan.accessTestplan().gotoTestplanPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
	     SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
		 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
		 Browser.getBrowserInstance().delay(2);
	     TestplanNew.accessTestplanNew().overrideConformanceChecksMode("Custom");
	     Browser.getBrowserInstance().delay(2);
	     WebElement ele=SuiteUtility.accessSuiteUtility().getSpanElement("Override Conformance Checks");
	     ele.findElement(By.xpath(".//following::select[@name='format'][1]")).click();
	    ele.findElement(By.xpath(".//following::select[1]//option[@value='Closed Caption']")).click();
	    ele.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][1]")).click();
	    Browser.getBrowserInstance().delay(2);
	    int ans=SuiteUtility.accessSuiteUtility().clickOnDivWithText("16934: The CC708 text window is not defined.");
	    if(ans==1) {
	       TLM.accessTLM().addReport("Conforamnce error with ID as 16934 with description:The 708 text window does not exist should be added",1,"EQ",1,1);
	    }
	    else {
	    	TLM.accessTLM().addReport("Conforamnce error with ID as 16934 with description:The 708 text window does not exist should be added",1,"EQ",0,1);
	    }
  }
  //clean the state
  public final void cleanState() {
	  TLM.accessTLM().addReport("[Testcase  | cleanState] : Execution initiated for testcase for TP_O_67. ", 1);
	  Navigator.navigateTo("Conformance Checks");
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Closed Caption");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("16934");
		WebElement el=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
	    Browser.getBrowserInstance().delay(2);
	    el.click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[@data-dojo-attach-point='disableBtnDom']")).click();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
  }
}
