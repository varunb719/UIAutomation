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
import org.openqa.selenium.support.ui.Select;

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

 

public class TP_A_1015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the user is able to see two new labels for Color Information in case of a Unicode named test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1015");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1015(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1015", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "治疗治", "OK");
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Test Plans");
		System.out.println("Navigated to test plan");
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		System.out.println("200 rows set");
		String xpath ="//a[text()='治疗治']";
		Browser.getBrowserInstance().delay(0.5);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		TLM.accessTLM().addReport("Opening test plan: 治疗治" , 1, "EQ", 1, 
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)))		);
	
		Browser.getBrowserInstance().delay(2);
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		Browser.getBrowserInstance().delay(1);
		
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Information");
		
		Browser.getBrowserInstance().delay(1);
		
		WebElement dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Transfer Characteristics");
		ArrayList<String> values = new ArrayList<String>();
		values.add("SMPTE ST 2084/ITU-R BT.2100(PQ)");
		values.add("ARIB STD-B67/ITU-R BT.2100(HLG)");		
		
		flag = SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(dropdown, values);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Navigator.navigateTo("Test Plans");
		System.out.println("Navigated to test plan");
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		System.out.println("200 rows set");
		xpath ="//a[text()='治疗治']";
		Browser.getBrowserInstance().delay(0.5);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		TLM.accessTLM().addReport("Opening test plan: 治疗治" , 1, "EQ", 1, 
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)))		);
	
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Information");
		
		dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Transfer Characteristics");
		Select colorbardropdown = new Select(dropdown);
		if(colorbardropdown.getAllSelectedOptions().contains("SMPTE ST 2084/ITU-R BT.2100(PQ)") && colorbardropdown.getAllSelectedOptions().contains("ARIB STD-B67/ITU-R BT.2100(HLG)"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF DROPDOWN VALUES FOR COLOR BAR BEING SAVED",1,"EQ",flag,1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1015", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("治疗治");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	}
}
