package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;

public class TP_A_0622 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that multiple severity option is present for System Item check and user is able to add and delete multiple severity options."
				+ "Verify that multiple severity option is present for Timecode Track (Source Package) check and user is able to add and delete multiple severity options."
				+ "Verify that multiple severity option is present for Timecode Track (Material Package) check and user is able to add and delete multiple severity options.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0622,TP_A_623,TP_A_0624");
		attributeMap.put("SVN_REVISION", "77807");
	}


	public TP_A_0622(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0622... ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "TP_A_0622");
		Testplan.accessTestplan().openTestplan("TP_A_0622");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		try
		{
			this.test_function("System Item");
		}
		catch(Exception exe) {
			TLM.accessTLM().addReport("Report|Testcase]:"+exe.toString(), 1);
		}
		try
		{
			this.test_function("TimeCode Track (Source Package");
		}
		catch(Exception ex) {
			TLM.accessTLM().addReport("Report|Testcase]:"+ex.toString(), 1);
		}
		try
		{
			this.test_function("TimeCode Track (Material Package)");
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e.toString(), 1);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_622", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0622");
	}

	void  test_function(String section)
	{
		Testplan.accessTestplan().ClickOnTestPlanCheck(section);
		Browser.getBrowserInstance().delay(2);
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		// Add more checks
		for(WebElement ele : ElementParser.accessParser().getListOfElements("div",tablist )){
			if(ele.getAttribute("title")!=null && ele.getAttribute("title").contains("Add") && ele.isDisplayed()) 
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks for feature "+section,1,"EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
				break;
			}
		}
		int flag=0;
		// Validate new sections are added on clicking + icon
		tablist=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("div",tablist))
		{
			if(eleminner.getAttribute("class" ) != null && eleminner.getAttribute("class").equals("multipleSeverityBox") && eleminner.isDisplayed())
			{
				flag++;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: A new section is added on clicking + for feature "+section, 1,"EQ", flag, 2);
		flag=0;
		// Validate second section is deleted on clicking delete icon
//		for(WebElement ele : ElementParser.accessParser().getListOfElements("img",tablist )) 
//		{
//			if(ele.getAttribute("src")!=null && ele.getAttribute("src").contains("testplan/delete.png") && ele.isDisplayed()) 
//			{
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on delete icon",1,"EQ",
//						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
//				break;
//			}
//		}
		for(WebElement ele : ElementParser.accessParser().getListOfElements("div",tablist )) 
		{
			if(ele.getAttribute("title")!=null && ele.getAttribute("title").contains("Delete") && ele.isDisplayed()) 
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on delete icon",1,"EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1: 0,1);
				break;
			}
		}
		tablist=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("div",tablist))
		{
			if(eleminner.getAttribute("class" ) != null && eleminner.getAttribute("class").equals("multipleSeverityBox") && eleminner.isDisplayed())
			{
				flag++;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: A  section is deleted  on clicking  delete icon for feature"+section , 1,"EQ", flag, 1);
	}
}	



