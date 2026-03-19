
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0794 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify new LID language shown in testplan UI.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0794");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_A_0794(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0794",1);
		
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Language", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		Browser.getBrowserInstance().delay(3);
		flag = 0;
		/**Verify the Language Hungarian/ Romanian**/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
    	for(WebElement tab : ElementParser.accessParser().getListOfElements("div",tablist )){
    		if(tab.getAttribute("title")!=null && tab.getAttribute("title").equals("Select Languages")){
    			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the select language option",1,"EQ",
						WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
    			break;
    		}
    	}
    	flag=0;
    	String content = "";
    	WebElement options = SuiteUtility.accessSuiteUtility().getBatonPopup();
    			
    			for(WebElement e :ElementParser.accessParser().getListOfElements("div",options )){
    				System.out.println(e.getText());
    				if(e.getText().contains("Italian") && e.getText().contains("Swedish")&& e.getText().contains("Arabic") && e.getText().contains("Portuguese") ){
    					flag++;
    					content = e.getText();
    					break ;
    				}
    				
    			}
			//tab.click();
			this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :All Given Languaged are present in Audio Quality > Language ->Detected Language section",1,"EQ", flag, 1);
		
			if(content.contains("Languages from Track/Program Layout"))
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0118] : Verification of option Languages from Track/Program Layout verified in dropdown " , 1, "EQ", flag, 1);
			
			
			 WebUtility.accessWebUtility().selectPopupFormButton(options,"closeButtonNode");	
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0794", 1);
		
	}
}