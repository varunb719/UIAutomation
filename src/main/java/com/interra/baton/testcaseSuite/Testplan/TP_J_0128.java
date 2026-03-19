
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

public class TP_J_0128 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 3 channels is added in Audio Program Configuration.-for ignored program");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0128");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0128(Browser browser) {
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
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0128");
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0128", "Settings", 1);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAudioProgramConfigPop_UP(1);

		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("tr", wb);
		// Click on 3
		outter : for (WebElement elem : list1) {
//			System.out.println(elem.getAttribute("aria-label")); System.out.println(elem.getAttribute("id"));
			if (elem.getAttribute("aria-label").trim().equals("3")) {
				for(WebElement innerelem : ElementParser.accessParser().getListOfElements("td", elem)){
					if(innerelem.getText().trim().equals("3")){
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0128] :Channel with " + elem.getAttribute("aria-label")
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(innerelem), 1);
						flag++;
						break outter;
						}
					}
				}
			}			
		//Click on plus button
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "2", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
			if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("btnChannelMap") && elem.getText().equals("L,R")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0128] :Click on channel map" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");	
		//Ch1,Ch2
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
			if(elem.getAttribute("type")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("Lt,Rt")){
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
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define new logical program with:", "DropDown", "1", "Forward", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		DropDown = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		wb = DropDown.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Program of 1 channels:", "CheckBox", "ON", "Forward", 1);
		
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		
		/** Export Required TestPlan */
		flag=0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement("TP_J_0128");
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
		System.out.println(Report);
		if(Report.contains("[{&quot;count&quot;:3,&quot;programs&quot;:[{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Lt&quot;,&quot;1&quot;:&quot;Rt&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:1,&quot;ig&quot;:true,&quot;languages&quot;:")){
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Verify that support for 3 channels is added in Audio Program Configuration", 1,"EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0128 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0128");
	}
}