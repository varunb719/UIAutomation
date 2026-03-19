package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_E_0088 {
	public HashMap<String, String> attributeMap;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user should be able to select or deselect the target Test plans to which user want to apply the section template Using the icon �Edit Target Test Plans� in the existing section templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_E_0088,TP_E_0089");
		attributeMap.put("SVN_REVISION", "77807");
	}
	public TP_E_0088(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ TP_E_0088 | executeTestcase ] : Execution initiated for TP_E_0088, TP_E_0089", 1);
		/*** Import test plan. ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_E_0088");
		/*** Open Section Page. ***/
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Sections");
		Browser.getBrowserInstance().delay(4);
		
		/*** Select Audio Quality. ***/
		TestplanNew.accessTestplanNew().expandSectionTemplate("Quality");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Quality");
		TestplanNew.accessTestplanNew().clickOnSectionAction("Sample Section", "targettp");
		/*** Select and unselected test plan. ***/
		WebElement popupElem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		ArrayList<String> Str = new ArrayList<String>();
	    Str.add("Data Test Plan");
	    Str.add("Audio Test Plan");
	    Str.add("AllFormatTestPlan");
	    Str.add("ALLFORMATTESTPLAN_NEW");
	    Str.add("Image_Testplan");
	    String Xpath = null;
	    WebElement ele = null;
	    /** Select unchecked Test plans **/
	    for(String itr : Str){
	    	Xpath = "//div[text()='"+itr+"']//preceding::input[1]";
	        ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
	    	if(!ele.isSelected()){
	    		Xpath = "//div[text()='"+itr+"']";
	    		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
	    		TLM.accessTLM().addReport("Selecting TestPlan "+itr, 1, "EQ", WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(ele), 1);
	    	}
	    	else{
	    		TLM.accessTLM().addReport("Test Plan "+itr+" already Selected", 1);
	    	}
	    }
	    /*** Un checking all selected Test plan  ***/
	    for(String itr : Str){
	    	Xpath = "//div[text()='"+itr+"']//preceding::input[1]";
	    	ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
	    	if(ele.isSelected())
	    	{
	    	   TLM.accessTLM().addReport("UnChecking the selected test plan "+itr, 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickUsingJavascript(ele), 1);
	    	}
	    	else{
	    		TLM.accessTLM().addReport("Test Plan "+itr+" already unchecked", 1);
	    	}
	    }
	    /*** Select Created test plan and save to validate first test plan validation point  ***/
	    String TestPlan = "TP_E_0088";
	    Xpath = "//div[text()='"+TestPlan+"']//preceding::input[1]";
	    ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
	    if(ele.isSelected()){
	    	TLM.accessTLM().addReport("[TestPlan is already present ] ", 1);
	    }
	    else{
	    	Xpath = "//div[text()='"+TestPlan+"']";
    		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
    		TLM.accessTLM().addReport("Selecting test plan"+ TestPlan, 1, "EQ", WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(ele), 1);
	    }
	    popupElem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
	    WebUtilityNew.accessWebUtilityNew().selectPopupFormButton(popupElem, "ok");
	    
	    /*** Validation Point 1: Check toaster message. ***/
	    TLM.accessTLM().addReport("[Validation point 1 ]: After clicking on Save Button, Toster Message Have been verified" ,1,"EQ",
	    		SuiteUtility.accessSuiteUtility().verifyToastContent("Target testplans updated successfully.") ,1);
	

	    /** Copy Section To target TestPlan for  validation point 2 **/ 
	    Browser.getBrowserInstance().delay(5);
	    TestplanNew.accessTestplanNew().clickOnSectionAction("Sample Section", "copytp");
	    TLM.accessTLM().addReport("[Report | verifyToastContent API Executed ]: After clicking on Copy Button, Toster Message Have been verified" ,1,"EQ",
	    		SuiteUtility.accessSuiteUtility().verifyToastContent("Section applied successfully to target testplans"),1);
	    /*** Validation Point 2 : (Open TP_E_0088) test plan and check section. ***/
	    TestplanNew.accessTestplanNew().openTestplan("TP_E_0088");
	    TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
	    TLM.accessTLM().addReport("[Report | Validation 2]: Section check is copied  to Target Test Plan & are unchecked as given in section" ,1,"EQ",
	    			(TestplanNew.accessTestplanNew().getCheckState("AverageLevel")+TestplanNew.accessTestplanNew().getLogState("AverageLevel")),0);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Running cleanState ] : Execution initiated for TP_E_0088 && TP_E_0089", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_E_0088");
	}
}