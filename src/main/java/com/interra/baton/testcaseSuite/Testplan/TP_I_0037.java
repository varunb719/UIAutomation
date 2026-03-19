package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_I_0037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user should not able to import the test plan already imported.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0037");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_I_0037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_I_0037",1);
		
		this.objBrowser.setAPIStepMark(1);
		TestplanNew.accessTestplanNew().importTestplan("TestPlans_ZIP" +File.separator + "AllFormatTestPlan.zip");
		
		
		//arrowNode
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("span", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("arrowNode"))
			{	
			WebUtility.accessWebUtility().clickElement(elem);
			}	
		}
		
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("div", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("containerNode"))
			{	System.out.println(elem.getText());
				if(elem.getText()!= null && elem.getText().trim().contains("A test plan (AllFormatTestPlan) already exists."))
				{
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The error for importing same test plan ZIP verified.", 1, "EQ", 1, 1);
					break;
				}else
				{	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The error for importing same test plan ZIP couldnt be verified. Actual: " + elem.getText(), 1, "EQ", 0, 1);
				}
			}
	
		}
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("span", webelementpop);
		for (WebElement Elem1 :List1){	
			if(null!=Elem1.getAttribute("title")&&Elem1.getAttribute("title").equals("Cancel")){
				System.out.println(Elem1.getText());
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Closing Pop up for Import testplan",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem1) == 1 ? 1 : 0,1);
				break;
			}
		}
		
		//for overriding case
		this.objBrowser.setAPIStepMark(1);
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
			
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/";
		}
		//TODO : backend 
		//	ArrayList<String> array
		// All basic testplan.
		
		String filepath = "TestPlans_ZIP" +File.separator + "AllFormatTestPlan.zip";
		String TestplanName = null;
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+filepath;
		

		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			FilePath=FilePath.replace("/","\\");	
		}
		
		System.out.println("The Value after the Replacing of the Slash "+FilePath);
		
		
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().selectBasicAction("Import");
		Browser.getBrowserInstance().delay(2);
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
				if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").contains("uploadedFiles")){	
					Elem.sendKeys(FilePath);
					Browser.getBrowserInstance().delay(1);
					break;
				}
			}
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(webelementpop, "Overwrite Test Plan(s) with same name.", "CheckBox","ON", "Backward", 1); 	
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for(WebElement elem :List1){
			if(null!=elem.getAttribute("value") && null !=elem.getAttribute("name")&& elem.getAttribute("name").equals("submitBtn") && elem.getAttribute("value").equals("Import")){
				elem.click();
				break;
			}	
		} 	
		
		Browser.getBrowserInstance().delay(4);
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("span", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("arrowNode"))
			{	
			WebUtility.accessWebUtility().clickElement(elem);
			}	
		}
		
		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("div", webelementpop))
		{
			if(elem.getAttribute("data-dojo-attach-point")!= null && elem.getAttribute("data-dojo-attach-point").equals("containerNode"))
			{	System.out.println(elem.getText());
				if(elem.getText()!= null && elem.getText().trim().contains("AllFormatTestPlan has been imported successfully."))
				{
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan succesfully verified after override action.", 1, "EQ", 1, 1);
					break;
				}else
				{	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error for importing same test plan ZIP with override enabled. Actual: " + elem.getText(), 1, "EQ", 0, 1);
				}
			}
	
		}
			
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_I_0037 ] : Clean state execution initiated for TP_I_0037. Nothing to do. ",1); 
	
		
	  }
}