package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0944 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	int Row, Col;
	int chkFlg = 0;
	ArrayList<String> ar = new ArrayList<String>();
	String Component;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that File size check is working fine for criteria v>, v<, between, not between for evey file size");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0944");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0944(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * Reason for Different function  :-  2 reason 
	 * 1.
	 * Container Description and Image Description :- File Size (name and Component is same like FileSize) 
	 * DPX Video :- Not able to click on direct DPX Video, Need to click on Video Quality then DPX Video, FileSize (name and component :- File Size) space includedbetween words
	 * 2.
	 * +, - is not visible for DPX video , so restriction applied on same element and save changes repeatedly for each restriction
	 * +, - is visible for Container and Image Description , use add icon for checking all restriction
	 * Author - Garima
	 ************************/
	public void chkRestrictionForImageAndContainer(String Component){
		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 0);
		WebUtility.accessWebUtility().setElementText(SC1, "4");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-2.",1, "EQ",1,1);	
		
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1(Component);
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");
		WebElement SC2 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 1);
		WebUtility.accessWebUtility().setElementText(SC2, "65");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-3.",1, "EQ",1,1);
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		

		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1(Component);
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC3 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 1);
		WebUtility.accessWebUtility().setElementText(SC3, "6");
		
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 2);
		WebUtility.accessWebUtility().setElementText(SC4, "60");	
		

		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1(Component);
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("not between");
		WebElement SC5 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 1);
		WebUtility.accessWebUtility().setElementText(SC5, "13");
		
		WebElement SC6 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 2);
		WebUtility.accessWebUtility().setElementText(SC6, "17");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}


	}
	
	
	public void chkRestrictionForDPX(String Component) {
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 0);
		WebUtility.accessWebUtility().setElementText(SC1, "2");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-2.",1, "EQ",1,1);	
		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");
		WebElement SC2 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 0);
		WebUtility.accessWebUtility().setElementText(SC2, "65");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-3.",1, "EQ",1,1);
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message1 = null;
		try {
			message1 = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message1.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}

		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC3 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 0);
		WebUtility.accessWebUtility().setElementText(SC3, "6");
		
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 1);
		WebUtility.accessWebUtility().setElementText(SC4, "60");	
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message2 = null;
		try {
			message2 = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message2.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane(Component, 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("not between");
		WebElement SC5 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 0);
		WebUtility.accessWebUtility().setElementText(SC5, "13");
//		
		WebElement SC6 = TestplanNew.accessTestplanNew().getRestrictionElementByName(Component, 1);
		WebUtility.accessWebUtility().setElementText(SC6, "17");
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message3 = null;
		try {
			message3 = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message3.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		
		
	}
	public void checkRestrictionForFileSize(String section){
		
		if(section == "Container Description" || section == "Image Description"){
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Enter Section .",1);					
			TestplanNew.accessTestplanNew().selectTestplanSection(section);
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Enable Check for File Size and Check for FileSize .",1);		
			TestplanNew.accessTestplanNew().setCheckForFeature("FileSize");
			Component = "FileSize";

		}
		else if(section == "DPX Video"){

			TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");			
			TestplanNew.accessTestplanNew().selectTestplanSection("DPX Video");
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Enter Section .",1);		
			TestplanNew.accessTestplanNew().setCheckForFeature("File Size");
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Enable Check for File Size and Check for FileSize .",1);		
			Component = "File Size";
		}
		else{
			
		}
			/*
			 * 
			 */
		if(section == "Image Description" && section == "Container Description"){ 
			chkRestrictionForImageAndContainer(Component);
		}
		else{
			chkRestrictionForDPX(Component);
		}
		
	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0944.",1);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Create Copy Test Plan and open New One .",1);
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("Image_Testplan", "Image_TestplanCOPY", "OK");
		TestplanNew.accessTestplanNew().openTestplan("Image_TestplanCOPY");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Traverse 3 Sections .",1);		
		String[] section = { "DPX Video", "Image Description","Container Description"};
		for(int i=0;i<section.length;i++){
			System.out.println("Section " + i);

			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Start ******************************" ,1);
			
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Section Name ." + section[i],1);
			checkRestrictionForFileSize(section[i]);
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  End ******************************" ,1);
			
		}
				
		
				
		}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0944.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Image_TestplanCOPY");
		
	}
	}


