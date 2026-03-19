package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0119 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {		
	attributeMap = new HashMap<String, String>();
	attributeMap.put("SCENARIO", "Validate the widget and verify that user can save a multiple languages in program configuration setting."
			+ "Should be able to modify the language given in prog configuration.");
	attributeMap.put("JIRA_ID", "");
	attributeMap.put("PRIORITY", "2");
	attributeMap.put("TESTCASE_ID", "TP_J_0116, TP_J_0119");
	attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0119(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		ArrayList<String> arr = new ArrayList<String>();
		arr.add("English");
		arr.add("German");
		
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Browser.getBrowserInstance().delay(5);
		WebElement node = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(node, "Audio Program Configuration", "DropDown", "Override", "Forward", 1);
		//Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
	
		node = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(node, "Define program configuration", "DropDown", "8", "Forward", 1);
		Browser.getBrowserInstance().delay(5);
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(5);
		WebElement config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(config, "Define new logical program with:", "DropDown", "6", "Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		objBrowser.delay(1);
		selectLanguages("Unspecified",arr);
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(config, "Define new logical program with:", "DropDown", "2", "Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		selectLanguages("Unspecified",arr);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
		Browser.getBrowserInstance().delay(5);
		node = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(node, "Define program configuration", "DropDown", "8", "Forward", 1);
		
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(5);
		 config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(config, "Define new logical program with:", "DropDown", "6", "Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		objBrowser.delay(1);
		selectLanguages("Unspecified",arr);
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(config, "Define new logical program with:", "DropDown", "2", "Forward", 1);
		wb = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0116] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		selectLanguages("Unspecified",arr);
		
//		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']//span[text()='Save']")).click();
		//objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']//div[text()='Save']")).click();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		TLM.accessTLM().addReport("Save button clicked on global settings",1);	
		
		
		
		
		Browser.getBrowserInstance().delay(5);		
		//VERIFICATION OF THE CHANGES IN TP SETTINGS
		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		Browser.getBrowserInstance().delay(5);
		flag =0;
		String content = config.getText();
		System.out.println("Content" + content);
		if(content.contains("English") && content.contains("German"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0119] : VERIFIED CONFIG WITH MULTIPLE LANGUAGE SELECTION IN TP SETTINGS." , 1, "EQ", flag, 1);
		
		arr.add("Dutch");
		Browser.getBrowserInstance().delay(5);
		selectLanguages("English,German",arr);
		arr.clear();
		arr.add("English");
		arr.add("German");
		arr.add("Arabic");
		Browser.getBrowserInstance().delay(5);
		selectLanguages("English,German",arr);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		//VERIFY IN GLOBAL AND SELECT LANGUAGE THERE
		
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
		config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		Browser.getBrowserInstance().delay(5);
		flag =0;
		content = config.getText();
		System.out.println("Content" + content);
		if(content.contains("English") && content.contains("German"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0119] : VERIFIED CONFIG WITH MULTIPLE LANGUAGE SELECTION IN GLOBAL SETTINGS." , 1, "EQ", flag, 1);
		selectLanguages("English,German",arr);
		arr.clear();
		arr.add("English");
		arr.add("German");
		arr.add("Arabic");
		selectLanguages("English,German",arr);
		
//		objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']//span[text()='Save']")).click();
	//	objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']//div[text()='Save']")).click();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		TLM.accessTLM().addReport("Save button clicked on global settings",1);	
		Browser.getBrowserInstance().delay(5);
		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		Browser.getBrowserInstance().delay(5);
		flag =0;
		content = config.getText();
		System.out.println("Content" + content);
		if(content.contains("Arabic"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0119] : VERIFIED CONFIG WITH LANGUAGE MODIFICATION IN TP SETTINGS." , 1, "EQ", flag, 1);
		
		
		//VERIFY IN GLOBAL
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
		Browser.getBrowserInstance().delay(5);
		config = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION").getElementObj();
		
		flag =0;
		content = config.getText();
		System.out.println("Content" + content);
		if(content.contains("Arabic"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0119] : VERIFIED CONFIG WITH LANGUAGE MODIFICATION IN GLOBAL SETTINGS." , 1, "EQ", flag, 1);
		
}
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0119 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0119");
	}
	
	public static void selectLanguages(String initial,ArrayList<String> lang)
	{
		WebElement wb =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[contains(@class,'AudioTrackLayoutGroup')]//div[text()='"+ initial +"']"));
		
		WebUtility.accessWebUtility().clickElement(wb);
		
		//click and verify languages...
		
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
		for(String l : lang)
		{for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
		{
			if(cb.getAttribute("value")!= null && cb.getAttribute("role")!=null)
				if(cb.getAttribute("value").equals(l) && cb.getAttribute("role").equals("checkbox"))	
				{	cb.click();
				break;}
		}
	}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			try{
			if(elem.getText().equals("Save")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
				}
			}catch(Exception e)
			{
				System.out.println("Exception caught"  + e.getMessage());
			}
		}
	}


}