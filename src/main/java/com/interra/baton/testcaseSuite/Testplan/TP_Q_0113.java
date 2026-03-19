
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
//import com.amazonaws.services.cloudformation.model.GetTemplateRequest;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0113 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 4 new languages are added in Audio PID to Language Map and user is able to save the changes");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_Q_0113");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0113(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0110", 1);
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("MPEG-2 Transport");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLangPIDMap");
		
		WebElement el = TestplanOR.getElement("MULTISELECT");
		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		Browser.getBrowserInstance().delay(2);
		el = TestplanOR.getElement("MULTISELECTCONTENTS");
		System.out.println(el.getText());
		
		for(WebElement e : el.findElements(By.xpath(".//label")))
		{
			if(e.getText().trim().equals("Irish") || e.getText().trim().equals("Persian") || e.getText().trim().equals("Turkish") || e.getText().trim().equals("Ukrainian"))
				WebUtilityNew.accessWebUtilityNew().clickElement(e);
		}
		
		el = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("PID");
		WebUtilityNew.accessWebUtilityNew().setElementText(el, "5");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("MPEG-2 Transport");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLangPIDMap");
		
		el = TestplanOR.getElement("MULTISELECTDROPDOWN");
		System.out.println(el.getText().trim());
		if(el.getText().trim().equals("-- 4 selected language(s) --"))
			flag++;

		TLM.accessTLM().addReport("VERIFICATION OF SELECTION AND VALUES BEING SAVED 4 LANGUAGES ", 1,"EQ", flag,1);
	
		

		el = TestplanOR.getElement("MULTISELECT");
		WebUtilityNew.accessWebUtilityNew().clickElement(el);
		Browser.getBrowserInstance().delay(2);
		el = TestplanOR.getElement("MULTISELECTCONTENTS");
		System.out.println(el.getText());
		
		for(WebElement e : el.findElements(By.xpath(".//label")))
		{
			if(e.getText().trim().equals("Irish") || e.getText().trim().equals("Persian") || e.getText().trim().equals("Turkish") || e.getText().trim().equals("Ukrainian") || e.getText().trim().equals("Hindi"))
				WebUtilityNew.accessWebUtilityNew().clickElement(e);
		}
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("MPEG-2 Transport");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLangPIDMap");
		//discussed modifications with ssodhi
		el = TestplanOR.getElement("MULTISELECTDROPDOWN");
		flag = 0;
		if(el.getText().trim().equals("-- 1 selected language(s) --"))
			flag++;
		System.out.println(el.getText().trim());
		TLM.accessTLM().addReport("VERIFICATION OF OTHER LANGUAGE SELECTED BEING SAVED ", 1,"EQ", flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0086", 1);
	}
}
