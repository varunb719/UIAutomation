
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_A_1077 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that clicking on the Inclined arrow icon would change the sorting according to the recently used if test plan  named in Unicode are also present.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1077");
		attributeMap.put("SVN_REVISION","<75897>");	
	}
	public TP_A_1077(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1077 ..... ",1);
		int flag =0;
		Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "ڪݪԪ㪔" , "OK");
		TestplanNew.accessTestplanNew().openTestplan("Video Test Plan");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().openTestplan("ڪݪԪ㪔");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().openTestplan("Audio Test Plan");
		Browser.getBrowserInstance().delay(5);
		
		Navigator.navigateTo("Test Plans");
		if(!(null!=TestplanOR.getElement("BTN_RECENTLY_VIEWED_BUTTON").getAttribute("class") && TestplanOR.getElement("BTN_RECENTLY_VIEWED_BUTTON").getAttribute("class").equals("selected")))	
			WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BTN_RECENTLY_VIEWED_BUTTON"));
				
		ArrayList<WebElement> tplans = new ArrayList<WebElement>();
		tplans =(ArrayList) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//a[@class='withoutColour']"));
		
		
		if(tplans.get(0).getText().equals("Audio Test Plan"))
			flag++;
		if(tplans.get(1).getText().equals("ڪݪԪ㪔"))
			flag++;
		if(tplans.get(2).getText().equals("Video Test Plan"))
			flag++;
		
		TLM.accessTLM().addReport("Verified ordering of test cases with unicode test case as per the recent use", 1, "EQ" , flag, 3);	
		}
	
	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1077 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ڪݪԪ㪔");
//		ArrayList<String> array = new ArrayList<String>();
//		array.add("ÚªÝªÔªãªÔ");
//		Testplan.accessTestplan().deleteTestplan(array,"OK");
     }
}