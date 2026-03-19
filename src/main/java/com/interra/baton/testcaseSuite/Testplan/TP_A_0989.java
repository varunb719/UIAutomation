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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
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


public class TP_A_0989 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify  new related setting is added under Container Description > Common > Mismatch in Audio and Video Duration and by default always is selected.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0989");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0989(Browser browser) {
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
		// Calling importing and copy testplan Pi
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0989", 1);
		/******** Go to testplan page. ***********/
		//create profiled test plan
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/MXFStreams/2232.mxf", new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("2232.mxf");
      	
		Profiler.accessProfiler().generateProfiledTestPlan(list,"TP_A_0989");
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		//verificaiton of the test plans
		this.verifyRelatedSettings("AllFormatTestPlan");
		this.verifyRelatedSettings("TP_A_AllFormatTestPlan");
		this.verifyRelatedSettings("TP_A_0989");
		
	}
	
	public void verifyRelatedSettings(String testplan)
	{ 	int flag = 0;
	

		TestplanNew.accessTestplanNew().openTestplan(testplan);
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		
		TLM.accessTLM().addReport("Setting check for Audio Video Duration Mismatchs", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setCheckForFeature("Audio Video Duration Mismatch"));
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		WebElement thirdpane = TestplanOR.getElement("THIRD_PANE");
		Browser.getBrowserInstance().delay(2);
		System.out.println(thirdpane);
		
		if(thirdpane.getText().contains("Always"))
			flag++;
		if(thirdpane.getText().contains("Video duration is more than audio duration"))
			flag++;
		if(thirdpane.getText().contains("Video duration is less than audio duration"))
			flag++;
		
		TLM.accessTLM().addReport("The related settings labels been valdated for test plan "  + testplan, 1, "EQ", flag, 3);
		
		flag =0;
		
		if(thirdpane.findElements(By.xpath("//input[@value='always']")).size()>0)
			flag++;
		if(thirdpane.findElements(By.xpath("//*[@value='MT']")).size()>0)
			flag++;
		if(thirdpane.findElements(By.xpath("//*[@value='LT']")).size()>0)
			flag++;
		
		
		TLM.accessTLM().addReport("The related settings input options and Always being selected validation for TP: "  + testplan, 1, "EQ", flag, 3);

		
		flag =0;
		
		if(thirdpane.findElement(By.xpath("//input[@value='always']")).isSelected())
			flag++;
		
		TLM.accessTLM().addReport("The related settings Always being selected validation for TP: "  + testplan, 1, "EQ", flag, 1);

		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0989", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0989");
	}
}
