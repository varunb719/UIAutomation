package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_I_0027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on importing a test plan of Baton prior to 7.0 to latest Baton, 'Acceptable Levels' in 'Image signal Level' gets moved to restriction section from 'Related settings' with proper restriction, if some changes were done previously.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0027");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_I_0027 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_I_0027.",1);
		int flag=0;
		String ymin= null, cbmin= null, crmin= null;
		String ymax= null, cbmax= null, crmax= null;
		
		Testplan.accessTestplan().importTestplan("TP_I_0027.xml");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0027");
		TestplanNew.accessTestplanNew().selectTestplanSection("Image Quality");
		
		flag = TestplanNew.accessTestplanNew().getLogState("OutOfRangePixels");
		flag = flag + TestplanNew.accessTestplanNew().getCheckState("OutOfRangePixels");
		
		
		TLM.accessTLM().addReport("[REPORT | TP_I_0027 ] VERIFICATION OF LOG AND CHECK FOR IMAGE SIGNAL LEVEL", 1, "EQ", flag, 2);
		
		TestplanNew.accessTestplanNew().setCheckForFeature("OutOfRangePixels");
		
		
		flag =0;
		try{
		ymin = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='ymin']")).getAttribute("value");
		cbmin = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='cbmin']")).getAttribute("value");
		crmin = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='crmin']")).getAttribute("value");
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("[REPORT | TP_I_0027 ] Exception in fetching min values for comparision ", 1, "EQ", flag, 2);
		}
		
		if(	ymin.equals("10") &&
			cbmin.equals("10") &&
			crmin.equals("10"))
		{
			flag++;
		}
	
		try{
			ymax = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='ymax']")).getAttribute("value");
			cbmax = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='cbmax']")).getAttribute("value");
			crmax = objBrowser.getDriverInstance().findElement(By.xpath("//span[@componentname='VideoSignalLevels']//table[@dojoattachpoint='RulesTable']//input[@name='crmax']")).getAttribute("value");
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("[REPORT | TP_I_0027 ] Exception in fetching max values for comparision ", 1, "EQ", flag, 2);
		}

		if(	ymax.equals("240") &&
				cbmax.equals("250") &&
				crmax.equals("250"))
		{
			flag++;
		}
		
		TLM.accessTLM().addReport("[REPORT | TP_I_0027 ] VERIFICATION OF VALUES FROM PREVIOUS VERSION. ", 1, "EQ", flag, 2);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0027");
		
		}

}
