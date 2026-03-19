package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0805 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify navigation for 3D multiview thumbnails>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0805"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0805 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0805.", 1);
		
		/** Import a testplan **/
		Testplan.accessTestplan().RemoveAndImportTestPlan("VR_A_0796");
//		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
//		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
//		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
//		DescriptionValues.put("Name:", "VR_A_0805");
//		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
//		WorkflowstageAndDescription.put("Description", DescriptionValues);
//		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
//		ArrayList<String> Arraylist1 = new ArrayList<String>();
//		ArrayList<String> Arraylist2 = new ArrayList<String>();
//		Arraylist1.add("Containers");
//		ElementeryFormats.put("Containers", Arraylist1);
//		Arraylist2.add("Elementary Video Formats");
//		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
//		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		Testplan.accessTestplan().openTestplan("VR_A_0796");
//		Testplan.accessTestplan().selectTestplanSection("Video Quality");
//		
//		/*** enabling few checks from video quality like color bar, brightness,black bars etc ****/
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value1 = new ArrayList<String>();
		ArrayList<String> value2 = new ArrayList<String>();
		ArrayList<String> value3 = new ArrayList<String>();
//		value1.add("Check");
//		map.put("Color Bar", value1);
//		
//		value2.add("Check");
//		map.put("Brightness", value2);
//
//		value3.add("Check");
//		map.put("Black Bars", value3);
//		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		
		/****  enable large thumbnails and region marking and 3D view enabled from testplan settings *****/
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Settings");
		WebElement expand = TestplanOR.getDisplayedElement("EXPAND_ALL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on expand all. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(expand), 1);
		
//		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Thumbnails");
//		
//		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Large thumbnails for quality issues");
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box of large thumbnails. ", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(check), 1);
		
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Region Marking");
		
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Mark Regions for quality issues");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box of mark region. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(check), 1);
		
		check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("3D Checks");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box of 3D checks. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(check), 1);
		
		WebElement save = TestplanOR.getDisplayedElement("SAVE_CHANGES_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(save), 1); 
		
		Testplan.accessTestplan().selectTestplanSection("3DVideo Quality");
		
		value1 = new ArrayList<String>();
		value2 = new ArrayList<String>();
		value3 = new ArrayList<String>();
		value1.add("Check");
		map.put("3D View Disparity", value1);
		
		value2.add("Check");
		map.put("Horizontal Flip", value2);

		value3.add("Check");
		map.put("Stereopair Mismatch", value3);
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		
		save = TestplanOR.getDisplayedElement("SAVE_CHANGES_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(save), 1); 
		
		/***** schedule file ******/
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP4Streams/SonyPlaystation/3D Net Sizzle (3D).MP4";
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0796");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/**** move to VR *****/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("3D Net Sizzle (3D).MP4");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		ArrayList<String> list = new ArrayList<>();
		List<WebElement> elem = VerificationReportOR.getListOfElements("ERROR_DESCRIPTION");
		for(WebElement text : elem){
			list.add(text.getText());
		}
		
		List<WebElement> thumbnail = VerificationReportOR.getListOfElements("ERROR_THUMBNAIL");
		for(WebElement click : thumbnail){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on thumbnail. ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(click), 1);
			break;
		}
		
		/**** move next using icon in the pop-up ***/
		/**** Verify navigation for 3D multiview thumbnails ****/
//		WebElement next = VerificationReportOR.getElement("NEXT_ICON");
		WebElement next = SuiteUtility.accessSuiteUtility().getDivElement("nextImg");
		WebElement hover = VerificationReportOR.getElement("TEXT");
		
		Browser.getBrowserInstance().delay(2);
		JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		Browser.getBrowserInstance().delay(3);
		je.executeScript("arguments[0].scrollIntoView();", hover);
		Browser.getBrowserInstance().delay(2);
		
		WebElement left_view = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[@data-dojo-attach-point='leftThumb']"));
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on left view option. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(left_view), 1);
		
		int flag = 0;
		for(String str : list){
			left_view = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//img[@data-dojo-attach-point='leftThumb']"));
			Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
			action.moveToElement(hover).perform();
			Browser.getBrowserInstance().delay(3);
//			if(SuiteUtility.accessSuiteUtility().verifyToolTipText(str.trim().replace("  ", " "))==1 && left_view.getAttribute("style").contains("border")){
				if(SuiteUtility.accessSuiteUtility().verifyToolTipText(str.trim().replace("  ", " "))==1 && left_view.getAttribute("src").contains("thumbnail")){
				flag++;
			}
			if(next.isDisplayed()){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on next thumbnail icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(next), 1);
			}
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In 3D multiview thumbnails, the user can retain the selected choice for multiview option across the navigation.", 1, "EQ",
				flag, list.size());
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0805.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0796");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
