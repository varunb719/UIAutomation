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

public class TP_J_0142 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to set 14 track layout in Audio Track Layout");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0142");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0142(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0142");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0142", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getText().trim().equals("14")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] :Channel with " +elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}
		//Click on plus button
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
//		double click for dropdown
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "6", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("6");
		Browser.getBrowserInstance().delay(3);
		selectLanguage("Swedish");	
		Browser.getBrowserInstance().delay(3);
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2");
		//SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:");
		
		
		Browser.getBrowserInstance().delay(3);
		selectLanguage("Arabic");
		Browser.getBrowserInstance().delay(3);
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2");
		Browser.getBrowserInstance().delay(3);
		selectLanguage("French");
		Browser.getBrowserInstance().delay(3);
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2");
		Browser.getBrowserInstance().delay(3);
		selectLanguage("Italian");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().ChangeChannelMap("L,R", "Lt,Rt");
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1");
		Browser.getBrowserInstance().delay(3);
		selectLanguage("English");
		Browser.getBrowserInstance().delay(3);
			
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical track with:", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1");
		Browser.getBrowserInstance().delay(3);
		selectLanguage("German");
		Browser.getBrowserInstance().delay(3);
	
		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String cont = elem.getText();

		
		
		flag =0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("div", popup))
		{
			if(elem1.getAttribute("class")!=null && elem1.getAttribute("class").equals("btnChannelMap"))
			{cont =elem1.getText();
				if(cont.contains("L,R") || cont.contains("Lt,Rt") || cont.contains("L,R,C,LFE,SL,SR"))
					flag ++;
			}
		}
		

		TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] :Verification of all default channel configuration. ", 1, "EQ", flag, 4);
		
		
		flag =0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("div", popup))
		{
			if(elem1.getAttribute("class")!=null && elem1.getAttribute("class").contains("languageLayout"))
			{cont=elem1.getText();
				if(cont.contains("Swedish") || cont.contains("English") || cont.contains("German")  ||  cont.contains("Italian") || cont.contains("French") || cont.contains("Arabic"))
					flag ++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] :Verification of all languages. ", 1, "EQ", flag, 6);
	
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("input", popup))
		{
			if(elem1.getAttribute("data-dojo-attach-point")!=null && elem1.getAttribute("data-dojo-attach-point").contains("okButton"))
			{	WebUtility.accessWebUtility().clickElement(elem1);
				break;
			}
		}
	
	
		String content ="";
		WebElement element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem1 : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem1.getAttribute("nameofnode")!= null && elem1.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem1.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for 14 tracks : 1-5.1 Mix, 3-Stereo, 2-Mono"))//NEW 	1-5.1 Mix,	2-Mono,	3-Stereo
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0142] : Verified labels added for 14. " , 1, "EQ", flag, 1);
	
	
	}
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0142 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0142");
	}

public static void selectLanguage(String lang)
{
	WebElement wb =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[@class='AudioTrackLayoutGroup']//div[text()='Unspecified']"));
	
	WebUtility.accessWebUtility().clickElement(wb);
	
	//click and verify languages...
	
	wb = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
	
	for(WebElement cb : ElementParser.accessParser().getListOfElements("input", wb))
	{
		if(cb.getAttribute("value")!= null && cb.getAttribute("role")!=null)
			if(cb.getAttribute("value").equals(lang) && cb.getAttribute("role").equals("checkbox"))
				WebUtility.accessWebUtility().clickElement(cb);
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


public static void selectChannel(String channel)
{
	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");	
	//Ch1,Ch2
	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
		if(elem.getAttribute("type")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals(channel)){
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0128] :Click on radio button"+ elem.getAttribute("value")  , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
	//Click on change button
	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
		if(elem.getText().equalsIgnoreCase("change")){
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0128] :Click on change button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			break;
		}
	}
}

}