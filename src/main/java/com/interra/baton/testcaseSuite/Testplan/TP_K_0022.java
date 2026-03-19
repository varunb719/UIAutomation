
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

public class TP_K_0022 {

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
				"Verify that Baton shows eyeball QC diff in case one check has different severity and other check has different severity for any custom EyeBall QC check.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0022");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0022(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0022", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().gotoTestplanPage();
		//Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		Navigator.navigateTo("Eyeball QC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck1155");
		map.put("Label *", "EyeBallQC1155");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);

		/******** Open test plan and enable check ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TestPlan1");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TestPlan2");
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("TestPlan1");
		Testplan.accessTestplan().selectTestplanSection("Video");
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> newcheck1 = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option2 = new HashMap<String,String>();	
		
		Option2.put("Report as", "Warning");
		newcheck1.put("Severity", Option2);
		data4.put("Check", newcheck1);
					
		int flag = 0;
		Testplan.accessTestplan().editRestrictionPane("EyeBallQC1155", data4);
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
//			SuiteUtility.accessSuiteUtility().closeBatonPopup();
//			}
//			catch(Exception e){
//				
//			}
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("TestPlan2");
		Testplan.accessTestplan().selectTestplanSection("Video");
		HashMap<String, HashMap<String,HashMap<String,String>>> data5 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> newcheck2 = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option = new HashMap<String,String>();	
		
		Option.put("Report as", "Fatal");
		newcheck2.put("Severity", Option);
		data5.put("Check", newcheck2);
					
		 flag = 0;
		Testplan.accessTestplan().editRestrictionPane("EyeBallQC1155", data5);
		/// /** Save Changes */
		 sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		 sec = sectionparser.getElementObj();
		 List2.clear();
		 List2 = ElementParser.accessParser().getListOfElements("input", sec);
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
//			SuiteUtility.accessSuiteUtility().closeBatonPopup();
//			}
//			catch(Exception e){
//				
//			}
		
		Testplan.accessTestplan().gotoTestplanPage();
		sectionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		sec = sectionparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TestPlan1", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TestPlan2", "CheckBox", "ON", "Backward");

		
    	String previous =  objBrowser.getDriverInstance().getWindowHandle();
    	
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		sec = tabparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", sec)) {
			if (elem.getText().equals("Compare")) {
				
				TLM.accessTLM().addReport(" [ REPORT | TP_K_0022  ] : Clicked on Compare button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		Browser.getBrowserInstance().delay(3);
		
//		tabparser = ElementParser.accessParser().processElementAsForm("TPSECTIONVIEWER");
//		sec = tabparser.getElementObj();
//		flag = 0;
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", sec)) {
//			if (elem.getText().equals("EyeBallQC1155")||elem.getText().equals("Warning") || elem.getText().equals("Fatal")){
//				flag++;
//			}
//			if(flag==3){
//				break;
//			}
//		}
		
		String xpath_section = "//span[contains(text(),'Sections')]";
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath_section)).click();
		
		Browser.getBrowserInstance().delay(3);
		String xpath =  "//tr[contains(@class,'EyeballQC')]/td[@name='Quality' and @group='Eyeball QC']";
				
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).click();
		Browser.getBrowserInstance().delay(5);
		
		String xpath1 = "//div[@data-dojo-attach-point='sectionSelectionPane']/button";
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1)).click();
		Browser.getBrowserInstance().delay(5);
		
		String xpath_chk = "//div[@data-dojo-attach-point='differenceData']//table[@class='DiffTableGenerator']//tr[2]//td//strong";
		flag = 0;
		for (WebElement elem  : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath_chk))) {
			System.out.println("Elem == " + elem.getText());
			//String xpath_chk1= "//div[@data-dojo-attach-point='differenceData']//table[@class='DiffTableGenerator']//tr[2]//td//strong";
			
			if(elem.getText().equals("Hum")  || elem.getText().contains("True")){
				flag++;
			}
		}
//		
		TLM.accessTLM().addReport(" [ REPORT | TP_K_0022  ] :  Baton shows eyeball QC diff in case one check has"
				+ " different severity and other check has different severity for any custom EyeBall QC check.", 1, "EQ",
				flag, 3);
		
    	//After All work is done 
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0022", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan2");
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		

	}
}
