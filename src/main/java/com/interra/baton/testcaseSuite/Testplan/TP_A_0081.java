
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

public class TP_A_0081 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	private boolean add;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Video->H.264 Video section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0081");
		attributeMap.put("SVN_REVISION", "77817");
	}

	public TP_A_0081(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0081", 1);
		int flag =0;
		String content= null;

		//Golden string for logchecks 
		String golden = "{MBAFF Mode={Log=OFF, Check=OFF}, 3D SEI Flag={Log=OFF, Check=OFF}, Constraint Set0 Flag={Log=OFF, Check=OFF}, CPB Size={Log=OFF, Check=OFF}, DPB Size={Log=ON, Check=OFF}, Reference Frame Count={Log=OFF, Check=OFF}, Profile={Log=ON, Check=OFF}, Constraint Set3 Flag={Log=OFF, Check=OFF}, Entropy Coding Mode={Log=OFF, Check=OFF}, IDR Frequency={Log=OFF, Check=OFF}, Bitrate Mode={Log=OFF, Check=OFF}, Constraint Set1 Flag={Log=OFF, Check=OFF}, Video Full Range Flag={Log=OFF, Check=OFF}, Counting Type={Log=OFF, Check=OFF}, Level={Log=ON, Check=OFF}, Picture Coding Type={Log=OFF, Check=OFF}, Constraint Set2 Flag={Log=OFF, Check=OFF}, Slice Count={Log=OFF, Check=OFF}, PicStruct={Log=OFF, Check=OFF}}";
				
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("3D SEI Flag");
		FeatureList.add("Bitrate Mode");
		FeatureList.add("CPB Size");
		FeatureList.add("Constraint Set0 Flag");
		FeatureList.add("Constraint Set1 Flag");
		FeatureList.add("Constraint Set2 Flag");
		FeatureList.add("Constraint Set3 Flag");
		FeatureList.add("Counting Type");
		FeatureList.add("DPB Size");
		FeatureList.add("Entropy Coding Mode");
		FeatureList.add("IDR Frequency");
		FeatureList.add("Level");
		FeatureList.add("MBAFF Mode");
		FeatureList.add("PicStruct");
		FeatureList.add("Picture Coding Type");
		FeatureList.add("Profile");
		FeatureList.add("Reference Frame Count");
		FeatureList.add("Slice Count");
		FeatureList.add("Video Full Range Flag");
		
		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("H.264 Video");
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All logs and checks verified for H.264 Video.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : H.264 Video logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		System.out.println("feature list");
	
		for(String feat : FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			System.out.println("PAGE CONTENTS");
			System.out.println(content);
			if(content.contains("3D SEI Flag") || content.contains("Bitrate Mode") || content.contains("CPB Size") || content.contains("Constraint Set0 Flag") || content.contains("Constraint Set1 Flag") || content.contains("Constraint Set2 Flag") || content.contains("Constraint Set3 Flag") || content.contains("Counting Type") || content.contains("DPB Size") || content.contains("Entropy Coding Mode") || content.contains("IDR Frequency") || content.contains("Level") || content.contains("MBAFF Mode") || content.contains("PicStruct") || content.contains("Picture Coding Type") || content.contains("Profile") || content.contains("Reference Frame Count") || content.contains("Slice Count") || content.contains("Video Full Range Flag"))
			{
				flag ++;
			}else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Feature verification failed for: "+  feat, 1, "EQ", 0, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION FOR LABELS IN ALL FEATURES. No of fields matched " + flag , 1, "EQ", FeatureList.size(), flag);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : No clean slate operations for TP_A_0081", 1);
	
	}
}
