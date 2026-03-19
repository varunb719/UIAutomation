package com.interra.baton.testcaseSuite.Testplan;

import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.LinkedHashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0479 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private Archive objArchive = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a user can import a Test Plan having complex restriction for 'Frame size' in DV Format specific Section");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0479");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0479(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0479. ", 1);
		Testplan.accessTestplan().importTestplan("TP_A_0478.xml");
		LinkedHashMap<String,String> golden=new LinkedHashMap<String,String>();
		LinkedHashMap<String,String> values=new LinkedHashMap<String,String>();

		golden.put("more than", "200");
		golden.put("less than", "500");
		golden.put("more than", "890");
		golden.put("less than", "902");
		
		Testplan.accessTestplan().openTestplan("TP_A_0478");
		Testplan.accessTestplan().selectTestplanSection("DV Video");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Frame Size");
		List<String> criteria=new ArrayList<String>();
		List<String>val=new ArrayList<String>();
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(eleminner.getAttribute("role") != null && eleminner.getAttribute("role").equals("option") )
			{
				criteria.add(eleminner.getText().trim());
			}
		}
		criteria.remove(0);
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", elem))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").trim().equals("Frame Size") && eleminner.isDisplayed() )
			{
				val.add(eleminner.getAttribute("value"));
			}
		}
		for(int ctr=0;ctr<4;ctr++)
		{
		values.put(criteria.get(ctr), val.get(ctr));
	    }	
		TLM.accessTLM().addReport("Report|Testcase]: Complex restriction is present in imported testplan", 1,"EQ",
				                                      values.equals(golden) == true ? 1:0,1);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0479.... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0478");
	}

	
}
