package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG2 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	WebDriver driver = null;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
		.put("SCENARIO",
				"Verify that look & fell of PDF settings page is fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG2, POS_GUI_AG3, POS_GUI_AG9");
		attributeMap.put("SVN_REVISION","84604");
	}

	public POS_GUI_AG2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG2, POS_GUI_AG3 ..... ",1);

		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		//WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		//Click on Edit Button
		int flag1 = 0;
		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : EDIT BUTTON IS SHOWING  ",1,
				"EQ", editBtn, 1);
		WebElement CompanyName = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name");
		WebElement FooterText = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text");
		int Logo = SuiteUtility.accessSuiteUtility().getDivTitle("PDF Logo");
		
		if(CompanyName != null && FooterText != null) {
			flag++;
		}		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : The look and feel of PDF report settings is correctly displayed  ",1, "EQ", flag, 1);

	

		
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").clear();
		
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").sendKeys("INTERRA");;
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").sendKeys("NEWTESTFOOTER");
		
		int DiscardBtn = SuiteUtility.accessSuiteUtility().checkButtonText("Discard");
		 int SaveBtn  = SuiteUtility.accessSuiteUtility().checkButtonText("Save");
	   // int SaveBtn = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		if(DiscardBtn != 0 && SaveBtn != 0){
			flag1++;
		}
		
		TLM.accessTLM().addReport("[PDF Settings | Testcase ]  : Discard Button and Save Button Showing", 1,"EQ",flag1,1);
		
		
		flag1 = 0;
	//	int value = WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("save"));
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		String  CompanyName1  = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Company name").getAttribute("value");
		String FooterText1 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Footer text").getAttribute("value");
		
		System.out.println("CompanyNAme  =  " + CompanyName1);
		System.out.println("Footer tect  =  " + FooterText1);
		if(CompanyName1.contains("INTERRA") && FooterText1.contains("NEWTESTFOOTER")){
			flag1++;
		}
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : All the fields in the PDF report settings page are editable ",1, "EQ", flag1, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG2 ..... ",
				1);
		Navigator.navigateTo("Baton System Settings");
		int flag1 = 0;
		//WebElement editBtn = SuiteUtility.accessSuiteUtility().getDivElement("edit");

		int editBtn = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Company name").clear();
		SuiteUtility.accessSuiteUtility().getInputElementAfterText("Footer text").clear();
		// Black theme time changes - not required this validation in vlean state, just need to revert the setting so clearing the status
//		int SaveBtn = SuiteUtility.accessSuiteUtility().checkButtonExist("save");
//		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Clicked on SAVE Button ",1, "EQ", SaveBtn, 1);

		 WebUtility.accessWebUtility().selectFormButton(null, "Save");
	}

}
