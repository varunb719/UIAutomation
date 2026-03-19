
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

public class TP_A_0280 {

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
				"<Verify that Avg GOP Length is Also Added in test plan Created From Profile"
				+ "Verify that user can add Eye Ball QC Checks for test plan created from profiled tasks.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0280, TP_K_0019");
		attributeMap.put("SVN_REVISION", "73889");
	}

	public TP_A_0280(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0280, TP_K_0019 ",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/******************** Profile a file ********************/
		Folders.accessFolders().profileTask(Path + "/MXFStreams/2232.mxf", new String[] { "ALL" });
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("2232.mxf");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"TP_A_0280");

		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("TP_A_0280");
		
		/******** TP_A_1152
		 * Verify that user can add Eye Ball QC Checks for test plan created from profiled tasks.  ***********/
		int flag =0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(elem.getText().trim().contains("Eyeball QC")){
    				flag++;
    				break;
    			}
    		}catch(Exception e){}
    	}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can add Eye Ball QC Checks for test plan created from profiled tasks. ", 1, "EQ", flag,1);
		
		
		
		
		Testplan.accessTestplan().selectTestplanSection("Video Description");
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
		 flag = 0;
		 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)){
			if(elem.getText()!=null && elem.getText().equals("Average GOP Length")){
				flag = 1;
				break;
			}
		}
		
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Average GOP Length attribute found", 1, "EQ", flag,1);
			
			/*******************
			 * TP_A_TP_A_842 - NEED TO REMOVE THIS CODE AS IT HAS BEEN GREYED OUT
			 *******************/
//			Testplan.accessTestplan().selectTestplanSection("MXF");
//			 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
//			 fe = featuresparser.getElementObj();
//			for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
//				Table objTable = new Table(tab1);
//				int Row = objTable.getRowCount();
//				for (int i = 0; i < Row; i++) {
//					for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
//						try {
//							if (elem.getText().trim().equals("Identification Set")) {
//								// elem.click();
//								TLM.accessTLM().addReport(
//										" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim()
//												+ " Feature ",
//										1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//								break;
//							}
//						} catch (Exception e) {
//						}
//					}
//				}
//			}
//			flag = 0;
//			Browser.getBrowserInstance().delay(3);
//			List<String> checks = new ArrayList<String>();
//			checks.add("Company Name");
//			checks.add("Modification Date");
//			checks.add("Product Name");
//			checks.add("Product Version");
//			checks.add("Version String");
//			checks.add("Toolkit Version");
//			checks.add("Product UID");
//			checks.add("Platform");
//			
//			/** Click on the plus button in restriction tab **/
//			featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//			fe = featuresparser.getElementObj();
//			for (WebElement tab1 : ElementParser.accessParser().getListOfElements("td", fe)) {
//				System.out.println(tab1.getText());
//				if (checks.contains(tab1.getText().trim())) {
//					this.objBrowser.objTLM.addReport(
//							" [ Report | Testcase1358 ] "+ tab1.getText() +" found in restriction tab",
//							1, "EQ", 1, 1);
//					flag++;
//				}
//			}
//			this.objBrowser.objTLM.addReport(
//					" [ Report | Testcase1358 ] All given checks has been found for MXF>>Identification Set check",
//					1, "EQ", flag, 8);
//			
			
			/*******************
			 * TP_A_TP_A_880 - NEED TO REMOVE THIS CODE AS IT HAS BEEN GREYED OUT
			 *******************/
//			Testplan.accessTestplan().selectTestplanSection("Video Quality");
//			Testplan.accessTestplan().ClickOnTestPlanCheck("High Frequency Noise");
//			
//			flag = 0;
//			 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//			 tablist = tabparser.getElementObj();
//			outer: for (WebElement elem1 : ElementParser.accessParser().getListOfElements("tr", tablist)) {
//					if (flag ==0 && elem1.getText() != null && elem1.getText().contains("High Frequency Noise Level") && elem1.getText().contains("more than")) {
//						for (WebElement child : ElementParser.accessParser().getListOfElements("input", elem1)) {
//							if (child.getAttribute("value") != null && child.getAttribute("value").equals("50")) {
//								flag++;
//								break;
//							}
//						}
//					}
//					if(flag==1 && elem1.getText() != null && elem1.getText().contains("persists") && elem1.getText().contains("more than")&& elem1.getText().contains("msec")) {
//						for (WebElement child : ElementParser.accessParser().getListOfElements("input", elem1)) {
//							if (child.getAttribute("value") != null && child.getAttribute("value").equals("500")) {
//								flag++;
//								break outer;
//							}
//						}
//					} 
//						}
//			TLM.accessTLM().addReport(
//					" [ REPORT | Testcase ] :  VideoQuality->Video NoiseSection-> High Frequency Noise item with check as disabled is added up.",
//					1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0280, TP_K_0019", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0280");
		try{
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
