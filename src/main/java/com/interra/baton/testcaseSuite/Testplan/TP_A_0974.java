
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_0974 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on fresh installation 'Test tone Frequency' gets added in settings of Combinations and user can save the changes.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0974");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0974(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0974", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Color Bar", "Test Tone");
			
        ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		WebElement sec = sectionparser.getElementObj();

		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", sec))
		{
			if(elem.getAttribute("title")!= null && elem.getAttribute("title").equals("Advance Settings"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", sec))
		{System.out.println("ROW >" + elem + "<");
		 System.out.println(">" + elem.getText() + "<");
			if(elem.getText().contains("Duration"))
			{	
			if(elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked")!= null && elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked").equals("true") )
			{	flag++;
			System.out.println("check" + elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked"));
			}	
			System.out.println("CHECK" + elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked"));
			System.out.println("BURATION IN BEG" + elem.findElement(By.xpath("//input[@name='Duration in Beginning']")).getAttribute("value"));
			
			if(elem.findElement(By.xpath("//input[@name='Duration in Beginning']")).getAttribute("value").equals("0"))
			{	System.out.println("duration in beg" + elem.findElement(By.xpath("//input[@name='Duration in Beginning']")).getAttribute("value"));
				flag++;
			}
			
			for(WebElement elem1 : elem.findElements(By.xpath("//span[@role='option']")))
			{System.out.println("ELEM VALUE" + elem1.getText());
			if(elem1.getText().equals("msec")  ||  elem1.getText().equals("more than") )		
			{	System.out.println("msec more then");
				flag++;
			}
			}
			
			System.out.println("duration " + flag);
			}
			
			
			if(elem.getText().contains("Test Tone Frequency"))
			{
	
				System.out.println("TESTTONE FREQ");
				if(elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked")!= null)
					System.out.println(elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked"));
				
				System.out.println("OPTION CHECK " + elem.findElement(By.xpath("//span[@role='option']")).getText());
				
				
				
				
			if(elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked")!= null && elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked").equals("false") )
			{		flag++;
			System.out.println("check");
			}	
				
			for(WebElement elem1 : elem.findElements(By.xpath("//input")))
			{System.out.println(elem1.getAttribute("VALUE"));
			if(elem1.getAttribute("value")!= null && elem1.getAttribute("value").equals("750")  ||  elem1.getAttribute("value").equals("1250") )		
			{System.out.println("750 1250");
				flag++;
			}
			}
			
			
			if(elem.findElement(By.xpath("//span[@role='option']")).getText()== "not between")		
			{ System.out.println("not between");
				flag++;
			}
	
			System.out.println("test tone freq " + flag);
			}
			
			
		}
		
		System.out.println("Final flag value" + flag);
		
		TLM.accessTLM().addReport("VERIFICATION OF THE DEFAULT VALUES IN ADVANCED SETTINGS. ", 1, "EQ", flag, 8);
		
		
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		flag =0;
		for(WebElement el : ElementParser.accessParser().getListOfElements("div", sec))
		{
			if(el.getAttribute("boxid")!= null && el.getAttribute("boxid").contains("Duration"))
			{
				WebUtility.accessWebUtility().clickElement(el);
				flag++;
			}
			if(el.getAttribute("boxid")!= null && el.getAttribute("boxid").contains("Frequency"))
			{
				WebUtility.accessWebUtility().clickElement(el);
				flag++;
			}
			if(flag == 2)
				break;
		}
		
		
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		sec = sectionparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Test Tone Frequency", "Edit", "650", "Forward",1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Test Tone Frequency", "Edit", "1300", "Forward",2);

		for(WebElement el : ElementParser.accessParser().getListOfElements("input", sec))
		{
			if(el.getAttribute("value")!= null && el.getAttribute("value").equals("OK"))
			{WebUtility.accessWebUtility().clickElement(el);
				break;
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
		
		
		//vERIFICATION OF CHANGES
		
		
		sectionparser = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		sec = sectionparser.getElementObj();

		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", sec))
		{
			if(elem.getAttribute("title")!= null && elem.getAttribute("title").equals("Advance Settings"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		System.out.println("POSTVALIDATIONSHERE");
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", sec))
		{//System.out.println("ROW >" + elem + "<");
		 //System.out.println(">" + elem.getText() + "<");
			if(elem.getText().contains("Duration"))
			{	
				
			if(elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked")!= null && elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked").equals("false") )
			{	flag++;
			System.out.println("check" + elem.findElement(By.xpath("//input[@type='checkbox']")).getAttribute("aria-checked"));
			}	
			
			System.out.println("flag after duration 1>" + flag);
			}
			
			
			
			if(elem.getText().contains("Test Tone Frequency"))
			{System.out.println("TEST TONE ENTERED");
				
			if(elem.findElement(By.xpath("//div[text()='Test Tone']//following::input[@type='checkbox']")).getAttribute("aria-checked")!= null && elem.findElement(By.xpath("//div[text()='Test Tone']//following::input[@type='checkbox']")).getAttribute("aria-checked").equals("true") )
			{		flag++;
			System.out.println("check");
			}	
				
			System.out.println("ttt check" + flag);
			
			
			for(WebElement elem1 : elem.findElements(By.xpath("//input")))
			{System.out.println(elem1.getAttribute("value"));
			if(elem1.getAttribute("value")!= null && elem1.getAttribute("value").equals("650"))		
			{System.out.println("650");
				flag++;
			}
			else if(elem1.getAttribute("value")!= null && elem1.getAttribute("value").equals("1300"))
			{System.out.println("1300");
				flag++;	
			}
			System.out.println("flag value txtbox>F2" + flag);
			}
			
			
			if(elem.findElement(By.xpath("//div[text()='Test Tone']//following::span[@role='option']")).getText().equals("not between"))		
			{ System.out.println("not between 1");
				flag++;
			}
	
			}
			if(flag==5)
				break;
					
		}
		
		System.out.println("Flag FINAL VALUE 5>" + flag);
		
	
		TLM.accessTLM().addReport("VERIFICATION OF THE CHANGES BEING SAVED. ", 1, "EQ", flag, 5);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0974", 1);

		
	}
}
