package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class TP_A_0579 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to save the multiple criteria with 'Audio Type in Audio quality and Audio description");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0579");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0579(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0579.", 1);
		/** Copy TestPlan */
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0579");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_A_0579");
		Testplan.accessTestplan().selectTestplanSection("Audio Description");
		/***    create criteria.   ***/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		data.put("Match", "all");
		data.put("Audio Type", "Music and Effects");
		Testplan.accessTestplan().createNewCriteria("Audio Description", data);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		// Add another criteria
		add("Interra1","Effects");
		int flag = 0;
		/***   Validate multiple criterias saved in Audio description  ***/
		WebElement wbinner=	ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_MAPLIST").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("tr", wbinner))
		{
			if(elem.getAttribute("criterianame").equals("Criteria1") || elem.getAttribute("criterianame").equals("Interra1") )
			{
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Criteria found:"+elem.getAttribute("criterianame"),1);
			}
			if(flag==2)
				break;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Multiple criteria are saved",1, "EQ", flag, 2);
		/***    Add criteria to audio quality  ***/
		data.clear();
		data.put("Name", "Interraquality");
		data.put("Match", "all");
		data.put("Audio Type", "Music and Effects");
		Testplan.accessTestplan().createNewCriteria("Audio Quality", data);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		/***   Function to add 1 more criteria  ***/
		add("criteria2","Audio Description");
		/***   Validate both criterias are saved  ***/
		flag=0;
		wbinner=	ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_MAPLIST").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("tr", wbinner))
		{
			if(elem.getAttribute("criterianame").equals("Interraquality") || elem.getAttribute("criterianame").equals("criteria2") )
			{
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Criteria found:"+elem.getAttribute("criterianame"),1);
			}
			if(flag==2)
				break;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Multiple criteria are saved",1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0579.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0579");
	}

	void add(String name,String audio_type)
	{
		/***   Create second criteria   ***/
		WebElement wbj=ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", wbj)){

			if(elem.getAttribute("type").equals("button") &&  elem.getAttribute("value") != null && elem.getAttribute("value").equals("Create New Criteria")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Create New Criteria..",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement elem = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Name *", "Edit",name , "Forward");
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Audio Type", "MultipleCombo", audio_type, "Forward",1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Add");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	}
}