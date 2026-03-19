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

public class TP_I_0031 {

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
		attributeMap.put("SCENARIO","Verify new LID language shown in testplan UI on Import");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0031");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_I_0031 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_I_0031.",1);
		int flag=0;
		
		Testplan.accessTestplan().importTestplan("TP_I_0031.xml");
		Browser.getBrowserInstance().delay(1);
		System.out.println("imported");
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0031");
		System.out.println("opened");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLanguage");
		System.out.println("AUDIO LANGUAGE SELECTED!!!");
		
		Browser.getBrowserInstance().delay(1);
		
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("SELECT_LANGUAGE"));
//		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@itemname='AudioLanguage' and @componentname='DetectedLanguage']")));
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		
		flag =0;
		ArrayList<WebElement> elem = (ArrayList<WebElement>) popup.findElements(By.tagName("td"));
		for(WebElement e : elem)
		{	if(e.getText().contains("Italian") )
				flag++;
		else if(e.getText().contains("Portuguese"))
				flag++;
		else if(e.getText().contains("Swedish"))
				flag++;	
		else if(e.getText().contains("Arabic"))
			flag++;	
		}

		
//		System.out.println("F" + flag);
		TLM.accessTLM().addReport("VERIFICATION OF LANGUAGES IN THE LANGUAGE SELECTION POPUP", 1, "EQ", flag, 5);
		
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0031");
		
		}

}
