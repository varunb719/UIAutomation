package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_I_0036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user should not able to import the more than 1 zip of muliple testplans.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0036");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_I_0036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0036",1);
		
		
				
		
		//for another test case testing
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\TestPlans_ZIP\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/TestPlans_ZIP/";
		}
		//TODO : backend 
		//	ArrayList<String> array
		// All basic testplan.
		String TestplanName = null;
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+"호뮻호뮻호뮻.zip";
			
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			FilePath=FilePath.replace("/","\\");
		}
		
		System.out.println("The Value of path after the Replacing of the Slash "+FilePath);
		
		
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
					Elem.sendKeys(FilePath);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		Boolean result = true;
		for (WebElement Elem :  ElementParser.accessParser().getListOfElements("input", webelementpop)){		
			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
			    result = Elem.isEnabled();
			    System.out.println(Elem.isEnabled());
			    if(result == false)
			    	break;
			}
		}
		
		if(!result)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The disabling of browse button verified.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The disabled browse button couldnt be verified", 1, "EQ", 0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_I_0036 ] : Clean state execution initiated for TP_I_0036. Nothing to do. ",1); 
	
		
	  }
}