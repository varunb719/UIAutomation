package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
public class TP_B_0007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to import a test plan with two or more versions in it.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0007");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0007 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().importTestplan("AllFormatTP_3_Versions.xml");
		int flag=0;
		
		objBrowser.delay(8);

		//Register some versions of the test plan
		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTP_3_Versions","Versions",1);
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		
		for (WebElement spanObj :ElementParser.accessParser().getListOfElements("td", wb)) 
		{
		if(spanObj.getText().equals("a") || spanObj.getText().equals("b") || spanObj.getText().equals("c") || spanObj.getText().equals("1") || spanObj.getText().equals("2") || spanObj.getText().equals("3")){
				flag++;
			}
		} 
		
			
		TLM.accessTLM().addReport(" [ REPORT | TP_B_0007 ] :  VERIFICATION OF MULTIPLE VERSIONS. ",1, "EQ",flag, 6);
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0007 ..... ",1); 
		//Testplan.accessTestplan().removeTestPlan("AllFormatTP_3_Versions");
     }
}