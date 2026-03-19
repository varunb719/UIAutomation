package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_B_0006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to import a specific test plan version.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_B_0006");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_B_0006 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().importTestplan("TP_B_0006.xml");
		int flag=0;
		
		objBrowser.delay(3);
		Testplan.accessTestplan().openTestplan("TP_B_0006");
		//Register some versions of the test plan
		
		String txt = null;
		
		for (WebElement element : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@id='breadcrumbs']"))) {
			 txt = element.getText();
			 break;
		}
		System.out.println(txt);
		if(txt.contains("TP_B_0006"))
			flag=1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_B_0006 ] : IMPORT OF SPEC VERSION TP VERIFIED ",1, "EQ",flag, 1);
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_B_0006 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_B_0006");
     }
}