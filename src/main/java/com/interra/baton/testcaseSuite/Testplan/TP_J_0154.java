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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0154 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the pattern applied for  'Analyze Sidecar Captions/Subtitles' is correctly displayed in the Version Viewer");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0154, TP_A_0512");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_J_0154(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0154, TP_A_0512", 1);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0154");
		TestplanNew.accessTestplanNew().openTestplan("TP_J_0154");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Data settings");
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement wb = elementparser1.getElementObj();
		int flag = 0;
		
		/**TP_J_0877  - Verify that, at testplan level, a Dump Text Information (Closed Captions/Subtitles) check box is added in the GUI.And it should be disabled by default.**/
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("DumpTextInfo")) {
				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (elem.getTagName().equals("input") && elem.getAttribute("type").equals("checkbox") && !elem.isSelected()) {
						flag++;
						break outer;
					}
				}

			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0877  ] : “Dump Text Information (Closed Captions/Subtitles)” check box is added in the GUI.And it is disabled by default",
				1, "EQ", flag, 1);
		
		
		/**TP_J_0154, */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img", wb)) {
//			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Analyze Sidecar Captions/Subtitles")) {
//						elem.click();
//						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on "+ elem.getAttribute("name") ,1,"EQ",1, 1);
//						break;
//					}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
//		wb = elementparser1.getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) {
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
		
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Analyze Sidecar Captions/Subtitles");
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) {
				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (elem.getTagName().equals("input") && elem.getAttribute("type").equals("checkbox")) {
						elem.click();
						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked on the check box ", 1, "EQ",
								1, 1);
						break outer;
					}
				}

			}
		}
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Pattern") && elem.getAttribute("type").equals("text")){
				flag++;
				elem.clear();
				elem.click();
				elem.sendKeys(".*.stl");
				elem.click();
				break;
					}
		}
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			}
		}
		
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		Testplan.accessTestplan().createTestplanVersion("TP_J_0154", "MyVerison1493");
		
		 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		 wb = elementparser1.getElementObj();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (spanObj.getAttribute("class").contains("versionimg")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0154  ] : Clicked on the version viewer ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(spanObj), 1);
				break;
			}
		}
		
		WebElement Popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", Popup)) {
			if (spanObj.getText().equals("Settings")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0154  ] : Clicked on the settings section in version viewer ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(spanObj), 1);
				break;
			}
		}
		flag=0;
		Popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("tr", Popup)) {
			System.out.println(spanObj.getText());
			if (spanObj.getText().contains(".*.stl")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0154  ] : the pattern applied for  'Analyze Sidecar Captions/Subtitles' is correctly displayed in the Version Viewer",
				1, "EQ", flag, 1);	
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0154, TP_J_0877  ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0154");
	}
}
