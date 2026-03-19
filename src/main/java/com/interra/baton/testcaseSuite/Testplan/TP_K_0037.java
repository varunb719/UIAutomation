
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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_K_0037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify if user should not be able to Import invalid XML file for eyeballqcschema.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0037");
		attributeMap.put("SVN_REVISION", "79725");
	}

	public TP_K_0037(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0037", 1);
		/******** Go to testplan page. ***********/
		
		String path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump"+File.separator+"TestPlan"+File.separator+"3D file Testplan.xml" ;
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
			
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		wb = elementparser1.getElementObj();
		
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (Elem.getText().equals("Import")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_K_0037] :Click on Import Button ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("input", elem)){
			if(elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("file"))
			{
				elem1.sendKeys(path);
				break;
			}
		}
		
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("input", elem)){
			if(elem1.getAttribute("data-dojo-attach-point")!=null && elem1.getAttribute("data-dojo-attach-point").equals("importButton"))
			{
				elem1.click();
				break;
			}
		}
		
		flag=0;
		elem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("li", elem)){
			System.out.println(elem1.getText());
			if(elem1.getText().equalsIgnoreCase("Error: Invalid element 'testplan' found. Document root tag must be eyeballQCSchemaItems"))
			{
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_K_0037] :Verify if user should not be able to Import invalid XML file for eyeballqcschema.", 1, "EQ",flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1136,TC_TP_1137, TC_TP_1147", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TC_TP_1136");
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
