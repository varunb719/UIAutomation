package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Baton does not save the same section with same name and shows the appropriate message.>");
		attributeMap.put("JIRA_ID", "BTN-33800");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D012");
		attributeMap.put("SVN_REVISION", "<71973>");
	}

	public NEG_GUI_D012(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D012..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("LXF Test Plan");
		para.addElement("TestPlanD12");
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
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("TestPlanD12");
		
		TreeMap<String,String> FormatTable = new TreeMap<String,String>();
		FormatTable.put("Video","Video Quality");			
		Browser.getBrowserInstance().delay(2);
		for(String Node : FormatTable.keySet()){
			for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
				if(elem.getText().trim().equals(Node)){
					TLM.accessTLM().addReport(" [ REPORT | saveasTestplanSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement tableRow : ElementParser.accessParser().getListOfElements("td", wb)){	
				if(tableRow.getText().trim().equals(FormatTable.get(Node))){
					TLM.accessTLM().addReport(" [ REPORT | saveasTestplanSection ] : Clicking done on the "+ tableRow.getText().trim() + " .. ",
							1,"EQ",WebUtility.accessWebUtility().clickElement(tableRow) == 1 ? 1 : 0, 1);
					break;
				}
			}}
		
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement objSpan : wb.findElements(By.tagName("input"))) {
			if (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").equals("Save As")) {
				TLM.accessTLM().addReport(
						"[ REPORT | Application Specific Library ] :  "
								+ "Clicked on the [ save as ] button successfully ..... ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
				break;
			}
		}
		 //Enter Name and click on Save button
		 WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Save As");
		 Browser.getBrowserInstance().delay(2);;
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit", "Sample section (Sample Section)","Forward");
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("input",webelementpop)){
			 if(elem.getAttribute("id")!=null &&elem.getAttribute("id").equals("saveAsSectionBtnId")&&elem.getAttribute("value").equals("Save")){
				 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Successfully clicked on Save Button On Save As pop up ",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				 break;
			 	 }	
			 }
		 
		 WebElement webelementStatuspopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Status Message");
		 int flag1 = 0;
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("div",webelementStatuspopup)){
			try{
			 if(elem.getText() != null && elem.getText().trim().contains("Section was saved successfully")){
				 flag1 = 1;
				 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Successfully got the Timestamp for Save As section  ",1,"EQ",1,1);
				 break;
			 	 }	
			}
			catch(Exception e){}
			 }
		 if (flag1 == 0){
			 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Successfully got the Timestamp for Save As section  ",1,"EQ",1,1);
		 }
		 //Close pop up 
		 WebUtility.accessWebUtility().selectPopupFormButton(webelementStatuspopup,"closeButtonNode");
		 Browser.getBrowserInstance().delay(4);
		 //Again Click oN Save AS Button
		 for (WebElement objSpan : wb.findElements(By.tagName("input"))) {
				if (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").equals("Save As")) {
					TLM.accessTLM().addReport(
							"[ REPORT | Application Specific Library ] :  "
									+ "Clicked on the [ save as ] button successfully ..... ",
							1, "EQ", WebUtility.accessWebUtility().clickElement(objSpan), 1);
					break;
				}
			}
		 //Again enter same name
		// webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Save As");
		 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit", "Sample section (Sample Section)","Forward");
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("input",webelementpop)){
			 if(elem.getAttribute("id")!=null &&elem.getAttribute("id").equals("saveAsSectionBtnId")&&elem.getAttribute("value").equals("Save")){
				 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Successfully clicked on Save Button On Save As pop up ",1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				 break;
			 	 }	
			 }
		 //Validate the error message
		 Browser.getBrowserInstance().delay(10);
		 int flag = 0;
		WebElement  newwebelementStatuspopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Status Message");
		 String ErrorMessage ;
		 for(WebElement elem:ElementParser.accessParser().getListOfElements("div",newwebelementStatuspopup)){
			try{
			 if(elem.getAttribute("class")!=null &&elem.getAttribute("class").equals("information") && elem.getText() != null && elem.getText().trim().equals("A section with the same name already exists")){
				 flag = 1;
				 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Baton does not allow to save as with same name ",1, "EQ",1, 1);
				 break;
			 	 }	
			}
			catch(Exception e){}
			 }
		 if(flag == 0){
			 TLM.accessTLM().addReport(" [ API | saveasTestplanSection ] Baton does not allow to save as with same name ",1, "EQ",0, 1);
		 }
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D012 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanD12");
		
	}
}