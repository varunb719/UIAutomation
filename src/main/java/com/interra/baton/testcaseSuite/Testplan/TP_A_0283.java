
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

public class TP_A_0283 {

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
				"<Verify that new Component Avg GOP Length under GOP Structure Should Also Accept Multiple Values>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0283, TP_A_0280");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_A_0283(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0283,TP_A_0604",1);
		//Copy Test Plan
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Video Test Plan");
		para.addElement("TP_A_0283");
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
			
		Testplan.accessTestplan().openTestplan("TP_A_0283");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> GOP = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option2 = new HashMap<String,String>();	
		
		/** To Check GOP structure during the audio*/
		Option2.put("checkbox", "on");
		Option2.put("more than", "24");
		GOP.put("Average GOP Length", Option2);
					
		data4.put("Check", GOP);
		int flag = 0;
		Testplan.accessTestplan().editRestrictionPane("GOP Structure", data4);
		
		//CLick on save changes button
		
		Browser.getBrowserInstance().delay(8);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
		if(this.VerifyTheValueinAvgGOPLength("24")){
			flag++;
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value for Average GOP Length has been verified : 24 ", 1, "EQ", 1,1);
		}
		
		this.UpdateTheValueinAvgGOPLength("56");
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
		Browser.getBrowserInstance().delay(10);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("data-dojo-attach-point")!=null && elem.getAttribute("data-dojo-attach-point").equals("saveChangesButton")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on saved changes button", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem),1);
				break;
			}
		}
		if(this.VerifyTheValueinAvgGOPLength("56")){
			flag++;
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value for Average GOP Length has been verified as 56", 1, "EQ", 1,1);
		}
		System.out.println(flag);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Multiple Values has been updated", 1, "EQ", flag==2?1:0,1);
		
	}
	
	public void UpdateTheValueinAvgGOPLength(String value) {
		
//		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		//Click on the feature
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		int Row = objTable.getRowCount();
    		for(int i =0; i<Row; i++){
    			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    				try{
    					if(elem.getText().trim().equals("GOP Structure")){
    						//elem.click();
    						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
									+ elem.getText().trim() + " Feature ",1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    						break;
    						}
    					}catch(Exception e){}
    				}
    			}
    	}
		
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("AvgGOPLength")){
				elem.clear();
				elem.sendKeys(value);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value for Average GOP Length has been updated "+ value, 1, "EQ", 1,1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		//Click On Save Changes Button
//		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
//		WebElement sec = sectionparser.getElementObj();
//		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
//		for(WebElement elem : List2){
//			try{
//				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
//					elem.click();
//					break;
//					}
//				}catch(Exception e){}
//			}
		
	}
	public boolean VerifyTheValueinAvgGOPLength(String Value) {
		boolean flag = false;
		
		//TO add Ctrl+F5
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(20);
		
		//adding to navigate
		Testplan.accessTestplan().openTestplan("TP_A_0283");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("GOP Structure");
		//Click on GOP STRUCTURE
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		int Row = objTable.getRowCount();
    		for(int i =0; i<Row; i++){
    			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    				try{
    					if(elem.getText().trim().equals("GOP Structure")){
    						elem.click();
    						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
									+ elem.getText().trim() + " Feature ",1,"EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    						break;
    						}
    					}catch(Exception e){}
    				}
    			}
    	}
    	
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("AvgGOPLength") && elem.getAttribute("value").equals(Value)){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value for Average GOP Lengh has been updated and verified", 1, "EQ", 1,1);
				flag= true;
				break;
			}
		}
		
		
		return flag;
	}
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0283, TP_A_0604 ..... ", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0283");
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