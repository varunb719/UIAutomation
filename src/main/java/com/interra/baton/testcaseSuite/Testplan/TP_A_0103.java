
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

public class TP_A_0103 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the checks present in Image Quality section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0103");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0103(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0103", 1);
		int flag =0;
		String content= null;

		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Image Quality");
		 
		String golden = "{Black Bars={Log=---, Check=---}, RGB Color Gamut={Log=OFF, Check=OFF}, Blurriness={Log=---, Check=OFF}, Brightness={Log=OFF, Check=OFF}, Blockiness={Log=---, Check=OFF}, Black Frames={Log=---, Check=OFF}, Freeze Frames={Log=---, Check=OFF}, Out of Range Pixels={Log=OFF, Check=OFF}, Contrast={Log=OFF, Check=OFF}}";
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();

		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Blockiness");
		FeatureList.add("Blurriness");
		FeatureList.add("Brightness");
		FeatureList.add("Contrast");
		FeatureList.add("Black Bars");
		FeatureList.add("Black Frames");
		FeatureList.add("Freeze Frames");
		FeatureList.add("RGB Color Gamut");
		FeatureList.add("Out of Range Pixels");
		FeatureList.add("Narrow/Full Range");


		
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);

		if(mlogschecks.toString().equalsIgnoreCase(golden))
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ALL LOGS AND CHECKS VERIFIED FOR Image Quality.", 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Image Quality logs and checks couldnt be verified. Current: " + mlogschecks , 1, "EQ", 0, 1);
		}
		
		//click on each and verify corresponding labels
		ElementParser secondtab = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		for(WebElement image : ElementParser.accessParser().getListOfElements("img", secondtab.getElementObj()))
		{	
			if(image.getAttribute("src")!= null && image.getAttribute("src").contains("/@@/batonimage/new_image/vq_dropdown_hidden.png"))
				WebUtility.accessWebUtility().clickElement(image);
		}
		
		for(String feat : FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feat);
			ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			content = tabparser.getElementObj().getText();
			if(content.contains("Freeze Frame persists") || (content.contains("Brightness Level") && content.contains("Brightness Level change") && content.contains("persists")) || (content.contains("Contrast Level") && content.contains("persists")) || (content.contains("Letter Box Height") && content.contains("Pillar Box Width") && content.contains("Top Bar Width") && content.contains("Bottom Bar Width") && content.contains("Left Bar Width") && content.contains("Right Bar Width") && content.contains("Width Change") && content.contains("Asymmetric Black Bars detected") && content.contains("Skewed Black Bars detected")) || (content.contains("Black Frames in Lead-in")&&content.contains("Black Frames in Lead-out") && content.contains("Black Frames during Image sequence")) || (content.contains("Out of Gamut pixels") && content.contains("persists")) || (content.contains("Out of range Pixels") && content.contains("persists")&&content.contains("Acceptable Levels")) || (content.contains("Blockiness Level") && content.contains("persists")) || (content.contains("Blurriness Level")&&content.contains("persists")) || (content.contains("Image Signal Range") && content.contains("Pixels out of narrow range is")))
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0103", 1);
		//Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0103");
	}
}
