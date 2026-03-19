package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_O_0028 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the conformance checks added for RDD 25 compliance can be searched through Quick edit.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0028");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_O_0028 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0028.", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		ArrayList<String> StrList = new ArrayList<String>();
		StrList.add("4603");
		StrList.add("4619");
		StrList.add("4952");
		StrList.add("4988");
		StrList.add("4989");
		StrList.add("5001");
		StrList.add("5002");
		StrList.add("5003");
		StrList.add("5004");
		StrList.add("5005");
		StrList.add("5006");
		StrList.add("5007");
		StrList.add("5008");
		StrList.add("5009");
		
		for(String str : StrList){
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
				if(elem.getText().replace(" ", "").equals("QuickEdit") && elem.isDisplayed()){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on QuickEdit Button.",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			
			WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
			
			//WebElement e = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check ID", 2);
			//e.sendKeys(str);
			//SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("CheckID", str);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
				System.out.println("Element is  =  " +  elem);
				if(elem.getAttribute("type") != null && elem.getAttribute("type").equals("text") 
						){
					if(elem.isDisplayed()) {  
					try{
						elem.sendKeys(str);
						}catch(Exception e){
							e.printStackTrace();
							System.out.println("Exception in typing");
						}
					break;
					}else {
						System.out.println("TEstttttttttttttt else");
					}
				}
			}
			Browser.getBrowserInstance().delay(2);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)){
				if(elem.getText().equals("Next")){   
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Next Button.",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit Conformance Check");
			for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup1)){
				if(elem.getText().contains("MXF")){
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Search pass for : " + str ,1,"EQ",1,1);
					break;
				}else{
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Search pass for : " + str ,1,"EQ",0,1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(2);
			SuiteUtility.accessSuiteUtility().closeBatonPopup();
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0028.", 1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}