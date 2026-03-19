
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
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0100 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Data->Closed caption section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0100");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0100(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0100", 1);
		int flag =0;
		String content= null;

		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		 
		String golden = "{Program Name={Log=OFF, Check=OFF}, Program Rating Presence={Log=---, Check=OFF}, CC608 "
				+ "Language={Log=OFF, Check=OFF}, US TV Parental Guidelines={Log=OFF, Check=OFF}, CC608 Service "
				+ "Count={Log=OFF, Check=OFF}, Line Ending Sequence={Log=OFF, Check=OFF}, CC708 Services={Log=OFF, Check=OFF}, "
				+ "CC708={Log=OFF, Check=OFF}, CC608={Log=OFF, Check=OFF}, Start TimeCode={Log=OFF, Check=OFF}, "
				+ "CC608 Services={Log=OFF, Check=OFF}, CC608 Paint Style={Log=OFF, Check=OFF}, CGMS-A={Log=OFF, Check=OFF},"
				+ " Dropout={Log=---, Check=OFF}, CC708 Paint Style={Log=OFF, Check=OFF}, Canadian English Language Rating={Log=OFF, Check=OFF}, Caption Alignment={Log=---, Check=OFF}, Word Matcher={Log=---, Check=OFF}, Duration={Log=OFF, Check=OFF}, TimeCode Type={Log=OFF, Check=OFF}, Canadian French Language Rating={Log=OFF, Check=OFF}, Spell Check={Log=---, Check=OFF}, CC708 Service Count={Log=OFF, Check=OFF}, CC708 Language={Log=OFF, Check=OFF}, MPA={Log=OFF, Check=OFF}}";
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("CC608 Service Count");
		FeatureList.add("CC608 Services");
		FeatureList.add("CC608 Language");
		FeatureList.add("CC608 Paint Style");
//		FeatureList.add("CC608 Validity");
		FeatureList.add("CC608");
		FeatureList.add("CC708 Service Count");
		FeatureList.add("CC708 Services");
		FeatureList.add("CC708 Language");
		FeatureList.add("CC708 Paint Style");
//		FeatureList.add("CC708 Validity");
		FeatureList.add("CC708");
		FeatureList.add("Duration");
		FeatureList.add("Line Ending Sequence");
		FeatureList.add("Start TimeCode");
		FeatureList.add("TimeCode Type");
		FeatureList.add("CGMS-A");
		FeatureList.add("Program Name");
		FeatureList.add("Program Rating Presence");
		FeatureList.add("MPA");
		FeatureList.add("US TV Parental Guidelines");
		FeatureList.add("Canadian English Language Rating");
		FeatureList.add("Canadian French Language Rating");
		FeatureList.add("Caption Alignment");
		FeatureList.add("Dropout");
		FeatureList.add("Word Matcher");
		FeatureList.add("Spell Check");

		
		
		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		TLM.accessTLM().addReport("CURRENT MAP > " + mlogschecks,1);
		TLM.accessTLM().addReport("CURRENT golden > " + golden,1);
		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ALL LOGS AND CHECKS VERIFIED FOR Closed Caption.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closed Caption logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		FeatureList.remove("CC608 Language");
		FeatureList.remove("CC708 Language");
		
		for(String feat : FeatureList)
		{
			
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			try{
				TestplanOR.getDisplayedElement("RELATED_SETTINGS").click();
			}catch(Exception e){}
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			if(content.contains("CC608 Service Count")||content.contains("CC608 Services")||content.contains("CC608 Paint Style")||content.contains("Valid CC608 data")||content.contains("Closed Caption 608 Data")||content.contains("CC708 Service Count")||content.contains("CC708 Services")||content.contains("CC708 Paint Style")||content.contains("Valid CC708 data")||content.contains("Closed Caption 708 Data")||content.contains("Duration")||content.contains("Line Ending Sequence")||content.contains("Start TimeCode")||content.contains("TimeCode Type")||content.contains("Program Name")||content.contains("CGMS-A")||content.contains("Program Rating")||content.contains("Captions and audio are not aligned for")||content.contains("Dropout")||content.contains("Any Word")||content.contains("Misspelled word detected")|| (content.contains("Program Rating") && content.contains("Content Label")))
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0100", 1);
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0100");
	}
}
