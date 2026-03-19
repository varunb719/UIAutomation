package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_1115 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verify that when user checks the check box Detect dialects, then user is able to view the two more languages(Castilian and Latin American ) under the Spanish languages"
				+ "To verify that when user is not checks the check box Detect dialects, then user is not able to view the two more languages(Castilian and Latin American ) under the Spanish languages");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1115, TP_A_1116");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1115(Browser browser) {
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
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLanguage");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		//check all these elements
		Browser.getBrowserInstance().delay(3);
		WebElement el =TestplanNew.accessTestplanNew().getRestrictionElementByName("DetectDialect");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		
//		el = TestplanNew.accessTestplanNew().getRestrictionElementByComponentName("DetectedLanguage");
//		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("English");
		
		el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role='row' and .//td[text()='Spanish']]/following::div[@class='dgrid-tree-container']"));
		String v = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role='row' and .//td[text()='Spanish']]/following::div[@class='dgrid-tree-container']")).getText();
			
		if(el.findElements(By.xpath(".//td[text()='Castilian']")).size()>0)
				flag++;
		
		TLM.accessTLM().addReport("VALIDATION OF CASTILIAN COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,1);
		flag = 0;
		if(el.findElements(By.xpath(".//td[text()='Latin American']")).size()>0)
			flag++;
	
		TLM.accessTLM().addReport("VALIDATION OF LATIN AMERICAN COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,1);
	
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		//TP_A_1116
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLanguage");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		//check all these elements
		Browser.getBrowserInstance().delay(3);
		el =TestplanNew.accessTestplanNew().getRestrictionElementByName("DetectDialect");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 0);
		
//		el = TestplanNew.accessTestplanNew().getRestrictionElementByComponentName("DetectedLanguage");
//		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("English");
		
		el = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		flag=0;
		if(el.findElements(By.xpath(".//td[text()='Castilian']")).size()>0)
				flag++;
		
		TLM.accessTLM().addReport("VALIDATION OF CASTILIAN NOT COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,0);
		flag = 0;
		if(el.findElements(By.xpath(".//td[text()='Latin American']")).size()>0)
			flag++;
	
		TLM.accessTLM().addReport("VALIDATION OF LATIN AMERICAN NOT COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,0);
	
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1115", 1);
		
	}
}
