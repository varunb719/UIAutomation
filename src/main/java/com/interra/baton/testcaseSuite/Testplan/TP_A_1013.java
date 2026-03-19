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

 

public class TP_A_1013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Checking the restrictions taken for new color bar type values when testplan is copied in UI");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1013");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1013(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1013", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Browser.getBrowserInstance().delay(1);
//		TestplanNew.accessTestplanNew().setLogForFeature("Color Bars");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Bars");
		
		Browser.getBrowserInstance().delay(1);
		
		WebElement dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Type");
		ArrayList<String> values = new ArrayList<String>();
		
		values.add("HDTV(RP 219-2002 / ARIB STD-B28)");
		values.add("SDTV(RP 219-2002 / ARIB STD-B28)");		
		
		flag = SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(dropdown, values);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "PRQ_Copy", "copy");
		
		TestplanNew.accessTestplanNew().openTestplan("PRQ_Copy");
		TestplanNew.accessTestplanNew().openTestplan("PRQ_Copy");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		
		TestplanNew.accessTestplanNew().setLogForFeature("Color Bars");
		TestplanNew.accessTestplanNew().setCheckForFeature("Color Bars");
		dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("Type");
		
		Select colorbardropdown = new Select(dropdown);
		if(colorbardropdown.getAllSelectedOptions().contains("HDTV(RP 219-2002 / ARIB STD-B28)") && colorbardropdown.getAllSelectedOptions().contains("SDTV(RP 219-2002 / ARIB STD-B28)"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF DROPDOWN VALUES FOR COLOR BAR BEING COPIED",1,"EQ",flag,1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1013", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("PRQ_Copy");
	}
}
