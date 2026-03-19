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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import junit.framework.TestSuite;

public class TP_J_0166 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Language and Channel map options are working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0166"); 	
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0166(Browser browser) {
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
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
	Browser.getBrowserInstance().delay(2);
	Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

	Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
	WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

	for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
		if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0166] :Clicking on dropdown to open the dropdown", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
			break;
		}
	}
	// step 2 :Click to select override option
	ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
	wb = DropDown.getElementObj();
	List<WebElement> list1 = new ArrayList<WebElement>();
	list1 = ElementParser.accessParser().getListOfElements("td", wb);
	// Click on 3
	for (WebElement elem : list1) {
		//System.out.println(elem.getAttribute("aria-label"));
		if (elem.getText().trim().equals("3")) {
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0166] :Channel with " +elem.getText()
					+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			flag++;
			break;

		}
	}
	//Click on plus button
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
		System.out.println(elem.getAttribute("class"));
		if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0166] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	
	popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
	WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
	popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
	wb =objBrowser.getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']//div[text()='Unspecified']"));
	
	WebUtility.accessWebUtility().clickElement(wb);
	
	//click and verify languages...
	
	wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
	
	for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
	{
		if(cb.getAttribute("value")!= null && cb.getAttribute("role")!=null)
			if(cb.getAttribute("value").equals("English") && cb.getAttribute("role").equals("checkbox"))
				WebUtility.accessWebUtility().clickElement(cb);
	}
	
	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
	{
		try{
		if(elem.getText().equals("Save")){
			WebUtility.accessWebUtility().clickElement(elem);
			break;
			}
		}catch(Exception e)
		{
			System.out.println("Exception caught"  + e.getMessage());
		}
	}
	
	
	wb = SuiteUtility.accessSuiteUtility().getBatonPopup();	
	objBrowser.delay(3);
	wb =objBrowser.getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']//div[text()='L,R']"));
	
	WebUtility.accessWebUtility().clickElement(wb);
	objBrowser.delay(3);
	


	wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");
	for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
	{
		if(cb.getAttribute("value")!= null && cb.getAttribute("type")!=null)
			if(cb.getAttribute("value").equals("Lt,Rt") && cb.getAttribute("type").equals("radio"))
				WebUtility.accessWebUtility().clickElement(cb);
	}

	System.out.println(wb.getText());
	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
	{	try{
		if(elem.getText().equals("Change"))
		{
			WebUtility.accessWebUtility().clickElement(elem);
			break;
		}
		}catch(Exception e2){
		System.out.println("Exception " + e2.getMessage());
		}
	}
	
	
	//Final verifiaction of change
	
	wb = objBrowser.getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']"));
	String content = wb.getText();
	System.out.println("Content: " + content);
	flag=0;
	if(content.contains("English") && content.contains("Lt,Rt"))
	{
		flag=1;
	}
	
	TLM.accessTLM().addReport(" [ Testcase | TP_J_0166 ] VERIFICATION OF CHANGED VALUES IN LANGUAGE AND CHANNEL. ", 1,"EQ",flag,1);
	
	//clicking final ok
	System.out.println("Clicking on OK button");
	popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
		if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
			WebUtility.accessWebUtility().clickElement(elem);
			break;
		}	
	}}

	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0166 ..... ", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	}
}