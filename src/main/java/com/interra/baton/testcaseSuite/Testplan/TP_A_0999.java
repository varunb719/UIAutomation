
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

 

public class TP_A_0999 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new setting is getting enable when override is selecting in signal levels"
				+ "Verify that Use Broadcast System is having six options in the drop down and default value is NTSC-M");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0999, TP_A_1000");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0999(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0999", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Video Test Plan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video and Image settings");

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Signal Levels");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@role='option' and text()='NTSC-M']")).size()==1)
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF DEFAULT VALUE BEING NTSC-M. ", 1, "EQ", flag, 1);
	
		TLM.accessTLM().addReport("VERIFICATION OF FIELD BEING EDITABLE "
				+ "Expanding dropdown for verification of values", 1, "EQ",
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Use Broadcast System"),1);
		flag =0;
		String[] alist = {"NTSC-M", "NTSC-J", "PAL-B/G", "SECAM", "PAL-M", "PAL-N"};
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		
		for(String temp : alist)
		{	flag =0;
			if(popup.findElements(By.xpath("/*//td[text()='"+temp+"']")).size()>0)
				flag++;
			TLM.accessTLM().addReport("VERIFICATION OF VALUE "+temp+" BEING AVAILABLE IN THE DROPDOWN", 1, "EQ", flag, 1);
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0999", 1);
		
	}
}
