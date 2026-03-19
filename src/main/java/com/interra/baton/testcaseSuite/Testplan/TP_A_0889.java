package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0889 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if same check is enable in source and destination testplan then source testplan value should be override in destination testplan ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0889");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0889(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0889", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0889_1");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0889_2");
		Browser.getBrowserInstance().delay(2);
		// Set values for frame rate feature in the testplans
		change("TP_A_0889_1","24 FPS");
		Browser.getBrowserInstance().delay(4);
		change("TP_A_0889_2","50 FPS");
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
			WebUtility.accessWebUtility().editFormElementForLabel(popup, "TP_A_0889_1", "RadioButton", "ON", "Backward");
		}	
		catch(Exception e3)
		{
			TLM.accessTLM().addReport("Exception " + e3.getMessage(),1);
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
		WebUtility.accessWebUtility().editFormElementForLabel(popup, "TP_A_0889_2", "CheckBox", "ON", "Backward");

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Multiple Test Plans");
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", popup))
		{
			if( elem.getAttribute("type") != null && elem.getAttribute("type").equals("button" ) && elem.isEnabled() && 
					elem.getAttribute("value") != null && elem.getAttribute("value").equals("Select Checks to Copy"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on [Select Checks to Copy] button", 1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1:0,1);
				break;
			}
		}

		//Goto video description and enable check to copy

		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		WebElement elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Frame Rate", "CheckBox", "ON", "Forward");

		//click copy checks
		WebElement elesave= ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", elesave))
		{
			if ( eleminner.getAttribute("value") != null && eleminner.getAttribute("value").equalsIgnoreCase("Copy Checks")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on copy checks button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner), 1);
				break;
			}
		}
		popup=SuiteUtility.accessSuiteUtility().getBatonPopup("Confirm");

		try
		{
			for(WebElement eleminner : ElementParser.accessParser().getListOfElements("div", popup))
			{
				if ( eleminner.getText().contains("Check(s)/Setting(s) have been copied to 1 Test Plan(s)"))
				{
					TLM.accessTLM().addReport("Report|Testcase]: Text in popup validated", 1, "EQ", 1,1);
					break;
				}
			}
			for(WebElement eleminner:ElementParser.accessParser().getListOfElements("input",popup))
			{
				if(eleminner.getAttribute("type").equals("button") && eleminner.getAttribute("value") != null && eleminner.getAttribute("value").equalsIgnoreCase("Go To Test Plans Page")) {
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on copy checks button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner), 1);
					break;
				}
			}
		}
		catch(Exception e1) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e1.toString() , 1);
		}

		// Validate the source testplan value should be override in destination testplan
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().openTestplan("TP_A_0889_2");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Frame Rate");
		int ctr=0;
		String value=null;
		// 
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", tablist))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("FrameRate"))
			{
				ctr++;
				if(ctr==2) 
				{// 1 element is the first column in second row below frame rate 
					JavascriptExecutor exe= (JavascriptExecutor)objBrowser.getDriverInstance();
					exe.executeScript("arguments[0].setAttribute('type', '')",eleminner);
					//System.out.println(eleminner.getAttribute("value"));
					value=eleminner.getAttribute("value");
					break;
				}

			}
		}
		TLM.accessTLM().addReport("[Report|Testcase]: Value hs been overridden", 1, "EQ",value.contains("24") ? 1:0,1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution initiated for TP_A_0093", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0889_1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0889_2");

	}

	// Function to alter the frame rate values in testplans                                                                                                                

	void change(String testplan,String val)
	{
		Testplan.accessTestplan().openTestplan(testplan);

		Testplan.accessTestplan().selectTestplanSection("Video Description");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Frame Rate", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);

		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
		WebElement tablist = tabparser.getElementObj();
		outer:for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", tablist)){
			if ( elem2.getAttribute("data-dojo-attach-point") !=null && elem2.getAttribute("data-dojo-attach-point").equals("_buttonNode") && elem2.getAttribute("class") != null 
					&& elem2.getAttribute("class") .equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton dijitArrowButtonContainer")){
				TLM.accessTLM().addReport("Report|Testcase]: Viewing other restriction options", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) ==1 ? 1:0 ,1);
				try{
				elem2.click();
				}catch(Exception e){
					
				}
				WebElement ele=ElementParser.accessParser().processElementAsForm("CHECK_LIST").getElementObj();
				for(WebElement el:ElementParser.accessParser().getListOfElements("div", ele)){
					if(el.getText().trim().equals(val)){
						TLM.accessTLM().addReport("Report|Testcase]: Added restriction "+el.getText() , 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el) ==1 ? 1:0, 1);
						flag++;
						break outer;
					}
				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();	
	}	
}
