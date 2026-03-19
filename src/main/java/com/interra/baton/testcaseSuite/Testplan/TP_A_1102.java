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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_1102 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify \"Video Track Properties\" if \"Show Advanced Options\" is enabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1102");
		attributeMap.put("SVN_REVISION", "92584");
	}

	public TP_A_1102(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1102", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_1102");
		Testplan.accessTestplan().openTestplan("TP_A_1102");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		Testplan.accessTestplan().ClickOnLogOrCheckTab("Check");
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@class='normaltable3']")))){
			if(elm.getText().contains("Video Essence Type") || elm.getText().contains("Essence Container Type") || elm.getText().contains("Stored WxH") ){
				flag++;
			}
			if(elm.getText().contains("Display WxH") || elm.getText().contains("Display Aspect Ratio Width") || elm.getText().contains("Display Aspect Ratio Height") ){
				flag++;
			}
			if(elm.getText().contains("Sample Rate") || elm.getText().contains("Chroma Format") || elm.getText().contains("Black Reference Level") ){
				flag++;
			}
			if(elm.getText().contains("White Reference Level") || elm.getText().contains("Active Format Descriptor") || elm.getText().contains("Transfer Characteristic") ){
				flag++;
			}
			if(elm.getText().contains("Color Space") || elm.getText().contains("Component Min Reference") || elm.getText().contains("Component Max Reference") ){
				flag++;
			}
			if(elm.getText().contains("Stored Width") || elm.getText().contains("Stored Height") || elm.getText().contains("Display Width") ){
				flag++;
			}
			if(elm.getText().contains("Display Height") || elm.getText().contains("Edit Rate Numerator") || elm.getText().contains("Edit Rate Denominator") ){
				flag++;
			}
			if(elm.getText().contains("Field Dominance") || elm.getText().contains("Video Line Map 0") || elm.getText().contains("Video Line Map 1") ){
				flag++;
			}
			if(elm.getText().contains("Sampled Topness") || elm.getText().contains("Bitrate") || elm.getText().contains("Frame Layout") ){
				flag++;
			}
			if(elm.getText().contains("Sampled WxH") || elm.getText().contains("Signal Standard") || elm.getText().contains("Mastering Display Primaries")){
				flag++;
			}
			if(elm.getText().contains("White Point Chromaticity") || elm.getText().contains("Mastering Display Maximum Luminance") || elm.getText().contains("Mastering Display Minimum Luminance") ){
				flag++;
			}
			if( elm.getText().contains("Essence Container UL") || elm.getText().contains("Picture Essence Coding UL") || elm.getText().contains("Parameter(s)") ){
				flag++;
			}
		}
		flag-=2;
		TLM.accessTLM().addReport("[ REPORT | TP_A_1106 ] : 36 Features are present over at the 4th pane ",1, "EQ", flag, 36);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1102", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1102");
	}
}
