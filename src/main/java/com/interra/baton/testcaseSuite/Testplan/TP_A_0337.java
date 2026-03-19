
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

public class TP_A_0337 {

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
				"<Verify that user can add multiple severity in case of pixelation check when the testplan is newly created.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0337");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_A_0337(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0337",1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch0665");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		Browser.getBrowserInstance().delay(5);
		
		Testplan.accessTestplan().openTestplan("TestPlanFromScratch0665");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Pixelation", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);
		/**Click on the plus button in restriction tab**/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
    	for(WebElement tab : ElementParser.accessParser().getListOfElements("div",tablist )){
    		tab.getTagName();
    			System.out.println(tab.getAttribute("src"));
    			if(tab.getAttribute("title")!=null && tab.getAttribute("title").contains("Add") ){
    				//tab.click();
    				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :Clicked on plus button inside restriction pane",1,"EQ", WebUtility.accessWebUtility().clickElement(tab), 1);
    				break;
    		}
    	}
    	Browser.getBrowserInstance().delay(3);
    	 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
    	 tablist = tabparser.getElementObj();
    	 int flag =0;
    	 List<WebElement> childlist = new ArrayList<WebElement>();
    	 childlist=ElementParser.accessParser().getListOfChildElements(tablist);
    	for(WebElement elem : childlist){
    				if( flag == 0 ){
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Report as", "DropDown","Warning" , "Forward", 1);
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Pixelation Level", "Edit","50" , "Forward", 1);
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "persists", "Edit","506" , "Forward", 1);
    					flag = 1;
    				}
    				else{
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Report as", "DropDown","Fatal" , "Forward", 1);
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Pixelation Level", "Edit","70" , "Forward", 1);
    					WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "persists", "Edit","305" , "Forward", 1);
    					break;
    				}
    		}
		
	/** Save Changes */
    	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
    	WebElement fe = featuresparser.getElementObj();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("table",fe )){
    		Table objTable = new Table(tab1);
    		int Row = objTable.getRowCount();
    		for(int i =0; i<Row; i++){
    			for(WebElement elem : objTable.getElementObjListOfCell(i,0) ){
    				try{
    					if(elem.getText().trim().equals("Pixelation")){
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
    	//Validation 
    	 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
    	 tablist = tabparser.getElementObj();
    	 flag = 0;
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tablist)){
    		
    				if(flag==0 && elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
    						&& elem.getAttribute("name").equals("Pixelation Level(0 - 100)") && elem.getAttribute("value").equals("50")){
    					flag++;
    				}
    				else if(flag==1&& elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
    						&& elem.getAttribute("name").equals("Maximum Burst")  && elem.getAttribute("value").equals("506")){
    					flag++;
    					
    				}
    				else if(flag==2&& elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
    						&& elem.getAttribute("name").equals("Pixelation Level(0 - 100)")  && elem.getAttribute("value").equals("70")){
    					flag++;
    					
    				}
    				else if(flag==3&& elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
    						&& elem.getAttribute("name").equals("Maximum Burst")  && elem.getAttribute("value").equals("305")){
    					flag++;
    					break;
    				}
    			}
    	if(flag ==4){
    		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : The value has been changed for the checks",1,"EQ", 1, 1);
    	}
    	else{
    		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : The value has been changed for the checks",1,"EQ", 0, 1);
    	}
    	//Delete the checks added
    	Browser.getBrowserInstance().delay(3);
    	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
   	 tablist = tabparser.getElementObj();
   	for(WebElement tab : ElementParser.accessParser().getListOfElements("img",tablist )){
   		tab.getTagName();
   			System.out.println(tab.getAttribute("src"));
   			if(tab.getAttribute("src")!=null && tab.getAttribute("src").contains("delete.png") ){
   				//tab.click();
   				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :Clicked on delete button inside Pixelation restriction pane",1,"EQ", WebUtility.accessWebUtility().clickElement(tab), 1);
   				break;
   		}
   	}
   	
   	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
   	Browser.getBrowserInstance().delay(3);
   	flag =0;
	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
	 tablist = tabparser.getElementObj();
	for(WebElement tab : ElementParser.accessParser().getListOfElements("img",tablist )){
			if(tab.getAttribute("src")!=null && tab.getAttribute("src").contains("delete.png") ){
				flag=1;
				//tab.click();
				break;
		}
	}
	this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :The new check has been deleted from the Pixelation restriction pane",1,"EQ", flag==0?1:0, 1);
    	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0337", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch0665");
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