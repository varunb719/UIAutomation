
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

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0137 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 18 channels is added in Audio Program Configuration.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0137");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0137(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// Step 1 :Go to Planner->Test Plans->Global Settings->Verification
		// Settings->Audio Settings.
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0137");
		Testplan.accessTestplan().openTestplan("TP_J_0137");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAudioProgramConfigPop_UP(1);

		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			//System.out.println(elem.getText());
			if (elem.getText().trim().equals("18")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Channel with " + elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}
		//Click on plus button
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "8", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Testplan.accessTestplan().ChangeChannelMapAudioPRGConfig("L,R,C,LFE,SL,SR,BL,BR", "L,R,C,LFE,BL,BR,LC,RC");
		
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "6", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Testplan.accessTestplan().ChangeChannelMapAudioPRGConfig("L,R,C,LFE,SL,SR", "LC,L,C,RC,R,S");
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "2", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Testplan.accessTestplan().ChangeChannelMapAudioPRGConfig("L,R", "Ch1,Ch2");
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "2", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0137] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		Testplan.accessTestplan().ChangeChannelMapAudioPRGConfig("L,R", "Lt,Rt");
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		
		/** Export Required TestPlan */
		flag=0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement("TP_J_0137");
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
		System.out.println(Report);
		if(Report.contains("[{&quot;count&quot;:18,&quot;programs&quot;:[{&quot;size&quot;:8,&quot;ig&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;L&quot;,&quot;1&quot;:&quot;R&quot;,&quot;2&quot;:&quot;C&quot;,&quot;3&quot;:&quot;LFE&quot;,&quot;4&quot;:&quot;BL&quot;,&quot;5&quot;:&quot;BR&quot;,&quot;6&quot;:&quot;LC&quot;,&quot;7&quot;:&quot;RC&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:6,&quot;ig&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;LC&quot;,&quot;1&quot;:&quot;L&quot;,&quot;2&quot;:&quot;C&quot;,&quot;3&quot;:&quot;RC&quot;,&quot;4&quot;:&quot;R&quot;,&quot;5&quot;:&quot;S&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Ch1&quot;,&quot;1&quot;:&quot;Ch2&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Lt&quot;,&quot;1&quot;:&quot;Rt&quot;},&quot;languages&quot;:[]}]}]")){
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Verify that support for 18 channels is added in Audio Program Configuration", 1,"EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0137 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0137");
	}
}