
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.google.common.io.Files;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_I_0023 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Step 3:restriction input 2020(constant) and 2020(Nonconstant) should be displayed in the dropdown list. "
				+ " Atom(s) field of the Atom Presence Check  has the option “colr” added in the drop down.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0023, TP_I_0024");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_I_0023(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0023", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		
		Testplan.accessTestplan().selectTestplanSection("Video Description");

		// Click on the feature
		Testplan.accessTestplan().ClickOnTestPlanCheck("Color Information");
		
		flag = 0;
		String verified = "";
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("option", elem)) {
			if (ele.getText() != null && ((ele.getText().equals("2020(Constant)") || (ele.getText().equals("2020(Non-Constant)")) )))
			{
				verified = verified + " " + ele.getText(); 
				flag++;
			}
				if(flag ==2){
					break ;
			}

		}
		
		if(flag==2){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Both the values verified in the dropdown." + verified, 1,
					"EQ", 1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Values couldnt be verified. Matched value = " + verified, 1,
					"EQ", 0, 1);
		}
		
		
		
		////////////////////////////////////////////24
		Testplan.accessTestplan().selectTestplanSection("MP4");
		
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Atom Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
	
		flag = 0;
		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		elem = eleparser.getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Atom(s)", "DropDown","colr", "Forward", 1);
		
	
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			System.out.println(ele.getText() +" "+ ele.getAttribute("class"));
			if (ele.getText() != null && ele.getText().equals("colr") && ele.isDisplayed() )
			{	
				flag = 1;
				break;
			}
		}
	
		
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The COLR option has been adedd in the dropdown"  , 1,
					"EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : No actions taken for TP_I_0023 and TP_I_0024 ..... ", 1);
	}
}