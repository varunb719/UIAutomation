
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
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0616 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the list of checks in the Audio PID to Language map restriction. In MPEG-2 Transport and MPEG-2 Program");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0616");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0616(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0616 ..... ", 1);
		
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Program");
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Audio PID to Language Map", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
//		EXCEPTION IN CLICKING ON MULTISELECT OPTION AS ITS OBSCURED BY DIV
//		int flag = 0;
//		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		 WebElement tablist = tabparser.getElementObj();
//		for (WebElement tab : ElementParser.accessParser().getListOfElements("select", tablist)) {
//			System.out.println(tab.getText());
//			if (tab.getAttribute("name") != null && tab.getAttribute("name").equals("multiselectinput")) {
//				tab.click();
//				break;
//			}
//		}
		
		int flag = 0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		 WebElement tablist = tabparser.getElementObj();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("div", tablist)) {
			System.out.println(tab.getText());
			if (tab.getAttribute("class") != null && tab.getAttribute("class").equals("overSelectPlanner")) {
				tab.click();
				break;
			}
		}
		
		
		
		
		tabparser = ElementParser.accessParser().processElementAsForm("MULTISELECTPOPUP");
		tablist = tabparser.getElementObj();
		flag = 0;
		String languages_golden = "[English, French, Japanese, Spanish, German, Italian, Arabic, Dutch, Greek, Hindi, Russian, Romanian, Hungarian, Hebrew, Portuguese, Norwegian, Danish, Swedish, Finnish, Polish, Chinese, Malay, Estonian, Irish, Persian, Turkish, Ukrainian]";
		
		List<String> languages = new ArrayList<>();
		
		for (WebElement tab : ElementParser.accessParser().getListOfElements("label", tablist)) {
			if (tab!=null) {
					System.out.println(tab.getText());
					languages.add(tab.getText());
					}
			}
		System.out.println(languages);
		String languages_release = languages.toString();
		if(languages_golden.equalsIgnoreCase(languages_release)){
			flag++;
		}
		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :Verify the list of checks in the Audio PID to Language map restriction  in MPEG-2 Program",
				1, "EQ", flag, 1);
		
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		
		map.clear();
		value.clear();
		value.add("Check");
		map.put("Audio PID to Language Map", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
	
//		 tablist = tabparser.getElementObj();
//		for (WebElement tab : ElementParser.accessParser().getListOfElements("select", tablist)) {
//			System.out.println(tab.getText());
//			if (tab.getAttribute("name") != null && tab.getAttribute("name").equals("multiselectinput")) {
//				tab.click();
//				break;
//			}
//		}
		 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		 tablist = tabparser.getElementObj();
			for (WebElement tab : ElementParser.accessParser().getListOfElements("div", tablist)) {
				System.out.println(tab.getText());
				if (tab.getAttribute("class") != null && tab.getAttribute("class").equals("overSelectPlanner")) {
					tab.click();
					break;
				}
			}
		 
		 
		tabparser = ElementParser.accessParser().processElementAsForm("MULTISELECTPOPUP");
		tablist = tabparser.getElementObj();
		flag = 0;
		
		languages.clear();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("label", tablist)) {
			if (tab!=null) {
					System.out.println(tab.getText());
					languages.add(tab.getText());
					}
			}
		System.out.println(languages);
		String languages_release_Transport = languages.toString();
		if(languages_golden.equalsIgnoreCase(languages_release_Transport)){
			flag++;
		}
		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :Verify the list of checks in the Audio PID to Language map restriction  in MPEG-2 Transport",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0616..... ", 1);
	}
}