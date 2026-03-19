
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0174 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "72 Verify adding  track layout for 48 tracks and 64 tracks with pre-defined tracks."
				+ "74 Verify that once added these items are not available in the list anymore");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0174, TP_J_0172, TP_J_0164");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0174(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		//TODO: ONJECTIVE IS COMMON WITH 164 AS THE VALUES IN DROPDOWN ARE VERIDIED TO BE NON DUPLICATE.
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0174");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0174", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getText().trim().equals("48")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Channel with " +elem.getText()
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "5.1 Mix + Stereo", "Forward", 1);
		
		
		try{
			
		System.out.println("trying to click using parser");
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup))
		{
			if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
			}
		}
		}catch(Exception e)
		{
			System.out.println("Exception occured" + e.getMessage() + e.getStackTrace());
			
		}
		
		
				///////////////////////////////////ADDING FOR 68
		
		
		//click to open the popup of adding data
		System.out.println("Clicking on add layout button");
//		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='addTrackLayoutButton']")).click();
		Browser.getBrowserInstance().delay(5);
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
		Browser.getBrowserInstance().delay(5);
		
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// step 2 :Click to select override option
		DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		list1.clear();
		list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getText().trim().equals("64")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Channel with " +elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}
		//Click on plus button
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "5.1 Mix + Stereo", "Forward", 1);
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		try{
			
		
			popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup))
			{
				if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK"))
				{
					WebUtility.accessWebUtility().clickElement(elem);
				}
			}
			}catch(Exception e)
			{
				System.out.println("Exception occured" + e.getMessage() + e.getStackTrace());
				
			}
			
		
		//VERIFICATION OF ADDED VALUES
		
		String content ="";
		WebElement element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for 48 tracks : 1-5.1 Mix") && content.contains("Layout for 64 tracks : 1-5.1 Mix"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0172] : Verified labels added for 48 and 64. " , 1, "EQ", flag, 1);
		
		
		//verification for 174 and also covers 

		System.out.println("Clicking on add layout button");
//		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dojo-attach-point='addTrackLayoutButton']")).click();
		Browser.getBrowserInstance().delay(5);
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
		Browser.getBrowserInstance().delay(5);
		
		
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		list1.clear();
		list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		flag =0;
		for (WebElement elem : list1) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getText().trim().equals("48") || elem.getText().trim().equals("64") )  {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Channel with " +elem.getText()+ " tracks found and is clicked", 1, "EQ", 0, 1);
				flag++;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0174] :Verification of 48 and 64 not being visible in the dropdown. ", 1, "EQ", flag, 0);
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0174 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0174");
	}
}