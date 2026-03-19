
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

public class TP_K_0012 {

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
				"Verify that EyeBall QC check is also copied if user copy a test plan. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0012");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0012(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0012", 1);
		/******** Go to testplan page. ***********/

	
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Audio");
		map.put("Name *", "QCCheck1145");
		map.put("Label *", "EyeBallQC1145");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);

		/********Open test plan and enable check***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
			value.add("Check");
			map1.put("EyeBallQC1145", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		/// /** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
//		try{
//		SuiteUtility.accessSuiteUtility().closeBatonPopup();
//		}
//		catch(Exception e){
//			
//		}
		/********Create Test Plan Version***********/
		
		Testplan.accessTestplan().copyTestplan("Global Test Plan", "TP1145", "OK");
		
		
		/********Verify check is enabled after copying the test plan ***********/
		Testplan.accessTestplan().openTestplan("TP1145");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBallQC1145");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("EyeBallQC1145").get("Check").equals("ON")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been enabled after copying the testplan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been enabled after copying the testplan ", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1143", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		//Testplan.accessTestplan().deleteTestplanVersion("TP1149", "1", "NEWEYEBALLCHECK", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP1145");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	}
}
