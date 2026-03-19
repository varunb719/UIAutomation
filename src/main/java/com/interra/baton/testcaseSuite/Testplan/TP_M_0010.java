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

public class TP_M_0010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that All added dictionaries should be displayed in drop down of related setting of check “Spell check”");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_M_0010");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_M_0010(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_M_0010", 1);
		
		
		int flag =0;
		
		Testplan.accessTestplan().CreateDictionary("DICT1554");
		Testplan.accessTestplan().CreateDictionary("DICT1553");
		Testplan.accessTestplan().CreateDictionary("DICT1555");
		List<String> WordsToadd = new ArrayList<String>();
		WordsToadd.add("TESTING125");
		WordsToadd.add("TESTING126");
		WordsToadd.add("TESTING127");
		String list = WordsToadd.toString();
		list = list.replace("[", "");
		list = list.replace("]", "");
		Testplan.accessTestplan().AddWordsToDictionary("DICT1554",list);
		Testplan.accessTestplan().AddWordsToDictionary("DICT1553",list);
		Testplan.accessTestplan().AddWordsToDictionary("DICT1555",list);
		    
		 //Open Data test plan   
		flag=0;
		
		Testplan.accessTestplan().openTestplan("Data Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Subtitle");
		
		// Click on the feature
				ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
				WebElement fe = featuresparser.getElementObj();
				for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
					Table objTable = new Table(tab1);
					int Row = objTable.getRowCount();
					for (int i = 0; i < Row; i++) {
						for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
							try {
								if (elem.getText().trim().equals("Spell Check")) {
									TLM.accessTLM().addReport(
											" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim()
													+ " Feature ",
											1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
									break;
								}
							} catch (Exception e) {
							}
						}
					}
				}
				Browser.getBrowserInstance().delay(2);
				ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
				WebElement tablist = tabparser.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
					try {
						if (elem.getText() != null && elem.getText().equals("Related Settings")) {
							elem.click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem.getText() + " tab", 1,
									"EQ", 1, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
				 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		    	 tablist = tabparser.getElementObj();
		    	outer : for(WebElement tab : ElementParser.accessParser().getListOfElements("td",tablist )){
		    		if(tab.getAttribute("componentname")!=null && tab.getAttribute("componentname").equals("PersonalSpellingDictionary")){
		    			for(WebElement desc : ElementParser.accessParser().getListOfDescendantElements(tab)){
		    				System.out.println(desc.getTagName());
		    				System.out.println(desc.getAttribute("role"));
		    				System.out.println("The data dojo aj=ttach point is  "+desc.getAttribute("data-dojo-attach-point"));
		    				if(desc.getAttribute("role")!=null && desc.getAttribute("role").equals("button presentation")){
		    					desc.click();
		    					//desc.click();
		    					break outer;
		    				}
		    			}
		    		}
		    	}
		    		 flag=0;
		    		tabparser = ElementParser.accessParser().processElementAsForm("COMBOBOX_POPUP_RELATED_SETTINGS");
		    	     tablist = tabparser.getElementObj();
		    	     for(WebElement desc : ElementParser.accessParser().getListOfElements("div", tablist)){
		    	    	 System.out.println(desc.getText());
		 				if(desc.getText().contains("DICT1554") && desc.getText().contains("DICT1553") && desc.getText().contains("DICT1555") ){
		 					flag++;
		 					break ;
		 				}
		 			}
		    			
		    			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that All added dictionaries should be displayed in drop down of related setting of check “Spell check”",1,"EQ",
								flag, 1);
		
		    
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1550", 1);
		List<String> name = new ArrayList<String>();
		name.add("DICT1553");
		name.add("DICT1554");
		name.add("DICT1555");
		Testplan.accessTestplan().DeleteDictionary(name);
	}
	
}
