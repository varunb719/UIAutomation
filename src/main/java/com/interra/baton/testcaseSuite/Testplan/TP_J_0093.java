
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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0093 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that no value is selected by default in Compliance check for MXF default plan "
				+ "Check that AS-10 Compliance is available in dropdown.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0093, TP_J_0094");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0093(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		int flag = 0;
		int defaultcheckflag = 0;
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0093, TP_J_0094", 1);

		Testplan.accessTestplan().openTestplan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("MXF settings");
	

		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Compliance");
		
		
		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("Compliance")) {
				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (elem.getTagName().equals("span") && elem.getText().equals("Select an Option")) {
						defaultcheckflag = 1;
						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						break outer;
					}
				}
			}
		}

		
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		List<WebElement> list1 = new ArrayList<WebElement>();						
		list1=ElementParser.accessParser().getListOfElements("ALL", DropDown.getElementObj());	
		// Merging 513
		flag = 0;
		for(WebElement elem2 : list1){							
			// step 3 :Select "8" from drop down menu and click on �+� button.
			if(elem2.getText().trim().equals("AS-10 Compliance")){											
					flag =1;
					break;
            	}
		}	
		
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0093] : Verification of existence of AS -10 Compliance." , 1, "EQ", flag, 1);
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0093] : Verification of no value being selected by default. " , 1, "EQ", defaultcheckflag, 1);
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0094, TP_J_0094 ..... ", 1);
	}
}