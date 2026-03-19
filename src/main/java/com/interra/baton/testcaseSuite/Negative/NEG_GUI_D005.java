package com.interra.baton.testcaseSuite.Negative;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

//TODO:For Mac
public class NEG_GUI_D005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that the application does not allow the user to import a test plan other than *.xml or *.tpml.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D005");
		attributeMap.put("SVN_REVISION", "71737");
	}

	public NEG_GUI_D005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_D005..... ",
				1);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator+"doc"+File.separator+"FTPSetting.txt";
	    
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		  Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
					Elem.sendKeys(FilePath);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		for(WebElement elem :List1){
			if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
                TLM.accessTLM().addReport("Report|Testcase]: Clicking on submit button",1, "EQ", 
                		                   WebUtility.accessWebUtility().clickElement(elem) ==1 ? 1:0, 1);
                break;
			}	
		} 	
			      
		// Validate Toaster Message
		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if (s.equals("Valid extensions are .zip, .xml and .tpml. Please check the extensions")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application gives Toaster Message when User tries to import test plan other than .xml or *.tpml "
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] :Baton application gives Toaster Message when User tries to import test plan other than .xml or *.tpml "
							+ " .. ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_D005 ..... ", 1);
	

	}
}
