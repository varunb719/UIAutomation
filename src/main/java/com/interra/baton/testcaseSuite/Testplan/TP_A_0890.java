package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0890 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that multiple severity is copied in destination testplan while performing copy check option");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0890");
		attributeMap.put("SVN_REVISION", "77807");
	}


	public TP_A_0890(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0890.. ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0890");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0890_dest");
		Testplan.accessTestplan().openTestplan("TP_A_0890");

		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> val_info = new ArrayList<String>();			
		val_info.add("Check");
		map.put("Dropout", val_info);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);
		// Add multiple severity for dropout check
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement e:ElementParser.accessParser().getListOfElements("td",tablist))
		{
			if(e.getAttribute("class") != null && e.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown for severity",1,"EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1: 0,1);
				break;
			}
		}
		ArrayList<String> severity_value=new ArrayList<String>();
		severity_value.add("Fatal");
		severity_value.add("Warning");
		tablist = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement eleinner:ElementParser.accessParser().getListOfElements("td",tablist))
		{
			if(eleinner.getText().trim().equals(severity_value.get(0)))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Severity changed to :"+eleinner.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1:0,1);
				break;
			}
		}

		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", tablist))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Duration") && eleminner.getAttribute("type") != null &eleminner.getAttribute("type").equals("text"))
			{
				WebUtility.accessWebUtility().setElementText(eleminner, "10");
				break;
			}
		}
		// Add more checks
//		for(WebElement ele : ElementParser.accessParser().getListOfElements("img",tablist )){
//			if(ele.getAttribute("src")!=null && ele.getAttribute("src").contains("plus-alt.png") ){
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks",1,"EQ",
//						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
//				break;
//			}
//		}
		for(WebElement ele : ElementParser.accessParser().getListOfElements("div",tablist )){
			if(ele.getAttribute("title")!=null && ele.getAttribute("title").contains("Add") ){
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks",1,"EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
				break;
			}
		}
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();


		List<WebElement> list=new ArrayList<WebElement>();
		for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", tablist))
		{
			if(elem2.getAttribute("class") != null && elem2.getAttribute("class").equals("multipleSeverityBox"))
			{
				list.add(elem2);
			}
		}

		for(WebElement elm: ElementParser.accessParser().getListOfElements("span", list.get(1)))
		{
			if(elm.getAttribute("role") != null && elm.getAttribute("role").equals("option"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0,1);
				break;
			}
		}



		tablist = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement ele:ElementParser.accessParser().getListOfElements("td",tablist))
		{
			if(ele.getText().trim().equals(severity_value.get(1)))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Changed severity of second restriction to"+ele.getText() ,1, "EQ", 
						WebUtility.accessWebUtility().clickElement(ele) == 1? 1:0,1);
				break;
			}
		}
		list.clear();


		// Select an audio feature
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		map.remove("Dropout");
		map.put("Clipping", val_info);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);
		// Add 1 more check
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("div",tablist )){
			if(ele.getAttribute("title")!=null && ele.getAttribute("title").contains("Add") ){
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks",1,"EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
				break;
			}
		}

		// Set values for the features
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", tablist))
		{
			if(elem2.getAttribute("class") != null && elem2.getAttribute("class").equals("multipleSeverityBox"))
			{
				list.add(elem2);
			}
		}
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", list.get(1))) 
		{
			if(eleminner.getAttribute("role") != null && eleminner.getAttribute("role").equals("option"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0,1);

				break;
			}
		}
		// Change severity of second restriction
		tablist = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement ele:ElementParser.accessParser().getListOfElements("td",tablist))
		{
			if(ele.getText().trim().equals("Warning"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Changed severity of second restriction to "+ele.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0,1);

				break;
			}
		}
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", list.get(1)))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Minimum Duration") && eleminner.getAttribute("type") != null &eleminner.getAttribute("type").equals("text"))
			{
				WebUtility.accessWebUtility().setElementText(eleminner, "80");
				break;
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		// Copy the checks
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(4);
		try{
			Testplan.accessTestplan().selectBasicAction("Copy Checks");
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while clicking copy checks.",1,"EQ",0,1);			 
		}

		objBrowser.delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try{
			WebUtility.accessWebUtility().editFormElementForLabel(popup, "TP_A_0890", "RadioButton", "ON", "Backward");
		}	
		catch(Exception e3)
		{
			TLM.accessTLM().addReport("Exception " + e3.getMessage(),1,"EQ",0,1);
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", popup))
		{
			if( elem.getAttribute("type") != null && elem.getAttribute("type").equals("button" ) && elem.isEnabled() && 
					elem.getAttribute("value") != null && elem.getAttribute("value").equals("Next"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on next button", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1:0,1);
				break;
			}
		}
		// Select destination testplan
		popup=SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Multiple Test Plans");
		WebUtility.accessWebUtility().editFormElementForLabel(popup, "TP_A_0890_dest", "CheckBox", "ON", "Backward");

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Multiple Test Plans");
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", popup))
		{
			if( elem.getAttribute("type") != null && elem.getAttribute("type").equals("button" ) && elem.isEnabled() && 
					elem.getAttribute("value") != null && elem.getAttribute("value").equals("Select Checks to Copy"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on next button", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1:0,1);
				break;
			}
		}

		//Goto video quality and enable check to copy
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		WebElement elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Dropout", "CheckBox", "ON", "Backward");

		// Goto audio quality and enable check to copy
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Clipping", "CheckBox", "ON", "Forward");

		// Click copy checks
		WebElement elesave= ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj();
		for(WebElement element: ElementParser.accessParser().getListOfElements("input", elesave))
		{
			if ( element.getAttribute("value") != null && element.getAttribute("value").equalsIgnoreCase("Copy Checks")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on copy checks button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1:0, 1);
				break;
			}
		}
		// Validate the popup and goto testplan page
		popup=SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");

		try
		{
			for(WebElement eleinner : ElementParser.accessParser().getListOfElements("div", popup))
			{
				if ( eleinner.getText().contains("Check(s)/Setting(s) have been copied to 1 Test Plan(s)"))
				{
					TLM.accessTLM().addReport("Report|Testcase]: Text in popup validated", 1, "EQ", 1,1);
					break;
				}
			}
			for(WebElement eleinner:ElementParser.accessParser().getListOfElements("input",popup))
			{
				if(eleinner.getAttribute("type").equals("button") && eleinner.getAttribute("value") != null && eleinner.getAttribute("value").equalsIgnoreCase("Go To Test Plans Page"))
				{
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on goto testplan page button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleinner), 1);
					break;
				}
			}
		}
		catch(Exception e1) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e1.toString() , 1);
		}

		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().openTestplan("TP_A_0890_dest");

		// Validate audio quality checks are saved
		String severity= null;
		String value=null;
		int ctr;
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Clipping");
		String audio[]={"50","80"};
		String audio_severity[]={"Serious","Warning"};
		list.clear();
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", tablist))
		{
			if(elem2.getAttribute("class") != null && elem2.getAttribute("class").equals("multipleSeverityBox"))
			{
				list.add(elem2);
			}
		}
		for(ctr=0;ctr<2;ctr++)
		{
			for(WebElement eleinner: ElementParser.accessParser().getListOfElements("span",list.get(ctr)))
			{
				severity=eleinner.getText().trim();
				break;
			}

			TLM.accessTLM().addReport("Report|Testcase]: Severity validated for restriction :",1, "EQ", severity.contains(audio_severity[ctr]) ? 1:0,1 );
			TLM.accessTLM().addReport("Report|Testcase]: Multiple severities are saved ", 1, "EQ", list.size(), 2);
			// Check the values are saved
			for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", list.get(ctr)))
			{
				if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Minimum Duration") && eleminner.getAttribute("type") != null &eleminner.getAttribute("type").equals("text"))
				{
					value=eleminner.getAttribute("value");
					TLM.accessTLM().addReport("Report|Testcase]: Value of restriction validated for clipping feature restriction  :", 1, "EQ",
							value.equals(audio[ctr]) ? 1:0,1);
					break;
				}
			}
		}
		list.clear();
		// Validate values for check in video quality
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Dropout");
		value= null;
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", tablist))
		{
			if(elem2.getAttribute("class") != null && elem2.getAttribute("class").equals("multipleSeverityBox"))
			{
				list.add(elem2);
			}
		}
		ctr=0;

		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", tablist))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Duration") && eleminner.getAttribute("type") != null &eleminner.getAttribute("type").equals("text"))
			{
				value=eleminner.getAttribute("value");
				TLM.accessTLM().addReport("Report|Testcase]: Value of restriction validated for dropout  :", 1, "EQ",
						value.equals("10") ? 1:0,1);
				break;
			}
		}
		// Validate the severity

		for(;ctr<2;ctr++)
		{
			severity=null;
			for(WebElement eleinner: ElementParser.accessParser().getListOfElements("span",list.get(ctr)))
			{
				severity=eleinner.getText().trim();
				break;
			}

			TLM.accessTLM().addReport("Report|Testcase]: Severity validated",1, "EQ", severity.contains(severity_value.get(ctr)) ? 1:0,1 );

		}
		TLM.accessTLM().addReport("Report|Testcase]: Multiple severities are saved ", 1, "EQ", list.size(), 2);


	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0890", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0890");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0890_dest");
	}
}




