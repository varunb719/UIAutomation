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
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0102 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that if any one comliance check is selected in global setting then it should reflect in testplan setting>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0102");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_J_0102(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0102 ..... ", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				Name.click();
			}
			if (Name.getText().equals("MXF settings")) {
				Name.click();
				break;
			}
		}
		
		
		 elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Compliance")) {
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
			 
			for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
				//System.out.println(elem.getAttribute("aria-label"));
				if(elem.getText().trim().equals("AS-03 Compliance")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on "+ elem.getText() ,1,"EQ",1, 1);
					elem.click();
					break;
				}
			}
			elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
			wb = elementparser1.getElementObj();
			
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("div", wb)) {
				if (Elem.getText().equals("Save")) {
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0502] :Click on save button ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			
			
			Testplan.accessTestplan().openTestplan("Material eXchange Format (MXF) Test Plan");
			Browser.getBrowserInstance().delay(5);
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
			 elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			 wb = elementparser1.getElementObj();
			for (WebElement Name : ElementParser.accessParser().getListOfElements("span", wb)) {
				if (Name.getText().equals("Common settings")) {
					Name.click();
				}
				if (Name.getText().equals("MXF settings")) {
					Name.click();
					break;
				}
			}
			flag = 0;
			elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			wb = elementparser1.getElementObj();
			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", wb)) {
				if (elem.getAttribute("nameofnode") != null
						&& elem.getAttribute("nameofnode").equals("Compliance")) {
					for (WebElement e : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if (flag == 1 && e.getText().equals("AS-03 Compliance")) {
							flag++;
							break outer;
						}

						if (flag == 0 && e.getText().equals("Inherit")) {
							flag++;
						}
					}

				}
			}
			this.objBrowser.objTLM.addReport(
					" [ MESS | TestCase ] :'compliance check is selected in global setting then it should reflect in testplan setting",
					1, "EQ", flag, 2);
   	 

	}

	public String readFile(String file) {
		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while (scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;

	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0102 ..... ", 1);
		
	}
}
