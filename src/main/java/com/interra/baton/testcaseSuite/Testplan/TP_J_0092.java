package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0092 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Save Changes button saves the entire testplan including setting and description page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_J_0092");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_J_0092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_J_0092",1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0092");
		Testplan.accessTestplan().openTestplan("TP_J_0092");
		
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		
		//AUDIO QUALITY LOGS AND CHECKS
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		ArrayList<String> value1 = new ArrayList<String>();
		ArrayList<String> value2 = new ArrayList<String>();
		value.add("Check");
		
		value1.add("Log");
		
		value2.add("Log");
		value2.add("Check");	
	        
		map.put("Average Level",value);
		map.put("Maximum Level",value1);
		map.put("Minimum Level",value2);
		
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		map.clear();
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		
		map.put("Frame-Maximum Light Level", value);
		map.put("Light Level", value1);
		map.put("Frame-Average Light Level", value2);
		
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		
		//setting up the setting values
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		
		Browser.getBrowserInstance().delay(2);
		flag = 0;
		
//		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
//		WebElement wb = elementparser1.getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("Errors")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						elem.click();
//						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
//								1, 1);
//						break outer;
//					}
//				}
//			}
//		}
//		
//		wb = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN").getElementObj();
//		
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				flag++;
//				elem.click();
//				break;
//			}
//		}
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Errors");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		wb = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Maximum Error Reporting", "Edit", "200", "Forward", 1);
		
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Description");
		
		wb = ElementParser.accessParser().processElementAsForm("NORMALTABLE").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("testPlanSummary"))
			{	elem.clear();
				elem.sendKeys("This is test plan summary check. Underwriter");
				elem.click();
				break;
			}
		}
		
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		System.out.println("Switched to frame");
		wb= ElementParser.accessParser().processElementAsForm("BODY_MAIN").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(elem.getAttribute("id")!= null && elem.getAttribute("id").equals("dijitEditorBody"))
			{	elem.clear();
				elem.sendKeys("This is the test plan description. Underwriter");
				elem.click();
				break;
			}
		}

		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
	
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
//		VERIFICATION
		
		
		//String golden = "{Frame-Maximum Light Level={Log=OFF, Check=ON}, Light Level={Log=ON, Check=OFF}, Frame-Average Light Level={Log=ON, Check=ON}}";
		String golden = "{Frame-Average Light Level={Log=ON, Check=ON}, Frame-Maximum Light Level={Log=OFF, Check=ON}, Light Level={Log=ON, Check=OFF}}".trim();
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>> ();
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Frame-Maximum Light Level");
		FeatureList.add("Light Level");		
		FeatureList.add("Frame-Average Light Level");		
		
		Testplan.accessTestplan().openTestplan("TP_J_0092");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		if(mlogschecks.toString().equals(golden))
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF VIDEO QUALITY LOGS AND CHECKS PASSED. " , 1, "EQ", 0, 0);
		else
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF VIDEO QUALITY LOPGS AND CHECKS FAILED ACTUAL: "+mlogschecks , 1, "EQ", 1, 0);
		
		
		//golden = "{Minimum Level={Check=true, Log=true}, Maximum Level={Check=false, Log=true}, Average Level={Check=false, Log=true}}";
		golden ="{Minimum Level={Log=ON, Check=ON}, Average Level={Log=OFF, Check=ON}, Maximum Level={Log=ON, Check=OFF}}";
		mlogschecks.clear();
		FeatureList.clear();
		
		FeatureList.add("Average Level");
		FeatureList.add("Maximum Level");
		FeatureList.add("Minimum Level");
	
		
		Testplan.accessTestplan().openTestplan("TP_J_0092");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		mlogschecks = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		if(mlogschecks.toString().equals(golden))
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF AUDIO QUALITY LOGS AND CHECKS PASSED. " , 1, "EQ", 0, 0);
		else
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF AUDIO QUALITY LOGS AND CHECKS FAILED . ACTUAL: "+mlogschecks , 1, "EQ", 1, 0);
		
		
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
    	
		flag=0;
		String maxerr= "";
		try{
		maxerr = objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//tr[@nameofnode='maxErrorReportingLimit']//input[@data-dojo-attach-point='textbox,focusNode']")).getAttribute("value").trim() ;
		if(maxerr.equals("200"))
			flag=1;
		}
		catch(Exception e){
			flag =2;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF Maximum error reporting to be 200." , 1, "EQ", flag, 1);
		
		
		
		/*
		wb  = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem2 : ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(elem2.getAttribute("nameofnode")!= null && elem2.getAttribute("nameofnode").equals("maxErrorReportingLimit"))
			{	elem2 = elem2.findElement(By.xpath("//input[@data-dojo-attach-point='textbox,focusNode']"));
				if(elem2.getAttribute("value")!= null && elem2.getAttribute("value").equals("200"))
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF MAXIMUM ERROR REPORTING PASSED. " , 1, "EQ", 0, 0);
				else
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF Maximum error reporting FAILED. VALUE "+elem2.getAttribute("value") , 1, "EQ", 1, 0);
				break;
			}
		}
		*/
		

		
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Description");
		
		wb = ElementParser.accessParser().processElementAsForm("NORMALTABLE").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("testPlanSummary"))
			{	
				if(elem.getAttribute("value")!= null && elem.getAttribute("value").equals("This is test plan summary check. Underwriter"))
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF TEST PLAN SUMMARY PASSED. " , 1, "EQ", 0, 0);
				else
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF TEST PLAN SUMMARY FAILED. " , 1, "EQ", 1, 0);
				break;
			}
		}
		
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		System.out.println("Switched to frame");
		wb= ElementParser.accessParser().processElementAsForm("BODY_MAIN").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(elem.getAttribute("id")!= null && elem.getAttribute("id").equals("dijitEditorBody"))
			{	
				if(elem.getText()!= null && elem.getText().equals("This is the test plan description. Underwriter"))
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF TEST PLAN DESCRIPTION PASSED. " , 1, "EQ", 0, 0);
				else
					TLM.accessTLM().addReport(" [ REPORT | TP_J_0092] : VERIFICATION OF TEST PLAN DESCRIPTION FAILED. " , 1, "EQ", 1, 0);
				break;
			}
		}

		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Clean state for TP_J_0092 ", 1);
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0092");

	}

	


}
