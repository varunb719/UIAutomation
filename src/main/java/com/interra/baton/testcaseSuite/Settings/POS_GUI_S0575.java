package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0575 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation, in Default Report Template , Compact report summary should be enabled in the Report Template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0575, POS_GUI_S0583, POS_GUI_S0584 , POS_GUI_S0585");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0575 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0575 ...", 1);
	
		//Open Report template.
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("input", wb)){
			if(null != elm.getAttribute("value") && null != elm.getAttribute("aria-checked")){
				map.put(elm.getAttribute("value"), elm.getAttribute("aria-checked"));
			}
		}
		
		int flag = 0;
		for(String key : map.keySet()){
			if(key.contains("Summary Page")){
				flag++;
			}
			if(key.contains("Compact Report Summary") && map.get(key).contains("true")){
				flag++;
			}
			if(key.contains("Content Layout")){
				flag++;
			}
			if(key.contains("Comments")){
				flag++;
			}
		}
					
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : All the required section successfully found in correct order ... ",
				1, "EQ", flag, 4);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0575", 1);
		
	}
}