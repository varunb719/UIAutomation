package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0588 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation, for all templates , Default time code format should be SMPTE format for all default templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0588");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0588 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0588 ...", 1);
	
		//Open Report template.
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		Browser.getBrowserInstance().delay(5);
		
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();
		
		ReportTemplates.accessReportTemplates().clickonSpan("Errors", wb2);
		
		String text = null;
		outer : for(WebElement elm : ElementParser.accessParser().getListOfElements("tr", wb2)){
			if(elm.getText().contains("Time Code Format")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("option", elm)){
					if(null != elem.getAttribute("selected") && elem.getAttribute("selected").contains("true")){
						text = elem.getText();
						break outer;
					}
				}
			}
		}
						
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : By default SMPTE timecode found ... ",
				1, "EQ", (text.contains("SMPTE hh:mm:ss:frame")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0588.", 1);
		
	}
}