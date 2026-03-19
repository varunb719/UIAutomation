package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J342 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that width of Search box present on Tasks page gets increases  when click on it.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J342, POS_GUI_J342 ,POS_GUI_J343 ,POS_GUI_J347 , POS_GUI_J348");
		attributeMap.put("SVN_REVISION", "65370");
	}

	public POS_GUI_J342(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_J342 ..... ", 1);

//		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		Browser.getBrowserInstance().delay(2);
		
		WebElement elm  = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@placeholder = '"+SuiteUtility.accessSuiteUtility().getValue("search")+"' and @data-dojo-attach-point = 'search']"));
		String width = elm.getCssValue("width");
		System.out.println("WIDTH GOT IS ::: " + width);
		
		elm.click();
		elm.sendKeys("..");
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(elm).perform();
		
		Browser.getBrowserInstance().delay(2);
		
		WebElement elm1  = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@type = 'input' and @placeholder = '"+SuiteUtility.accessSuiteUtility().getValue("search")+"']"));
		String width1 = elm1.getCssValue("width");
		System.out.println("WIDTH AFTER  GOT IS ::: " + width1);
		
		int flag = 0;
		if(Integer.parseInt(width.split("px")[0]) < Float.parseFloat(width1.split("px")[0])){
			flag = 1;
		}
		
		System.out.println("FLAG GOT IS ::: " + flag);
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : The width of the search box increases", 1,
				"EQ",flag , 1);
		
		//To check on the testplan page.
		Testplan.accessTestplan().gotoTestplanPage();
		
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("Global Test Plan");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> testPlanName = new ArrayList<String>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("Global Test Plan")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  User is able to search testplan  ",1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : User is able to search testplan  ",1, "EQ", 0, 1);
		}
	}


	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J342 ..... ", 1);

	}
}