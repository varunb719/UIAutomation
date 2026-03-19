package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0168 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that if any one comliance check is selected in global setting then it should reflect in testplan setting>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0168, TP_A_0739");
		attributeMap.put("SVN_REVISION", "79725");
	}

	public TP_J_0168(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0168, TP_J_1194 ..... ", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("MXF settings");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement wb = elementparser1.getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equalsIgnoreCase("Report Conformance in Pre-charge Region")) {
				for (WebElement e : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (e.getTagName().equals("table")) {
						e.click();
						break outer;
					}
				}
			}
		}
		int flag=0;
			elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			wb = elementparser1.getElementObj();
			 
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", wb)) {
				System.out.println(elem.getText());
				if(elem.getText().contains("Disable") && elem.getText().contains("Warning") && elem.getText().contains("Default")){
					flag++;
					break;
				}
			}

			this.objBrowser.objTLM.addReport(
					" [ MESS | TestCase ] :New Check Report Conformance in Pre-charge Region has been added woth different values",
					1, "EQ", flag, 1);
			/*******************
			 * TP_J_1194
			 Verify that a new setting for Silence->Minimum Duration should be added in testplan global settings->Audio settings.**/
			Home.accessHome().ClickOnLogOutDropDown();
			flag=0;
			Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
			Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
			 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			 wb = elementparser1.getElementObj();
//			 for (WebElement elem : ElementParser.accessParser().getListOfElements("img", wb)) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
				if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Silence")) {
							elem.click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on "+ elem.getAttribute("name") ,1,"EQ",1, 1);
							break;
						}
			}
			 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			 wb = elementparser1.getElementObj();
			outer:for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
				if (elem.getAttribute("id") != null && elem.getAttribute("id").equalsIgnoreCase("Silence_MinimumDuration")) {
					for(WebElement elemchild : ElementParser.accessParser().getListOfDescendantElements(elem) ){
						if(flag==0 && elemchild.getTagName()!=null && elemchild.getTagName().equals("input") && elemchild.getAttribute("value").equals("1500")){
							flag++;
						}
						if(flag==1 && elemchild.getTagName()!=null && elemchild.getTagName().equals("span") && elemchild.getText().equals("msec") ){
							flag++;
							break outer;
						}
					}
				}		
			}
			
			//new setting for silence having a component as 'Minimum Duration'.
			//The default value should be 1500 msec.
			TLM.accessTLM().addReport("New setting for silence having a component as 'Minimum Duration'with default value should be 1500 msec is present" ,1,"EQ",flag, 2);

			/**
			 * TC_TP_1195
			 Verify that a new setting for Silence->Minimum Duration should be added in testplan settings->Audio settings.
			 **/
			Testplan.accessTestplan().RemoveAndImportTestPlan("TC_TP_1195");
			
			Testplan.accessTestplan().openTestplan("TC_TP_1195");
			Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
			 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			 wb = elementparser1.getElementObj();
//			 for (WebElement elem : ElementParser.accessParser().getListOfElements("img", wb)) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
				if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Silence")) {
							elem.click();
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on "+ elem.getAttribute("name") ,1,"EQ",1, 1);
							break;
						}
			}
			flag=0;
			 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			 wb = elementparser1.getElementObj();
			outer:for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
				if (elem.getAttribute("id") != null && elem.getAttribute("id").equalsIgnoreCase("Silence_MinimumDuration")) {
					for(WebElement elemchild : ElementParser.accessParser().getListOfDescendantElements(elem) ){
						if(flag==0 && elemchild.getTagName()!=null && elemchild.getTagName().equals("input") && elemchild.getAttribute("value").equals("1500")){
							flag++;
						}
						if(flag==1 && elemchild.getTagName()!=null && elemchild.getTagName().equals("span") && elemchild.getText().equals("msec") ){
							flag++;
							break outer;
						}
					}
				}		
			}
			
			TLM.accessTLM().addReport("New setting for silence having a component as 'Minimum Duration'with default value should be 1500 msec is present in Test Plan Settings" ,1,"EQ",flag, 2);
			
			
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0168 ..... ", 1);
		
	}
}
