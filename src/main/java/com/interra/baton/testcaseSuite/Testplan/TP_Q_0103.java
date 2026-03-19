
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


public class TP_Q_0103 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Creative Duration Mismatch is working properly from Sections.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0103");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0103(Browser browser) {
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
		
		
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Specific");
		TestplanNew.accessTestplanNew().expandSectionTemplate("container");
		TestplanNew.accessTestplanNew().ClickOnSection("VAST");
		
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample Section");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeDurationMismatch");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("SAVE_CHANGES_SECTION"));
		
		TLM.accessTLM().addReport("SAVED VALUE OF SECTION AFTER ENABLING THE CHECK", 1);
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("COPY_FROM_BUTTON"));
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Sample Section");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Copy");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Creative Duration Mismatch");
		
		
		if(elem.isSelected())
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF SAMPLE SECTION BEING COPIED SUCCESFULLY WITH CREATIVE DURATION MISMATCH ", 1,"EQ", flag,1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0110", 1);
	}
}
