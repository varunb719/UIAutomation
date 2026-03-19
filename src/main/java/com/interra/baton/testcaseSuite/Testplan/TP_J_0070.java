
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in the fresh baton then Use relative timecode check displayed on Partial Verification section in the testplan settings.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0070");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		int flag = 0;
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0070", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");

		WebElement elem1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem1,"Selective Analysis","CheckBox","ON","Forward", 1);

		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("partial-verification")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0070] :Clicked on partial verification" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		//Doing option addition operations
		// dojo attach point partialVerificationInput
		WebElement checkbox = null;
		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("dojoattachpoint")!=null && elem.getAttribute("dojoattachpoint").equals("partialVerificationInput") ){
				checkbox = elem;
				//this is the copntainer contaqining checkbox 
				break;
			}
		}	
		
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(elem.getAttribute("type")!= null && elem.getAttribute("type").equals("checkbox"))
				if(elem.getAttribute("aria-checked")!= null  && elem.getAttribute("aria-checked").equals("true"))
				{	flag = 1;
					break;
				}
		}
		
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0070] :Partial verification checkbox verification." , 1, "EQ", flag, 1);
		
	
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_1282 ..... ", 1);
	}
}