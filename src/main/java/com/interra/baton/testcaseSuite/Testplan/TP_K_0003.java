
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_K_0003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that admin user can add any eye ball QC checks present at global level.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0003,TP_K_0004,TP_K_0014");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0003(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0003,TC_TP_1137, TC_TP_1147", 1);
		/******** Go to testplan page. ***********/
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan","TP_K_0003");
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		Browser.getBrowserInstance().delay(3);
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck");
		map.put("Label *", "EyeBallQC1136");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		
		
			
		/********Verify New Eye Ball QC check added ***********/
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().openTestplan("TP_K_0003");
		Testplan.accessTestplan().selectTestplanSection("Video");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBallQC1136");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("EyeBallQC1136").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		}
		
		/*******************
		 *TC_TP_1147
		 * Verify that user can search Eye Ball QC checks at test plan editor.*
		 *******************/
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
		WebElement tab = tabparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem : List1) {
			try {
				if (elem.getText().trim().equals("Container")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicked On Container Tab", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		 tabparser = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN");
		 tab = tabparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", tab);
		for (WebElement elem : List2) {
			try {
				if (elem.getTagName().equals("input")) {
					elem.sendKeys("EyeBallQC1136");
					elem.sendKeys(Keys.ENTER);
					break;
				}
			} catch (Exception e) {
			}
		}
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		tab = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", tab)) {
			System.out.println(elem.getText());
			if (elem.getText().equals("EyeBallQC1136")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : User can search Eye Ball QC checks at test plan editor", 1, "EQ",
				flag , 1);
		
		
		
		
		
		
		/*******************
		 *TC_TP_1137
		 * Verify that Baton would throw error message on adding same Eye Ball QC check second time. *
		 *******************/
		flag=0;
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(s.equals("A custom check with same name already exists")){
			flag++;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Baton would throw error message on adding same Eye Ball QC check second time ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0003,TC_TP_1137, TC_TP_1147", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_K_0003");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
		List<String> list = new ArrayList<String>();
		list.add("QCCheck");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
	}
}
