package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0224 {

	public HashMap<String, String> attributeMap = null;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENERIO",
				"Verify that Baton will pop up an error message when we enter wrong restriction in Partial Verification :" +
		        "Verify that Baton will pop up an error message when we enter wrong restriction in Spot Check Analysis. "+
				"Verify that Baton will pop up an error message when we enter wrong restriction in Partial Quality Analysis on specifying Multiple restrictions for different Quality checks" +
		        "Verify that Baton will not pop up any error message when we enter correct restriction in Partial Verification, Spot check analysis and Partial Quality Analysis." +
				"Verify that Baton will pop up an error message when we enter wrong restriction in Partial Verification for an Imported test plan :");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("SVN_REVISION", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_J_224, TP_J_225, TP_J_226, TP_J_227, TP_J_228");
	}

	public TP_J_0224(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}

	/**********************/
	/** Execute Test Case */
	/**********************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_J_224", 1);
		/* Create TestPlan from Scratch */
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,String>();
		 DescriptionValues.put("Name:", "TP_J_0224");
		 WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 Arraylist2.add("Elementary Video Formats");	 
		 Arraylist3.add("Elementary Text Formats");
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Text Formats", Arraylist3);
		 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription,ElementeryFormats, 0);
		 Browser.getBrowserInstance().delay(5);
		/* Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_J_0224");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Color Bar", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
		/** open common setting in TestPlan setting */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(5);
        /* Click on Selective Analysis */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		/** steps for TP_J_224 **/
		/** Click on Partial Verification **/
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Verification"), 1);
		/**Select format from DropDown and Pass value */ 
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:00");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:00");
		/** Click on Save Button */
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/** Store popup Message and Check it */
		WebElement PartialVerificationPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String spotCheckingPopupMessage;
		spotCheckingPopupMessage = PartialVerificationPopup.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_224 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for hh:mm:ss:msec..}",
				1, "EQ",
				(spotCheckingPopupMessage
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& spotCheckingPopupMessage.contains("Error: Input is not valid.")) ? 1 : 0,
								
				1);

		/** Close Popup */
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		/** Check for hh:mm:ss:ff format */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Verification"), 1);
		
		/** Select hh:mm:ss:ff format from drop down and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		/** Store Popup message and check it */
		WebElement PartialVerificationPopupNew = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String spotCheckingPopupMessageNew;
		spotCheckingPopupMessageNew = PartialVerificationPopupNew.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_224 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for hh:mm:ss:ff..}",
				1, "EQ",
				(spotCheckingPopupMessageNew
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& spotCheckingPopupMessageNew.contains("Error: Input is not valid.")) ? 1 : 0,
				1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		/** Steps for TP_J_225 */
		/** Click on Spot Checking */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Spot Checking"), 1);
		/** Click on Set Segment Length */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Set Segment Length"), 1);
		/** Expand all dropDown, Select hh:mm:ss:msec format and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Begin");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Begin", "02:20:09:00");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Middle");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Middle", "03:20:09:00");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End", "10:20:09:00");
		/** Click on SaveChanges */
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		/** Store Popup message and check it */
		WebElement segmentLengthPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String segmentLengthMessage;
		segmentLengthMessage = segmentLengthPopup.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_225 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for Segment Length..}",
				1, "EQ",
				(segmentLengthMessage
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& segmentLengthMessage.contains("Error: Input is not valid.")) ? 1 : 0,
				1);
		/** Close the Popup Window */
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		/** Click on Set Spot Length and Frequency */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Set Spot Length and Frequency"), 1);
		/** Expand all dropDown, Select hh:mm:ss:msec format and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Spot Length");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Spot Length", "01:20:09:00");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Frequency", 1);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Frequency", "10:20:09:00", 1);
		/** Click on SaveChanges */
        TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		/** Store Popup message and check it */
		WebElement spotLengthFreqPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String spotLengthFreqMessage;
		spotLengthFreqMessage = spotLengthFreqPopup.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_225 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for spot Length and Frequency..}",
				1, "EQ",
				(spotLengthFreqMessage
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& spotLengthFreqMessage.contains("Error: Input is not valid.")) ? 1 : 0,
				1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		/** Steps for TP_J_226 */
	
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 5);
		/** Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Color Bars");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/** Store Popup message and check it */
		WebElement partialQualityFreqPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String partialQualityMessage;
		partialQualityMessage = partialQualityFreqPopup.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_226 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for Partial Quality Analysis.}",
				1, "EQ",
				(partialQualityMessage
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& partialQualityMessage.contains("Error: Input is not valid.")) ? 1 : 0,
				1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		/** Select hh:mm:ss:msec format from drop down and pass the value */
	
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "10:20:09:01");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "02:03:04:00");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/** Store Popup message and check it */
		WebElement partialQualityPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String partialQualitymessage;
		partialQualitymessage = partialQualityPopup.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_226 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for Partial Quality Analysis.}",
				1, "EQ",
				(partialQualitymessage
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& partialQualitymessage.contains("Error: Input is not valid.")) ? 1 : 0,
				1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	    
		/** Steps for TP_J_227 */
		/** For Partial Verification */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Verification"), 1);
		/* Select hh:mm:ss:ff format from drop down and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		/** Store Toster message and check it */
		int flag=0;
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TLM.accessTLM().addReport("[Report : TP_J_227] :Changes have been saved successfully for Partial Verification ",1, "EQ",flag ,1);
		
		/** check value for Start and End Time */
		WebElement startTime = SuiteUtility.accessSuiteUtility().getElementAfterText("Start Time", 1);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Partial Verification Start Time ",1, "EQ",startTime.getAttribute("value").equals("02:20:09:000")? 1:0 ,1);	
	
        WebElement endTime = SuiteUtility.accessSuiteUtility().getElementAfterText("End Time", 1);	
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Partial Verification End Time ",1, "EQ",endTime.getAttribute("value").equals("10:03:04:000")? 1:0 ,1);
		
		/** For Spot Checking(Set Segment Length) */
		flag=0;
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Spot Checking"), 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Set Segment Length"), 1);
		/** Select hh:mm:ss:ff format from drop down and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Begin");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Begin", "01:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Middle");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Middle", "10:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End", "11:20:09:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		/** Store Toaster message and check it */
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");	
		TLM.accessTLM().addReport("[Report : TP_J_227] :Changes have been saved successfully for Spot Checking"+ "\'set Segment Length/'",1, "EQ",flag ,1);	
        
		/** check value for Begin,Middle,End Time */
		WebElement BeginTime = SuiteUtility.accessSuiteUtility().getElementAfterText("Begin", 1);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for spot Segment Begin Time ",1, "EQ",BeginTime.getAttribute("value").equals("01:20:09:000")? 1:0 ,1);
		
		WebElement middleTime = SuiteUtility.accessSuiteUtility().getElementAfterText("Middle", 1);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for spot Segment Middle Time ",1, "EQ",middleTime.getAttribute("value").equals("10:20:09:000")? 1:0 ,1);
		
		WebElement EndTime = SuiteUtility.accessSuiteUtility().getElementAfterText("End", 1);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for spot Segment End Time ",1, "EQ",EndTime.getAttribute("value").equals("11:20:09:000")? 1:0 ,1);
		/** for Set Spot Length and Frequency */
		flag=0;
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Set Spot Length and Frequency"), 1);
		/** Expand all dropDown, Select hh:mm:ss:msec format and Pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Spot Length");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Spot Length", "01:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Frequency", 1);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Frequency", "10:20:09:000", 1);
		/** Click on SaveChanges */
        TestplanNew.accessTestplanNew().clickOnSaveChanges();
        
        /** Store Toaster message and check it */
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");	
		TLM.accessTLM().addReport("[Report : TP_J_227] :Changes have been saved successfully for Spot Checking" +"\'Set Spot Lenghth and Frequency\'",1, "EQ",flag ,1);
	
		/** check value for Spot length and frequency */
		WebElement spotLength = SuiteUtility.accessSuiteUtility().getElementAfterText("Spot Length", 1);	
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Spot Length ",1, "EQ",spotLength.getAttribute("value").equals("01:20:09:000")? 1:0 ,1);

		WebElement frequency = SuiteUtility.accessSuiteUtility().getElementAfterText("Frequency", 2);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Frequency ",1, "EQ",frequency.getAttribute("value").contains("10:20:09:000")? 1:0 ,1);
		
		/** for Partial Quality Analysis */
		flag=0;
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 5);
		/** Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Color Bars");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:000");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");	
		TLM.accessTLM().addReport("[Report : TP_J_227] :Changes have been saved successfully for Partial quality Analysis ",1, "EQ",flag ,1);
		
		/** check value for Start and End Time */
		WebElement startTimeforPQA = SuiteUtility.accessSuiteUtility().getElementAfterText("Start Time", 1);
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Partial Quality Analysis Start Time ",1, "EQ",startTimeforPQA.getAttribute("value").equals("02:20:09:000")? 1:0 ,1);	
	
        WebElement endTimeforPQA = SuiteUtility.accessSuiteUtility().getElementAfterText("End Time", 1);	
		TLM.accessTLM().addReport("[Report : TP_J_227] :same value have been saved for Partial Quality Analysis End Time ",1, "EQ",endTimeforPQA.getAttribute("value").equals("10:03:04:000")? 1:0 ,1);
		
		/** steps for TP_J_228 **/
		/**Import test plan**/
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		/* Click on Partial Verification */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Verification"), 1);
		/*Select format from DropDown and Pass value */ 
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:00");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:00");
		/* Click on Save Button */
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		/* Store popup Message and Check it */
		WebElement PartialVerification = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		String spotCheckingPopup;
		spotCheckingPopup = PartialVerification.getText();
		
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_228 ] : Correct Message is Displayed: Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.Error: Input is not valid for hh:mm:ss:msec..}",
				1, "EQ",
				(spotCheckingPopup
						.contains("Invalid criteria specified for Settings: Selective Analysis > Selective Analysis.")
						&& spotCheckingPopup.contains("Error: Input is not valid.")) ? 1 : 0,
				1);

		/** Close the Pop up */
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_J_224.", 1);
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0224");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
