package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0163 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that working of different buttons present in Add track layout wizard."
				+ "Verify that no option to select channel is available for track of 1 channel");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0163, TP_J_0008");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0163(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		//Other buttons have been used and verified in the other test cases i.e. TP_J_0159, TP_J_0160, TP_J_0161, TP_J_162
		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
	
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		
		for (WebElement elem : list1) {
		
			if (elem.getText().trim().equals("8")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Channel with " +elem.getText()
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0159] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		String content ="";
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().equals("AudioTrackLayoutGroup")){
				content = elem.getText();
				break;
			}
		}
		
		System.out.println("Content>" + content);
		
		String co ="Track of 1 channels: Ignored:\nDolby E:\nLanguage: Unspecified";
		
		
		if(content.equals(co))
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0008] : VERIFICATION OF NO OPTION TO SELECT CHANNEL PASSED" , 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0008] : VERIFICATION OF NO OPTION TO SELECT CHANNEL FAILED" , 1, "EQ", 0, 1);
			
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup))
		{
			if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("Cancel"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		
		
	
		content="";
		WebElement element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for"))
			flag =1;
		
		
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0163] : Verification for working of Cancel button. " , 1, "EQ", flag, 0);
	
		//Opening popup to verify the working of the close button on the popup
		
//		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
//		wb = elementparser1.getElementObj();
//		List<WebElement> list = new ArrayList<WebElement>();	
//				list.clear();
//				list = ElementParser.accessParser().getListOfElements("input", wb );
//				for (WebElement elem1 : list) {
//					if (elem1.getAttribute("value")!=null && elem1.getAttribute("value").equals("Add Audio Track Layout")) {
//						TLM.accessTLM().addReport(
//								" [ REPORT | TC_TP_1281] :Click on Audio Track Layout button " + elem1.getText(), 1,
//								"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
//						break;
//					}
//				
//				}
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0163] : Opened the Popup . " , 1, "EQ", 0, 0);
		
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", webelementpop))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").equals("dijitDialogCloseIcon"))
			{	TLM.accessTLM().addReport(" [ REPORT | TP_J_0163] : Closing the popup . " , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}	
		}
		
		objBrowser.delay(3);
		flag =0;
		
		if(!objBrowser.getDriverInstance().findElement(By.xpath("//div[@role='dialog']")).isDisplayed())
			flag=1;
		
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0163] : Verification of working of close button to close the popup . " , 1, "EQ", flag, 1);
		
		element = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", element))
		{	
			if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			{	content = elem.getText();
				break;
			}
		}
		flag =0;
		System.out.println("Content" + content);
		if(content.contains("Layout for"))
			flag =1;
		
		
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0163] : Verification for working of close button to close without changes. " , 1, "EQ", flag, 0);
	}
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0163 ..... ", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	}





}