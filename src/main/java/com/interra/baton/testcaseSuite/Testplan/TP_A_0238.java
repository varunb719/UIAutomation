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
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_A_0238 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can Specify more than one Type of settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0238, TP_A_0253");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_A_0238 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		int flag=0;
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0238", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Silence", "Black Frames");
		
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Test Tone", "Color Bar");
		
 
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		
		
		WebElement pane = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj();
		System.out.println("PANE >>>>>>>" + pane.getText() + "<<<<<<<<<<< PANE");
		for(WebElement el : ElementParser.accessParser().getListOfElements("span", pane))
		{
			if(		el.getText().contains("Silence") ||
					el.getText().contains("Black Frames") ||
					el.getText().contains("Test Tone") ||
					el.getText().contains("Color Bar") 
						){
				flag++;
			}
			if(flag == 4)
				break;
		}
		
		System.out.println("FLAG" + flag);
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0238 ] : VERIFICATION OF ALL CHECKS BEING SAVED." ,1,"EQ",flag, 4);
		

		 pane = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj();
			for(WebElement el : ElementParser.accessParser().getListOfElements("span", pane))
			{
				if(el.getAttribute("role")!= null && el.getAttribute("role").equals("option") && (el.getText().contains("with"))){
					TLM.accessTLM().addReport(" Clicked on dropdown to verify with", 1, "EQ", WebUtility.accessWebUtility().clickElement(el), 1);
					break;
				}
			}
		flag=0;
			 pane = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
			 for(WebElement el : ElementParser.accessParser().getListOfElements("td", pane))
				{
					if(el.getText().equals("with")){
						flag=1;
						break;
					}
				} 
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0253 ] : VERIFICATION OF WITH ON COMBINATION CHECKS." ,1,"EQ",flag, 1);
		
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0238 ..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
     }
}