package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0624 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that  for each  Report Template “Timecode” column has been replaced by the “Start Timecode” column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0624");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0624(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0624 ...",
				1);

		// Open Report template.
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();

		ReportTemplates.accessReportTemplates().clickonSpan("Errors", wb2);

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list = new ArrayList<String>();
		List<String> list1 = new ArrayList<String>();
		
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (elm.getAttribute("class").contains("leftbar")) {
				for(WebElement elem : ElementParser.accessParser().getListOfElements("li", elm)){
					list.add(elem.getText());
				}
			}
		}
		
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (elm.getAttribute("class").contains("rightbar")) {
				for(WebElement elem : ElementParser.accessParser().getListOfElements("li", elm)){
					list1.add(elem.getText());
				}
			}
		}
		
		int flag = 0, flag1 = 0;
		for(String str : list){
			if(str.trim().equals("TimeCode")){
				flag = 1 ;
				break;
			}
		}
		
		for(String str : list1){
			if(str.trim().equals("TimeCode")){
				flag1 = 1;
				break;
			}
		}
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : TimeCode has been successfully replaced by start timecode in report template... ", 1,
				"EQ", (flag == 0 && flag1 == 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0624", 1);

	}
}