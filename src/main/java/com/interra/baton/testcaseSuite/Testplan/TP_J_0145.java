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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0145 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Checked that warning message is displayed while saving the testplan if region marking is enable and large thumbnail check is not enable");
		attributeMap.put("JIRA_ID", "BTN-32505");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0145");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_J_0145(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0145 ..... ", 1);
		
		int flag=0;
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TCTP1483");
		Testplan.accessTestplan().openTestplan("TCTP1483");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
	
//		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser1.getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("RegionMarking")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						elem.click();
//						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
//								1, 1);
//						break outer;
//					}
//				}
//
//			}
//		}
//		
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
//		
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				flag++;
//				elem.click();
//				break;
//			}
//
//		}
//		
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Region Marking");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("showRegions") && elem.getAttribute("role").equals("checkbox") && !elem.isSelected()) {
						
						elem.click();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on "+ elem.getAttribute("name") ,1,"EQ",1, 1);
						break;
					}
		}
             Browser.getBrowserInstance().setAPIStepMark(1);
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			 flag=0;
			WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("div", popup)) {
				if (Elem.getText().contains("Warning for Region Marking: With Region Marking, Large Thumbnails should also be enabled.")) {
					flag=1;
					break;
				}
			}
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0145] :Baton Throws warnings while saving test plan"
					+ " if if region marking is enable and large thumbnail check is not enable", 1, "EQ", flag, 1);	
			
			SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0145 ..... ", 1);
		

		Testplan.accessTestplan().openTestplan("TCTP1483");
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("Video and Image settings")) {
				Name.click();
				break;
			}
		}
		
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("RegionMarking")) {
				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (elem.getTagName().equals("span") && elem.getText().equals("Override")) {
						elem.click();
						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
								1, 1);
						break outer;
					}
				}

			}
		}
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
		wb = elementparser1.getElementObj();
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getText() != null && elem.getText().equals("Inherit")) {
				elem.click();
				break;
			}

		}
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TCTP1483");
	}
}
