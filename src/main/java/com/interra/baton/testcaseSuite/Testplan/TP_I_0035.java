package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_I_0035 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is not able to import the zip of test cases with more than 100 test cases.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0035");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_I_0035(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0035",1);
		
		
		this.objBrowser.setAPIStepMark(1);
		TestplanNew.accessTestplanNew().importTestplan("TestPlans_ZIP" +File.separator + "101_TestPlans.zip");
	
		
		Browser.getBrowserInstance().delay(20);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		//List of test case imported to verify
		ArrayList<String> messages = new ArrayList<String>();
		messages.add("Maximum 100 Test Plans are allowed in a zip file. 101_TestPlans.zip contains 101 Test Plans.");
		//messages.add("interrad( 1 errors 0 warnings 0 license warnings)");
		
		
		String buffer = "";
		JavascriptExecutor js = (JavascriptExecutor)Browser.getBrowserInstance().getDriverInstance();
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("span", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("arrowNode"))
			{	
				js.executeScript("arguments[0].scrollIntoView();", elem);
				
				Browser.getBrowserInstance().delay(5);
				WebUtility.accessWebUtility().clickElement(elem);
				Browser.getBrowserInstance().delay(3);
				buffer = buffer + SuiteUtility.accessSuiteUtility().getBatonPopup().getText();
				
				WebUtility.accessWebUtility().clickElement(elem);
				
			}	
		}
		

		String popuptext = buffer.trim();
		System.out.println("POPUPTEXT \n"+ popuptext);
		for(String msg : messages)
		{	if(popuptext.contains(msg))
			{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message verified on Baton popup. MSG: " + msg, 1, "EQ", 1, 1);
			}else
			{
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : Message couldnt be verified on Baton popup. MSG: " + msg, 1, "EQ", 0, 1);	
			}
			
		}
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem1 :List1){	
			if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
				System.out.println(Elem1.getText());
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
				break;
			}
		}
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_I_0035 ] : Clean state execution initiated for TP_I_0035. Nothing to do. ",1); 
	
		
	  }
}