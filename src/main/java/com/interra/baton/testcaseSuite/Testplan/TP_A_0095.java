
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

public class TP_A_0095 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Audio->LPCM Audio section."
				+ "verification of checks in Audio> MPEG section");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0095, TP_A_0096");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0095(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0095", 1);
		int flag =0;
		String content= null;

		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("LPCM Audio");
		 
		String golden = "{Endianness={Log=OFF, Check=OFF}}";
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Endianness");
		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ALL LOGS AND CHECKS VERIFIED FOR LPCM Audio.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : LPCM Audio logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		
		for(String feat : FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			if(content.contains("Endianness"))
			{	
				flag ++;
			}else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Feature verification failed for "+  feat, 1, "EQ", 0, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION FOR LABELS IN ALL FEATURES. No of fields matched " + flag , 1, "EQ", FeatureList.size(), flag);
		
		flag =0;
		
		
		Testplan.accessTestplan().selectTestplanSection("MPEG Audio");
		 
		
		golden = "{Audio Coding Mode={Log=ON, Check=OFF}, ID3Tag={Log=OFF, Check=OFF}, ID={Log=ON, Check=OFF}, Layer={Log=ON, Check=OFF}}";

		FeatureList.clear();
		FeatureList.add("Audio Coding Mode");
		FeatureList.add("ID");
		FeatureList.add("ID3Tag");
		FeatureList.add("Layer");

		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ALL LOGS AND CHECKS VERIFIED FOR MPEG Audio.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : MPEG Audio logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		
		for(String feat : FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			if(content.contains("Layer") || content.contains("ID3Tag") || content.contains("ID") || (content.contains("Audio Coding Mode") && content.contains("Change in Audio Coding Mode detected")))
			{	
				flag ++;
			}else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Feature verification failed for "+  feat, 1, "EQ", 0, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION FOR LABELS IN ALL FEATURES. No of fields matched " + flag , 1, "EQ", FeatureList.size(), flag);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0095", 1);
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0095");
	}
}
