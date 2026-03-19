package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0686 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the setting Minimum Watermark Count accepts only positive integer values..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0686");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0686(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0686", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0686");
		Testplan.accessTestplan().openTestplan("TP_A_0686");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Nielsen Watermark");
		// Open related settings
		Testplan.accessTestplan().OpenRelatedSettings();
		// Select minimum watermark count in related settings
		WebElement element= null;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for(WebElement eleimnner: ElementParser.accessParser().getListOfElements("tr", tablist)) {
			if(eleimnner.getText().trim().equals("Minimum Watermak count"))
			{
				element=eleimnner;
				break;
			}

		}

		for(WebElement eleinner: ElementParser.accessParser().getListOfElements("input", element)) {
			if (  eleinner.getAttribute("type") != null &&  eleinner.getAttribute("type").equals("text") && eleinner.getAttribute("class") != null && eleinner.getAttribute("class").equals("dijitReset dijitInputInner"))
			{
				String[] values = new String[]{"-1","0","abc","1ab etc"};
				int ctr=0;
				for(int count=0;count<4;count++)
				{
					try
					{
						WebUtility.accessWebUtility().setElementText(eleinner, values[count]);
						tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
						for(WebElement el: ElementParser.accessParser().getListOfElements("input", tablist)) {
							if (el.getAttribute("class") != null
									&& el.getAttribute("class")	.equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner")
									&& el.getAttribute("value") != null
									&& el.getAttribute("value").equals("Χ ") && el.isDisplayed()) {
								el.click();
								break;
							}
						}
						Browser.getBrowserInstance().setAPIStepMark(1);
						Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
						WebElement  ele = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
						if(ele.getText().contains("Invalid criteria specified for Nielsen Watermark > Minimum Watermak count. Error: MinWatermarkCount must not be less than 1")){
							ctr = 1;
						}
						TLM.accessTLM().addReport("Report|Testcase]: Error reported and value not saved:"+values[count], 1, "EQ", ctr, 1);
						for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", ele))  {
							if(eleminner.getAttribute("data-dojo-attach-point") != null && eleminner.getAttribute("data-dojo-attach-point").equals("closeButtonNode"))
							{

								TLM.accessTLM().addReport("Report|Testcase]: Clicked on close button", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1: 0, 1);
								break;
							}
						}
					}
					catch(Exception e){
						TLM.accessTLM().addReport("MESS | Testcase] : Exception : " + e.toString(), 1);
					}
					ctr=0;
				}
				// Validate error not reported for value 1
				WebUtility.accessWebUtility().setElementText(eleinner, "1");
				try
				{
					Browser.getBrowserInstance().setAPIStepMark(1);
					Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
					SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
				}
				catch(Exception e)
				{
					TLM.accessTLM().addReport("Report|Testcase]: Exception Setting ssaved"+e, 1);
				}
				break;
			}
		}			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_686", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0686");
	}
}
