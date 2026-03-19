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

 

public class TP_A_1007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that for the Image Presence check, a sensitivity setting is introduced with options as Low and high");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1007");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1007(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1007", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");

		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Image Matcher");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[@itemname= 'Image Matcher']//option[text()='Full Image']")).size() >0)
			flag ++;
			
		TLM.accessTLM().addReport("VERIFICATION OF FULL IMAGE OPTION IN THE DROPDOWN",1,"EQ",flag,1);
		flag = 0;
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[@itemname= 'Image Matcher']//option[text()='Template based']")).size() >0)
		flag ++;
		
		TLM.accessTLM().addReport("VERIFICATION OF TEMPLATES BASED OPTION IN THE DROPDOWN",1,"EQ",flag,1);
		flag = 0;
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Image Presence Sensitivity");

		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		if(popup.getText().contains("Low") && popup.getText().contains("High"))
			flag++;
		
		
		TLM.accessTLM().addReport("VERIFICATION OF THE LOW AND HIGH EXISTING IN THE DROPDOWN FOR IMAGE PRESENCE SENSITIVITY",1,"EQ",flag,1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1007", 1);
	}
}
