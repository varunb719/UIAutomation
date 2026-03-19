package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0681 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to add and save multiple values for AFD check using + icon.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0681,TP_A_0682,T_A_0683,TP_A_0684");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0681(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0681", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("MP4 Test Plan", "TP_A_0681");
		Testplan.accessTestplan().openTestplan("TP_A_0681");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		// Select check for SeqHdr and SeqExtn feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Omneon", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		int ctr=0,flag=0;
//		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Language", "CheckBox", "OFF", "Backward");
		WebElement el1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Language");
		SuiteUtility.accessSuiteUtility().setCheckBox(el1, 0);
		//Add new restriction
		outter :for (WebElement eleinner : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (eleinner.getText().contains("AFD")) {
				for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", eleinner)){
					if(eleminner.getAttribute("class") != null && eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon") 
							&& eleminner.getAttribute("data-dojo-attach-point") != null && eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")){
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0, 1);
						break;
						}
					}
				for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", eleinner)){
					if ( elem2.getAttribute("data-dojo-attach-point") !=null && elem2.getAttribute("data-dojo-attach-point").equals("_buttonNode") && elem2.getAttribute("class") != null 
							&& elem2.getAttribute("class") .equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton dijitArrowButtonContainer")){
						ctr++;
						if(ctr==2){
							TLM.accessTLM().addReport("Report|Testcase]: Viewing other restriction options", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem2) ==1 ? 1:0 ,1);
							break;
							}
						}
					}
				ctr=0;
				/** TP_A_683**/
				WebElement ele=ElementParser.accessParser().processElementAsForm("CHECK_LIST").getElementObj();
				for(WebElement el:ElementParser.accessParser().getListOfElements("div", ele)){
					if(el.getText().trim().equals("Full")){
						flag=1;
					} else if(el.getText().trim().equals("Pillarbox")){
						TLM.accessTLM().addReport("Report|Testcase]: Added restriction "+el.getText(), 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el) ==1 ? 1:0, 1);
					}
				}
				TLM.accessTLM().addReport("Report|Testcase: Restriction once added is not present in dropdown", 1, "EQ", flag, 0);
				break outter;
				}
			}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(4);
		// Validate settings have been saved
		WebUtility.accessWebUtility().refreshBrowser();
		flag = 0;
     	Testplan.accessTestplan().selectTestplanSection("MP4");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Omneon");
		/*** Validate it is added"**/
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		lable : for (WebElement eleinner : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (eleinner.getText().contains("AFD")) {
				outer:	for(WebElement el:ElementParser.accessParser().getListOfElements("div", eleinner))
				{
					if(el.getAttribute("class") !=null && el.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer"))
					{
						for(WebElement elinner:ElementParser.accessParser().getListOfElements("input", el))
						{
							if(elinner.getAttribute("role").equals("textbox") && elinner.getAttribute("value").equals("pillarbox"))
							{
								flag=1;
								break outer;
							}
						}
					}
				}
			TLM.accessTLM().addReport("Report|Testcase]: Value has been added successfully", 1, "EQ", flag, 1);
			/** TP_A_682**/
			for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", eleinner)){
				if(eleminner.getAttribute("class") != null && eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon") && eleminner.getAttribute("data-dojo-attach-point") != null 
						&& eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")){
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on Remove icon", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0, 1);
					break lable;
					}
				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(4);
		// Validate settings have been saved
		WebUtility.accessWebUtility().refreshBrowser();
		flag = 0;
		Testplan.accessTestplan().selectTestplanSection("MP4");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Omneon");
		/* Validate it is removed*/
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (eleminner.getText().contains("AFD")) {
				outer:	for(WebElement el:ElementParser.accessParser().getListOfElements("div", eleminner))
				{
					if(el.getAttribute("class") !=null && el.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer"))
					{
						for(WebElement elinner:ElementParser.accessParser().getListOfElements("input", el))
						{ 
							if(elinner.getAttribute("role")!=null && elinner.getAttribute("role").equals("textbox") && elinner.getAttribute("value").equals("Full"))
							{
								flag=1;
								break outer;
							}
						}
					}
				}
			TLM.accessTLM().addReport("Report|Testcase]: Value has been deleted" , 1, "EQ", flag, 0);
			}
		}
		/** TP_A_684**/
		for(WebElement element: ElementParser.accessParser().getListOfElements("input", elem)){
			if(element.getAttribute("class") !=null && element.getAttribute("class").equals("dijitReset dijitInputInner") && element.getAttribute("role") != null 
					&& element.getAttribute("role").equals("textbox") && element.isDisplayed()){
				element.click();
				element.clear();
				element.sendKeys("Tower");
				break;
				}
			}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(4);
		// Validate settings have been saved
		WebUtility.accessWebUtility().refreshBrowser();
		flag = 0;
		Testplan.accessTestplan().selectTestplanSection("MP4");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Omneon");
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();		
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (eleminner.getText().contains("AFD")) {
				outer:	for(WebElement el:ElementParser.accessParser().getListOfElements("div", eleminner))
				{
					if(el.getAttribute("class") !=null && el.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer"))
					{
						for(WebElement elinner:ElementParser.accessParser().getListOfElements("input", el))
						{
							if(elinner.getAttribute("role").equals("textbox") && elinner.getAttribute("value").equals("Tower"))
							{
								flag=1;
								break outer;
							}
						}
					}
				}
			TLM.accessTLM().addReport("Report|Testcase]: Value entered is saved successfully" , 1, "EQ", flag, 1);
			}
		}


}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0681.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0681");
	}

}

