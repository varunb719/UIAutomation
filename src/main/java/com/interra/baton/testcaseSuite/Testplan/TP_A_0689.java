
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0689 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that the Acceptable Confidence Score setting should accept values between 1-100% only.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0689");
		attributeMap.put("SVN_REVISION", "74997");
	}

	public TP_A_0689(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0689", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("TP_A_0689");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}		
		Testplan.accessTestplan().openTestplan("TP_A_0689");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");

		// Click on the feature
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
			Table objTable = new Table(tab1);
			int Row = objTable.getRowCount();
			for (int i = 0; i < Row; i++) {
				for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
					try {
						if (elem.getText().trim().equals("Language")) {
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim()
											+ " Feature ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
			try {
				if (elem.getText() != null && elem.getText().equals("Related Settings")) {
					elem.click();
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem.getText() + " tab", 1,
							"EQ", 1, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (ele.getAttribute("componentname") != null
					&& ele.getAttribute("componentname").equals("ConfidenceScore")) {
				for (WebElement wb : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (wb.getTagName().equals("input") && wb.getAttribute("name") != null
							&& wb.getAttribute("name").equals("ConfidenceScore")
							) {
						wb.clear();
						wb.sendKeys("20");
						break outer;
					}
				}
			}

		}
		
		//CLick on save changes
//	 FAILING FOR 7.4		
//		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
//		wb= elementparser.getElementObj();
//		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", wb)){
//			if(Elem.getAttribute("value")!=null &&Elem.getAttribute("value").equals("Save Changes")){
//				TLM.accessTLM().addReport(" [ REPORT | TP_A_0054 ] : Clicked on save changes button",1, "EQ",WebUtility.accessWebUtility().clickElement(wb), 1);
//					   }
//				    }
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		//Verify the changes 
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");

		// Click on the feature
		featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		fe = featuresparser.getElementObj();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
			Table objTable = new Table(tab1);
			int Row = objTable.getRowCount();
			for (int k = 0; k < Row; k++) {
				for (WebElement elem1 : objTable.getElementObjListOfCell(k, 0)) {
					try {
						if (elem1.getText().trim().equals("Language")) {
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] : Clicking done on the " + elem1.getText().trim()
											+ " Feature ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		 tablist = tabparser.getElementObj();
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("span", tablist)) {
			try {
				if (elem1.getText() != null && elem1.getText().equals("Related Settings")) {
					elem1.click();
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem1.getText() + " tab", 1,
							"EQ", 1, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		flag = 0;
		 eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem1 = eleparser.getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem1)) {
			if (ele.getAttribute("componentname") != null
					&& ele.getAttribute("componentname").equals("ConfidenceScore")) {
				for (WebElement wb : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (wb.getTagName().equals("input") && wb.getAttribute("name") != null
							&& wb.getAttribute("name").equals("ConfidenceScore") && wb.getAttribute("value").equals("20")
							) {
						flag = 1;
						break outer;
					}
				}
			}

		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The Acceptable Confidence Score setting should accept values between 1-100% only.", 1,
				"EQ", flag, 1);
		
		Browser.getBrowserInstance().delay(8);
		//Put the vlaue greater than 100
//		 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		 tablist = tabparser.getElementObj();
//		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("span", tablist)) {
//			try {
//				if (elem2.getText() != null && elem2.getText().equals("Related Settings")) {
//					elem2.click();
//					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem2.getText() + " tab", 1,
//							"EQ", 1, 1);
//					break;
//				}
//			} catch (Exception e) {
//			}
//		}
		
	 eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		 elem = eleparser.getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (ele.getAttribute("componentname") != null
					&& ele.getAttribute("componentname").equals("ConfidenceScore")) {
				for (WebElement wb : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (wb.getTagName().equals("input") && wb.getAttribute("name") != null
							&& wb.getAttribute("name").equals("ConfidenceScore")
							) {
						wb.clear();
						wb.sendKeys("120");
						break outer;
					}
				}
			}

		}
		 for (WebElement element:ElementParser.accessParser().getListOfElements(
	    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
	    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
	    			element.click();
	    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
	    		}
	    	}
		
		 Browser.getBrowserInstance().delay(3);
		//CLick on save changes
		
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
		wb= elementparser.getElementObj();
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null &&Elem.getAttribute("value").equals("Save Changes")){
				TLM.accessTLM().addReport(" [ REPORT | TP_A_0689 ] : Clicked on save changes button",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem), 1);
			
			}
				    }
		flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("div", popup)){
			if(Elem.getText().contains("Range of valid values is from (0.0) to (100.0).")){
				flag = 1;
					   }
				    }
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0054 ] : User cannot put values greater than 100",1, "EQ",flag , 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0689 ..... ", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0689");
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
	  }
}