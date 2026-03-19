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

public class TP_A_0341 {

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
		attributeMap.put("SCENARIO","Verify that complex restriction can be specified for 'File Size' in the Image Section of a newly created Test Plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0341");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0341 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0341.",1);
		int flag=0;
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Image Description");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("FileSize");
		objBrowser.delay(0.5);
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("File Size");
		
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");

		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(0), "200");		
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("div[data-dojo-attach-point='unitContainerNode'] span[role='option']")).get(0));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Bytes");
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(0));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		
		//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(1), "500");		
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("div[data-dojo-attach-point='unitContainerNode'] span[role='option']")).get(1));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Bytes");
		
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(1));	
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");
		
		//setting up different values in the field
		//name="FileSize"
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().dismissWarningPopup();
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Image Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("FileSize");
		
		
		//BATON AUTOMATICALLY CHANGES THE LESS THAN MORE THAN RELATIONSHIP TO BETWEEN RELATIONSHIP
		thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		//the name attribute becomes null in this case and other hidden input has the values to be verified
		if(thirdpane.findElements(By.cssSelector("input[name='FileSize']")).get(0).getAttribute("value").equals("(v > 200) or (v < 500)"))
			flag++;
		System.out.println("F" + flag);
		
		if(thirdpane.findElements(By.cssSelector("span[class='conditionCell'] span[role='option']")).get(0).getText().equals("between"))
			flag++;
		System.out.println("F" + flag);
		if(thirdpane.findElements(By.cssSelector("div[data-dojo-attach-point='unitContainerNode'] span[role='option']")).get(0).getText().equals("Bytes") && thirdpane.findElements(By.cssSelector("div[data-dojo-attach-point='unitContainerNode'] span[role='option']")).get(1).getText().equals("Bytes"))
			flag++;
		System.out.println("F" + flag);
		

		TLM.accessTLM().addReport("VERIFICATION OF SAVED VALUES", 1, "EQ", flag, 3);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
