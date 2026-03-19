package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Date;  

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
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
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class TP_G_0064 {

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
		attributeMap.put("SCENARIO","Verify that user can create the testplan from the profiled stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0064");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_G_0064 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_G_0064.",1);
		int flag=0;
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath().toString();
		//TestplanNew.accessTestplanNew().profileTask(Path +File.separator+ "Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"Interra-DMG"+File.separator+"BTN-9168",new String []{"qc_test_video.mov"});
		//profileTask(Path + "/MXFStreams/MediaSet/",new String []{"18384831.mxf"});
		//TO BE CHANGED AS PER NEW API FUNCS
		
		RestApiCaller.accessRestApiCaller().createProfiles(Path +File.separator+ "Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"Interra-DMG"+File.separator+"BTN-9168" +File.separator + "qc_test_video.mov",null);
		Browser.getBrowserInstance().delay(10);
		
		System.out.println("Will generate plan now!");
		Navigator.navigateTo("Profiles");
		
		String windowhandle = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtilityNew.accessWebUtilityNew().clickOnLink("qc_test_video.mov");
		
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
		Profiler.accessProfiler().generateTestPlanInVR("TP_G_0064");
		Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(windowhandle);
				
		
	  	Testplan.accessTestplan().testplanSettingsSection("TP_G_0064","Supported Formats",1);
	  	
	  	String Xpath = "//td[text()='QuickTime']//parent::tr[1]//following-sibling::tr[1]//span[text()='BWF Audio ']//following::input[@type='checkbox'][1]";
	  	WebElement checkbox = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));;
	  	if(checkbox.isSelected())
	  		flag++;
		
		
		TLM.accessTLM().addReport("[REPORT | TP_G_0064 ] VERIFICATION OF TESTPLAN BEING CREATED AND BWF AUDIO BEING ENABLED IN TEST PLAN. ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0064");
		}

}
