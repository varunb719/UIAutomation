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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F500 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify export/import of \"report template\" is working fine for SCTE , Scene Change.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F500");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F500 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F500.",1);
		int flag=0;
		
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Video and Container Errors Report", true);
		
		Navigator.navigateTo("Report Templates");
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Video and Container Errors Report");
		Browser.getBrowserInstance().delay(2);
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement w1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("SCTE");
		if(w1.getAttribute("aria-checked").equals("true"))
			flag++;
		w1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Scene Change");
		if(w1.getAttribute("aria-checked").equals("false"))
			flag++;
		
		WebElement wb1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name='Scene Change']"));
		
		if(wb1.getAttribute("aria-checked").equals("true"))
			flag++;
		System.out.println(flag);
		TLM.accessTLM().addReport("Verification of all 3 checks in copied report "
				+ "templates.", 1, "EQ", 3, flag);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F500.", 1);
	
	}
	
}


