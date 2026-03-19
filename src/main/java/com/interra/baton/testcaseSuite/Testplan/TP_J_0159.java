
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

public class TP_J_0159 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that tracks can be added, modified and deleted.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0159, TP_J_0160, TP_J_0161, TP_J_162");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0159(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0159");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0159", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		
		for (WebElement elem : list1) {
		
			if (elem.getText().trim().equals("8")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Channel with " +elem.getText()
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		
		///REMOVING FOR THE VERIFICATION OF 162
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getText());
			if (elem.getText().equals("Remove layout")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0162] : Clicking on remove layout button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		flag=0;
		//verify the removal by validating the label appearance
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			if (elem.getText().equals("Define track layout")){
				flag=1;
				break;
			}
			
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0162] : Verified working of remove track layout button." , 1, "EQ", flag, 1);
		flag=0;
		///ADDING AGAIN FOR ADDITION OPERATION
		
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		list1.clear();
		list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		
		for (WebElement elem : list1) {
		
			if (elem.getText().trim().equals("8")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Channel with " +elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}		
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		
		
		//CLICKING ON OK BUTTON FOR THE FINAL ADDITION
		
//		try{
//		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup))
//		{
//			if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK"))
//			{
//				WebUtility.accessWebUtility().clickElement(elem);
//				break;
//			}
//		}
//		}catch(Exception e)
//		{
//			System.out.println("Exception occured." + e.getMessage() + e.getStackTrace());
//			
//		}
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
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
		if(content.contains("Layout for 8 tracks : 1-Mono"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] : Verification for label of 8 tracks being added." , 1, "EQ", flag, 1);
		flag =0;
		
		
		//modification of the entered values
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	for(WebElement link: ElementParser.accessParser().getListOfElements("span", elem))
				{
				if(link.getText().equals("1-Mono"))
					{	WebUtility.accessWebUtility().clickElement(link);
						break outer;
					}
				}
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
		
//		try{
//			popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup))
//			{
//				if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK"))
//				{
//					WebUtility.accessWebUtility().clickElement(elem);
//				}
//			}
//			}catch(Exception e)
//			{
//				System.out.println("Exception occured while clicking ok for modification." + e.getMessage() + e.getStackTrace());
//				
//			}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		
		//verification of modification
		
		content ="";
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for 8 tracks : 1-Mono, 1-Stereo"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0160] : Verification for label of 8 tracks being modified. " , 1, "EQ", flag, 1);
			
		
		//deletion for 161
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	for(WebElement link: ElementParser.accessParser().getListOfElements("span", elem))
				{
				if(link.getAttribute("class")!= null && link.getAttribute("class").contains("minusDijitButton"))
					{	WebUtility.accessWebUtility().clickElement(link);
						break outer;
					}
				}
			}
		}
		
		content ="";
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for 8tracks	: 1-Mono , 1-Stereo"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0161] : Verification for labels being deleted. " , 1, "EQ", flag, 0);
		 
	
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0159 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0159");
	}
}