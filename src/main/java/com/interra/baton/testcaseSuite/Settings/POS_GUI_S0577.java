package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0577 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation, in Default Report Template , Content layout should be enabled in pdf/xls only");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0577 , POS_GUI_S576 , POS_GUI_S0578 , POS_GUI_S0579 , POS_GUI_S0580 , POS_GUI_S0586");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0577 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0577 ...", 1);
	
		//Open Report template.
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");

		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
		String array[] = new String[] {"Content Layout" ,"Content Summary", "Timeline" , "Statistics" , "Video Preview" , "Report Rating"};
		
		int flag = 0;
		for (String str : array) {
			outer : for (WebElement elm : ElementParser.accessParser().getListOfElements("div", wb)) {
				if(elm.getText().contains(str)){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)){
						if(null != elem.getAttribute("aria-checked") && elem.getAttribute("aria-checked").contains("true")){
							flag++;
							break outer;
						}
					}
				}
			}
		}
				
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Proper sections successfully found to be displayed and enabled ... ",
				1, "EQ", flag, 6);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0577.", 1);
		
	}
}