package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0399 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is not able to give negative value in restrictions for Credits."
				+ "Verify look and feel of 'Credits'.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0399, TP_A_0400");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0399 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0399.",1);
		int flag=0;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		
		flag = TestplanNew.accessTestplanNew().getLogState("Credit Detection");
		flag = flag + TestplanNew.accessTestplanNew().getCheckState("Credit Detection");
		TLM.accessTLM().addReport("[TESTCASE | TP_A_0400] VERIFICATION OF LOG AND CHECK BEING NOT CHECKED ", 1, "EQ", flag, 0);
		flag =0;
		
		TestplanNew.accessTestplanNew().setCheckForFeature("Credit Detection");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		//check for test case TP_A_0400 
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Top Margin", "20");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Bottom Margin", "20");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Left Margin", "20");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Right Margin", "20");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Acceptable Margin deviation", "10");
		
		flag =0;
		if(TestplanOR.getElement("LOG_TAB").isDisplayed())
			flag =1;
			
		TLM.accessTLM().addReport("[ TESTCASE | TP_A_0400 ] VERIFICATION OF LOG TAB AVAILABILITY ", 1, "EQ", flag, 1);		
		
		
		//verification of checks present
		flag =0;
		for(WebElement rows: TestplanOR.getListOfElements("THIRD_PANE_CHECK_ROW"))
		{	System.out.println(">>>" + rows.getText());
			if(rows.getText().contains("Credits present out of title safe area"))
			{	
				flag++;
			}else if(rows.getText().contains("Credits\n"
					+ "is\n"
					+ "Present"))
			{	
				flag++;
			}
		}
		System.out.println("Flag value is" + flag);
		TLM.accessTLM().addReport("[ TESTCASE | TP_A_0400 ] VERIFICATION OF CHECKS. ", 1, "EQ", flag, 2);
		
		flag =0;
		//setting up values for TP_A_0399
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Top Margin", "-10");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Bottom Margin", "-10");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Left Margin", "-10");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Right Margin", "-10");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Acceptable Margin deviation", "-2");
		
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		
		
		
		String content = popup.getText();
		System.out.println("the content on the popup is :" + content);
		flag =0;
		if(		content.contains("Invalid criteria specified for Credits > Bottom Margin. Error: Bottom Margin must not be less than 0") &&
				content.contains("Invalid criteria specified for Credits > Acceptable Margin deviation. Error: Deviation must not be less than 0") &&
				content.contains("Invalid criteria specified for Credits > Left Margin. Error: Left Margin must not be less than 0") &&
				content.contains("Invalid criteria specified for Credits > Right Margin. Error: Right Margin must not be less than 0") &&
				content.contains("Invalid criteria specified for Credits > Top Margin. Error: Top Margin must not be less than 0")
				)
		{
			flag =1;
		}
		
		
		TLM.accessTLM().addReport("[REPORT | TP_A_0399 ] VERIFICATION OF ERROR MESSAGES FOR THE TEST CASE TP_A_0399 " , 1 , "EQ" , flag,1);
		TLM.accessTLM().addReport("Closing the popup opened in the test case " , 1 , "EQ" , SuiteUtility.accessSuiteUtility().closeBatonPopupNew(),1);
				
		Browser.getBrowserInstance().delay(1);
		//setting up positive values and saving changes for TP_A_0938
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Top Margin", "15");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Bottom Margin", "15");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Left Margin", "15");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Right Margin", "15");
		TestplanNew.accessTestplanNew().setRelatedSettingValue("Acceptable Margin deviation", "3");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		//verification of saved changes
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Credit Detection");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Top Margin", "15");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Bottom Margin", "15");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Left Margin", "15");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Right Margin", "15");
		TestplanNew.accessTestplanNew().verifyRelatedSettingValue("Acceptable Margin deviation", "3");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
