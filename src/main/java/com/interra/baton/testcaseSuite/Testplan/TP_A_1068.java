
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
public class TP_A_1068 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton enable logs of all the features  if user clicks on \"Enable logs for all Auto QC features\" if testplan name is in Unicode.."
				+ "Verify that Baton disable logs of all the features if user clicks  on \"Disable logs for all Auto QC features\"  if testplan name is in Unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1068, TP_A_1069");
		attributeMap.put("SVN_REVISION","<75897>");	
	}
	public TP_A_1068(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1068 ..... ",1);
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");	
		Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "色カ色Й", "OK");
		Testplan.accessTestplan().openTestplan("色カ色Й");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> array= new ArrayList<String>();
		array.add("Enable log for all Auto QC features");
		TestplanNew.accessTestplanNew().selectTestplanAction("色カ色Й", array, 1);
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'logbox')]//input")))
		{	if(elem.isSelected())
				flag++;
		}
		TLM.accessTLM().addReport("[ TP_E_0044 | TestCase ] VERIFICATION OF ALL LOGS BEING SELECTED", 1, "EQ", flag, 22);		
		System.out.println("The value of flag is " + flag);
		flag=0;
		
		//disabled check
		array= new ArrayList<String>();
		array.add("Disable log for all Auto QC features");
		TestplanNew.accessTestplanNew().selectTestplanAction("色カ色Й", array, 0);
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'logbox')]//input")))
		{	if(elem.isSelected())
				flag++;
		}
		TLM.accessTLM().addReport("[ TP_E_0043 | TestCase ] VERIFICATION OF NO LOGS BEING SELECTED", 1, "EQ", flag, 0);	
		System.out.println("The value of flag is " + flag);
		}		
	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1068 ..... ",1); 
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("色カ色Й");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	}
}