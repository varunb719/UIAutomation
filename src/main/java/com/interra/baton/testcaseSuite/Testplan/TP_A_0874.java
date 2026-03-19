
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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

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

public class TP_A_0874 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in a Video Test Plan below  options should be therein the Video Description >  Check  : values=Reserved,[0000],[0010],[0011],[0100],[1000],[1001],[1010],[1011],[1101],[1110],[1111]");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0874");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0874(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0874", 1);
		/******** Go to testplan page. ***********/
		
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		
		WebElement col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(col, "Active Format", "CheckBox", "ON", "Forward", 2);
		
		WebElement rp = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		
		Select sel = null;


		
		String options = "";
	
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", rp) )
		{
//			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("Active Format"))
//				sel = new Select(elem);
//					
			options = options + elem.getText();
		
		}
		
		//String options= sel.getOptions().toString();
		System.out.println(options);
		flag =0;
		if(		options.contains("[0000]")  &&
				options.contains("[0010]")  &&
				options.contains("[0011]")  &&
				options.contains("[0100]")  &&
				options.contains("[1000]")  &&
				options.contains("[1001]")  &&
				options.contains("[1010]")  &&
				options.contains("[1011]")  &&
				options.contains("[1101]")  &&
				options.contains("[1110]")  &&
				options.contains("[1111]") 
				)
		{
			flag = 1;
		}
		
		
		TLM.accessTLM().addReport("VALIDATION OF ALL THE OPTIONS IN ACTIVE FORMAT DROPDOWN IN VIDEO TEST PLAN", 1, "EQ",flag, 1);
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0874", 1);
		
	}
}
