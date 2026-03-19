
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

public class TP_A_0091 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Audio->AAC Audio section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0091");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0091(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0091", 1);
		int flag =0;
		String content= null;

		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("AAC Audio");
		 
		String golden = "{Header Type={Log=OFF, Check=OFF}, Object Type={Log=OFF, Check=OFF}, AAC Content={Log=OFF, Check=OFF}, SBR Sampling Frequency={Log=OFF, Check=OFF}, Encoded Bitrate Mode={Log=ON, Check=OFF}, Stream Type={Log=OFF, Check=OFF}, TNS Data={Log=OFF, Check=OFF}}";
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("AAC Content");
		FeatureList.add("Encoded Bitrate Mode");
		FeatureList.add("Header Type");
		FeatureList.add("Object Type");
		FeatureList.add("SBR Sampling Frequency");
		FeatureList.add("Stream Type");
		FeatureList.add("TNS Data");	
		
		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ALL LOGS AND CHECKS VERIFIED FOR AAC Audio.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : AAC Audio logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		
		for(String feat : FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			if(content.contains("AAC Content")||content.contains("Encoded Bitrate Mode")||content.contains("Header Type")||content.contains("Object Type")||content.contains("SBR Sampling Frequency")||content.contains("Stream Type")||content.contains("TNS Data"))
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0091", 1);
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0091");
	}
}
