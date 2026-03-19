package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0109 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that in installed Image Testplan, in Video and Image settings mentioned options will be shown");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0109");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_J_0109(Browser browser) {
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
		int flag =0;
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0109 ..... ", 1);
		
		Testplan.accessTestplan().openTestplan("Image Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
		
		Browser.getBrowserInstance().delay(2);
		
		// "Large thumbnails for quality issues", "Number of Erroneous Neighboring Thumbnails" and "Mark Regions for quality issues" to be verified
		
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("tr", wb);
		
		
		///@@/batonimage/new_image/testplan/arrows/right/arrow_right_normal1.png
		
//		for(WebElement elem: ElementParser.accessParser().getListOfElements("img", ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj()))
//		{if(elem.getAttribute("src")!= null && elem.getAttribute("src").contains("arrow_right_normal1.png"))
//			{	WebUtility.accessWebUtility().clickElement(elem);
//			}
//		}
		
		
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj()))
		{if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("testplan_arrrow_right"))
			{	WebUtility.accessWebUtility().clickElement(elem);
			}
		}
		
		for (WebElement Name : SettingName) {
			if(Name.getAttribute("name")!= null && Name.getAttribute("name").equals("Thumbnails"))
			{	//click to expand dropdown
	
				for(WebElement elem: Name.findElements(By.tagName("span")))
				{System.out.println(">>>" + elem.getText());
				if(elem.getText().contains("Number of Erroneous Neighboring Thumbnails") || elem.getText().contains("Large thumbnails for quality issues"))
				{
					flag ++;
				}
				}
			}
			else if(Name.getAttribute("name")!= null && Name.getAttribute("name").equals("Region Marking"))
			{	//click to expand dropdown
											
				for(WebElement elem1: Name.findElements(By.tagName("span")))
				{System.out.println(">>>" + elem1.getText());
				if(elem1.getText().contains("Mark Regions for quality issues"))
				{
					flag ++;
				}
				}
			}
			if(flag>=3)
				break;
		}
		
		
		this.objBrowser.objTLM.addReport(
					" [ MESS | TestCase ] :'Verification of 3 values in audio and video settings of image test plan. Flag" + flag,
					1, "EQ", flag, 3);
   	 

	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0109 ..... ", 1);
		
	}
}
