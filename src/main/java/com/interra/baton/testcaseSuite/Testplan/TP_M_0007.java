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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.poi.ss.formula.functions.Na;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_M_0007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that words added in dictionary without space is treated as one word");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_M_0007");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_M_0007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_M_0007", 1);
		
		
		int flag =0;
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Dictionaries");
		Testplan.accessTestplan().CreateDictionary("DICT1550");
		List<String> WordsToadd = new ArrayList<String>();
		WordsToadd.add("TESTING,Automation");
		String list = WordsToadd.toString();
		list = list.replace("[", "");
		list = list.replace("]", "");
		Testplan.accessTestplan().AddWordsToDictionary("DICT1550",list);
		    
		 //Verify  different types of words can be added into dictionary   
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj())) {
			System.out.println(elem.getAttribute("word"));
		    if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("wordContainer") && (elem.getAttribute("word").equals("TESTING,Automation"))){
		    	flag++;
		    }
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Check that words added in dictionary without space is treated as one word",1,"EQ",
				flag, 1);
		    
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_M_0007", 1);
		List<String> name = new ArrayList<String>();
		name.add("DICT1550");
		Testplan.accessTestplan().DeleteDictionary(name);
	}
	
}
