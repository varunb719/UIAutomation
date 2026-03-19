package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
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
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_G_0048 {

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
				"<Verify that Selective Analysis check-box is inactive for Level 1 newly created test plan.>+"
				+ "Verify that in the testplan Data>Subtitle>Subtitle Language new Component “Mismatch in Estimated and Encoded Language detected ” should be added in the  testplan UI.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0048");
		attributeMap.put("SVN_REVISION", "74603");
	}

	public TP_G_0048(Browser browser) {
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
		
		 this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_G_0048", 1);
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		 DescriptionValues.put("Name:", "TestPlanFromScratch1013");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist1 = new ArrayList<String>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 ArrayList<String> Arraylist4 = new ArrayList<String>();
		 ArrayList<String> Arraylist5 = new ArrayList<String>();
		 Arraylist1.add("Containers");
		 Arraylist2.add("Elementary Video Formats");
		 Arraylist3.add("Elementary Audio Formats");
		 Arraylist4.add("Elementary Image Formats");
		 Arraylist5.add("Elementary Text Formats");
		 ElementeryFormats.put("Containers", Arraylist1);
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		 ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		 ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		 Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 1);
		 Browser.getBrowserInstance().delay(5);
		/************* Open TestPlan. *******************/
		String s = null;

		outer :for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable = new Table(tableElem);
			int Row = objTable.getRowCount();
			if (Row > 0) {
				for (int row = 0; row < Row; row++) {
					if (objTable.getCellInstance(row, 1).getText() != null
							&& objTable.getCellInstance(row, 1).getText().trim().equals("TestPlanFromScratch1013")) {
						s = objTable.getCellInstance(row, 4).getText();
						break outer;
					}
				}
			}
		}
		
	        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yy, HH:mm:ss");
	        try
	        {
	            Date date = simpleDateFormat.parse(s);

	            System.out.println("date : "+simpleDateFormat.format(date));
	            this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The date and time is displayed  ", 1,"EQ", 1,1);
	        }
	        catch (ParseException ex)
	        {
	        	 this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The date and time is displayed  ", 1,"EQ", 0,1);
	        }
	        
	        /*******************
	    	 * TP_G_1358*
	    	 *******************/
	        Testplan.accessTestplan().openTestplan("TestPlanFromScratch1013");
	        Testplan.accessTestplan().selectTestplanSection("Subtitle");
	        ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
			WebElement fe = featuresparser.getElementObj();
			for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
				Table objTable = new Table(tab1);
				int Row = objTable.getRowCount();
				for (int i = 0; i < Row; i++) {
					for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
						try {
							if (elem.getText().trim().equals("Subtitle Language")) {
								// elem.click();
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
			flag = 0;
			Browser.getBrowserInstance().delay(3);
			/** Click on the plus button in restriction tab **/
			featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			fe = featuresparser.getElementObj();
			for (WebElement tab : ElementParser.accessParser().getListOfElements("span", fe)) {
				System.out.println(tab.getText());
				if (tab.getText().contains("Mismatch in Estimated and Encoded Language detected")) {
					flag++;
					break;
				}
			}
			this.objBrowser.objTLM.addReport(" [ Report | Testcase1358 ] Mismatch in Estimated and Encoded Language is present after creating test plan from scratch", 1, "EQ",
					flag, 1);
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0048, TP_G_1358, TP_G_1367  ..... ", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch1013");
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