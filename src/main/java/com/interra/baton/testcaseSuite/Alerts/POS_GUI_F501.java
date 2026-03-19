package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F501 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify restore option is working fine for \"report template\" having Scene Change , SCTE.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F501");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F501 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F501.",1);
		int flag=0;
		ArrayList<String>  multipleVals = new ArrayList<String>(); 
		multipleVals.add("Detailed Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(multipleVals);
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(multipleVals);
		
		//validate side tree
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Detailed Report");
		Browser.getBrowserInstance().delay(2);
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("CHECKBOXTREE_REPORTTEMPLATE")
				.getElementObj();
		
		WebElement chk = wb1.findElement(By.xpath("//input[@type='checkbox' and @value='SCTE']"));
		if(chk.getAttribute("aria-checked").equals("true"))
				flag++;
				
		TLM.accessTLM().addReport("Verification of SCTE being checked in side bar", 1, "EQ", 1, flag);
		
		flag=0;
		chk = wb1.findElement(By.xpath("//input[@type='checkbox' and @value='Scene Change']"));
		if(chk.getAttribute("aria-checked").equals("true"))
				flag++;
				
		TLM.accessTLM().addReport("Verification of Scene Change being checked in side bar", 1, "EQ", 1, flag);
		
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name='Scene Change']"));
		flag=0;
		if(el.getAttribute("aria-checked").equals("true"))
				flag=1;
		
		TLM.accessTLM().addReport("Verification of Scene Change being checked in Exclude sections from PDF and XLS reports", 1, "EQ", 1, flag);

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F501.", 1);
	}
	
}


