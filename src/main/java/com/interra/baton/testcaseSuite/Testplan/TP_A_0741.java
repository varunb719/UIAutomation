package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0741 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the setting Threshold level in silence check accepts values b/w -30 to -99..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0741");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0741(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0741", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0741");
		Testplan.accessTestplan().openTestplan("TP_A_0741");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");

		// Select check for Silence feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Silence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		// Open related settings
		Testplan.accessTestplan().OpenRelatedSettings();

		// Select tolerance in related settings
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for(WebElement eleinner: ElementParser.accessParser().getListOfElements("input", tablist)) {
			if ( eleinner.getAttribute("name") != null &&eleinner.getAttribute("name").equals("LevelThreshold")	
					&& eleinner.getAttribute("type") != null &&  eleinner.getAttribute("type").equals("text"))
			{
				String[] values = new String[]{"-30","-99","-59.7","-99.9","0","-29.99","-100"};
				int ctr=0;
				// Validate error message comes up and vaalues are not saved
				for(int count=3;count<7;count++)
				{
					try
					{
					WebUtility.accessWebUtility().setElementText(eleinner, values[count]);
					Browser.getBrowserInstance().setAPIStepMark(1);
					Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
					WebElement  ele = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
					if(ele.getText().contains("Test Plan could not be saved due to following error(s):")){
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
				}
				// Validate the values are saved
				for(int count=0;count<3;count++)
				{
					try
					{
						WebUtility.accessWebUtility().setElementText(eleinner, values[count]);
						Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
						String confirm=null;
						TLM.accessTLM().addReport("Report|Testcase]: Testplan saved successfully for value"+values[count], 1, "EQ",
								SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully"), 1);
					}
					catch(Exception e)
					{
						TLM.accessTLM().addReport("Report|Testcase]:"+e.toString(),1);
					}
				}
			}
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0741.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0741");
	}
}
