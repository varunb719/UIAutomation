package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1156 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that new setting for Freeze frames has been added as Medium sensitivity in Video and Image settings.");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1156");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1156(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1156", 1);
		
		/* Create Testplan */
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,String>();
		 DescriptionValues.put("Name:", "TP_A_1156");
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
		Testplan.accessTestplan().openTestplan("TP_A_1156");
		/* open Video and Image settings */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
		Browser.getBrowserInstance().delay(3);
//		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='Freeze and Duplicate Frames']")));
		WebElement elem = SuiteUtility.accessSuiteUtility().getSpanElementText("Freeze and Duplicate Frames");
			if(elem.isDisplayed()){
				WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(elem);
			}
		Browser.getBrowserInstance().delay(5);
		/* Click on dropdown of Freeze and Duplicate Frames */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Freeze and Duplicate Frames");
		/*Select Override value from dropdown */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Freeze Frames Sensitivity");
		/*Select Override value from dropdown */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Medium");
		/* click on save changes */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		/* Click on video Quality */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/* Enable check of Dropout */
		Testplan.accessTestplan().ClickOnTestPlanCheck("Freeze Frames");
		/* open Related Settings */
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		/* Validation:1 Get test from freeze frame sensitivity for Video quality*/
		WebElement value = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[contains(text(),'Freeze Frames Sensitivity')]//following::span[@role='option'][1]"));
		this.objBrowser.objTLM.addReport(" [Report::Testplan] : Medium sensitivity added in Freeze Frames Sensitivity.", 1,"EQ",(value.getText().toString().contains("Medium"))?1:0,1);
        /* Check for Image Quality */
		Testplan.accessTestplan().selectTestplanSection("Image Quality");
		/* Enable check of Dropout */
		Testplan.accessTestplan().ClickOnTestPlanCheck("Freeze Frames");
		/* open Related Settings */
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		/* Validation:2 Get test from freeze frame sensitivity for Video quality*/
		WebElement valueofimage = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[contains(text(),'Freeze Frames Sensitivity')]//following::span[@role='option'][5]"));
		this.objBrowser.objTLM.addReport(" [Report::Testplan] : Medium sensitivity added in Freeze Frames Sensitivity.", 1,"EQ",(valueofimage.getText().toString().contains("Medium"))?1:0,1);
		
		
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1150.", 1);
		/** Delete testplan.  */
		try
		{
			Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1156");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
