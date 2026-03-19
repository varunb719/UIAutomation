package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1158 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to Medium sensitivity of Freeze frame from Global testplan settings.");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1158");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1158(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1158", 1);
		Navigator.navigateTo("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInGlobalTestPlanSetting("Video and Image settings");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Freeze and Duplicate Frames']")));
		/* Click on dropdown of Freeze and Duplicate Frames */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Freeze and Duplicate Frames");
		/*Select Override value from dropdown */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Medium");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
		/* Create New Testplan */
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,String>();
		 DescriptionValues.put("Name:", "TP_A_1158");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist1 = new ArrayList<String>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 ArrayList<String> Arraylist4 = new ArrayList<String>();
		 ArrayList<String> Arraylist5 = new ArrayList<String>();
		 Arraylist1.add("Containers");
		 Arraylist2.add("Elementary Video Formats");
		 Arraylist3.add("Elementary Audio Formats");
		 Arraylist4.add("Elementary Image Formats");
		 ElementeryFormats.put("Containers", Arraylist1);
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		 ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		/* Open created Testplan */
		Testplan.accessTestplan().openTestplan("TP_A_1158");
		/* open Video and Image settings */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
		Browser.getBrowserInstance().delay(3);
		/* Click on Freeze and Duplicate */
//		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Freeze and Duplicate Frames']")));
		WebElement elem = SuiteUtility.accessSuiteUtility().getSpanElementText("Freeze and Duplicate Frames");
			if(elem.isDisplayed()){
				WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(elem);
			}
		Browser.getBrowserInstance().delay(3);
		/*Validation: get text from Freeze Frames Sensitivity */
		WebElement mediumvalue = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Freeze Frames Sensitivity']//following::span[@role='option'][1]"));
		String FreezeFramesSensitivityText = mediumvalue.getText();
		this.objBrowser.objTLM.addReport(" [Report::Testplan] :  Medium sensitivity is saved for individual testplan", 1,"EQ",(mediumvalue.getText().toString().contains("Medium"))?1:0,1);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1158.", 1);
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1158");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
