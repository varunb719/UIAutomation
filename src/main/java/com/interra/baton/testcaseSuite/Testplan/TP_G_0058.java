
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

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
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

public class TP_G_0058 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify different options present while creating testplan at step 2 Select Workflow Stage & Level");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_G_0058");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_G_0058(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0058", 1);
		/******** Go to testplan page. ***********/
		
		List<WebElement> List = new ArrayList<WebElement>();
		Testplan.accessTestplan().gotoTestplanPage();
		// Click on create button
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			System.out.println(Elem.getText());
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		// Click on Built In Test Plan
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("scratchButton")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		flag=0;
		Browser.getBrowserInstance().delay(5);
		//Validating values for Test Plan Level
		WebElement Popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> options = new ArrayList<WebElement>();
		outer :for(WebElement e : ElementParser.accessParser().getListOfElements("select", Popup)){
			if(e.getAttribute("data-dojo-attach-point").equals("levelSelect")){
				options = ElementParser.accessParser().getListOfChildElements(e);
			for(WebElement opt : options){
				if(flag==4){
					break outer;
				}
				if(opt.getAttribute("label").equals("0 (Only Eyeball)")||opt.getText().equals("1 (Only Headers)")||opt.getText().equals("2 (Full Parsing)")
						||opt.getText().equals("3 (Full Decoding)")){
					flag++;
				}
			}
			
			}
			
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : All test plan levels are available", 1, "EQ",
				flag , 4);
		flag=0;
		options.clear();
		outer :for(WebElement e : ElementParser.accessParser().getListOfElements("select", Popup)){
			if(e.getAttribute("data-dojo-attach-point").equals("stageSelect")){
				options = ElementParser.accessParser().getListOfChildElements(e);
			for(WebElement opt : options){
				if(flag==5){
					break outer;
				}
				if(opt.getText().equals("Analog Tape Ingest")||opt.getText().equals("Digital Tape Ingest")||opt.getText().equals("Digital File Ingest")
						||opt.getText().equals("Edit")||opt.getText().equals("Transcode")){
					flag++;
				}
			}
			
			}
			
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : All Work Flow levels are available ", 1, "EQ",
				flag , 5);
		flag=0;
		options.clear();
		outer :for(WebElement e : ElementParser.accessParser().getListOfElements("select", Popup)){
			if(e.getAttribute("data-dojo-attach-point").equals("videoQualitySelect")){
				options = ElementParser.accessParser().getListOfChildElements(e);
			for(WebElement opt : options){
				if(flag==3){
					break outer;
				}
				if(opt.getText().equals("Low Quality")||opt.getText().equals("Medium Quality")
						||opt.getText().equals("High Quality")){
					flag++;
				}
			}
			
			}
			
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : All Video Quality levels are available", 1, "EQ",
				flag , 3);
		
		flag=0;
		options.clear();
		outer :for(WebElement e : ElementParser.accessParser().getListOfElements("select", Popup)){
			if(e.getAttribute("data-dojo-attach-point").equals("audioQualitySelect")){
				options = ElementParser.accessParser().getListOfChildElements(e);
			for(WebElement opt : options){
				if(flag==3){
					break outer;
				}
				if(opt.getText().equals("Low Quality")||opt.getText().equals("Medium Quality")
						||opt.getText().equals("High Quality")){
					flag++;
				}
			}
			
			}
			
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : All Audio Quality levels are available", 1, "EQ",
				flag , 3);
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_1143", 1);

	}
}
