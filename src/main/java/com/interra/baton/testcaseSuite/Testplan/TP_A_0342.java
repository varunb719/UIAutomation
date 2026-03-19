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

public class TP_A_0342 {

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
		attributeMap.put("SCENARIO","Verify that the following complex restriction can be specified for 'File Size' in the Image Section of a Test Plan: (v == 2) or (v == 4) or (v == 8) or (v == 16)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0342");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0342 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0342.",1);
		int flag=0;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Image Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Image Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Image Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("FileSize");
		objBrowser.delay(0.5);
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("File Size");
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("File Size");
		
		
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");

		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(0));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(0), "890");		
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(1), "902");	
	
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(1));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(2), "1790");		
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(3), "1802");		
		
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(2));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");		
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(4), "445");		
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(5), "452");		
		
		
		//selecting bytes in all the options for size
		for(int i=0; i<6 ; i++)
		{	WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("div[data-dojo-attach-point='unitContainerNode'] span[role='option']")).get(i));	
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Bytes");
		}
	
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		objBrowser.delay(1);
		
		TestplanNew.accessTestplanNew().openTestplan("Image Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Image Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("FileSize");
		

		//BATON AUTOMATICALLY CHANGES THE LESS THAN MORE THAN RELATIONSHIP TO BETWEEN RELATIONSHIP
		thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		//the name attribute becomes null in this case and other hidden input has the values to be verified
		if(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(0).getAttribute("value").equals("((v >= 890) and (v <= 902)) or ((v >= 1790) and (v <= 1802)) or ((v >= 445) and (v <= 452))"))
			flag++;
	
		
		System.out.println("F" + flag);
		System.out.println("CONTENT" + thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(0).getAttribute("value"));
		

		TLM.accessTLM().addReport("VERIFICATION OF SAVED VALUES", 1, "EQ", flag,1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
