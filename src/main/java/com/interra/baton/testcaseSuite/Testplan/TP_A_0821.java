package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0821 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Now Only a Single value is allowed in hh mm ss And msec and no error is reported while defining the Slate"
				+ "Verify that Now if only value in one Slot (like only in hh mm ss or msce) is specified then also no error is reported on saving the Slate"
				+ "Verify that Error is reported if Character are Entered in hh mm ss msec widget>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0821, TP_A_0822,TP_A_0823");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0821(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0821 ..... ", 1);
		// Calling importing and copy testplan Api & Open testplan and go to container settings
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0821");
		Testplan.accessTestplan().openTestplan("TP_A_0821");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("SlateLayout")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						elem.click();  
//						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :Clicked to open the dropdown", 1, "EQ",
//								1, 1);
//						break outer;
//					}
//				}
//
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
//
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				flag++;
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on override option", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}
//
//		}
		
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Define Slate Layout");
		
		// Add new slate layout
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getAttribute("class") != null
					&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/*** TP_A_0823**/
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		outer:for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer")
					&& eleminner.isDisplayed()) {
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("Slate name")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input,"abc") ==1 ? 1: 0,1);
						flag++;
						break;
					} 
					else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 03 in field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input,"03") ==1 ? 1: 0,1);
     					flag++;
						break;
					} else if (ele_input.getAttribute("title") != null
 							&& ele_input.getAttribute("title").equals("mm")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 13 in min field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input,"13") ==1 ? 1: 0,1);
						flag++;
						break;
					} else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 1 in sec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input,"01") ==1 ? 1: 0,1);
						flag++;
						break;
						/** TP_A_823**/
					} else if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("msec")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value asd in msec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "asd")== 1? 1 : 0,1);
						break outer;

					}
				}
		
			}
		}
		int ctr=0;
		
		// Click on save changes
		// Validate the error message
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
    	if(elem.getText().contains("Test Plan could not be saved due to following error(s):")){
			ctr = 1;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error reported and value not saved", 1, "EQ", ctr, 1);
		try{
			for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", elem)){
				if(eleminner.getAttribute("data-dojo-attach-point") != null && eleminner.getAttribute("data-dojo-attach-point").equals("closeButtonNode"))
                       {
                   	   TLM.accessTLM().addReport("Report|Testcase]: Clicked on close button", 1, "EQ",
                       WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1: 0, 1);
                   	   break;
                    	}
             }
		}catch(Exception e){
			TLM.accessTLM().addReport("MESS | Testcase] : Exception : " + e.toString(), 1);
		}
		/***TP_A_823 ends**/
		
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		outer2:for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (eleminner.getAttribute("class") != null && eleminner.isDisplayed()
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer"))
			{
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if(ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("msec")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 3 in msec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "3")== 1? 1 : 0,1);
						flag++;
						break outer2;
					}
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Entered values in all fields", 1, "EQ", flag, 5);

			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		// Validate No error is reported
		String confirm = null;
		try {
			
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : Slate defined successfuly ", 1, "EQ",
					 SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved"), 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Changes have been saved  Reason : " + e.getMessage(), 1,
					"EQ", 0, 1);
		}

		/** TP_A_0822 **/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0822");
		Testplan.accessTestplan().openTestplan("TP_A_0822");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Define Slate Layout");
		
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getAttribute("class") != null
					&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer")
					&& eleminner.isDisplayed()) {
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					
					
						if (ele_input.getAttribute("title") != null
								&& ele_input.getAttribute("title").equals("Slate name")) {
							ele_input.click();
							ele_input.sendKeys("Testslate");
							
							TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ", 1, 1);

							break;
						}

					
						if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 6 in msec field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, "6")== 1? 1 : 0,1);
							break outer;

						}
					
				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		confirm = null;
		try {
			
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : Slate defined successfuly ", 1, "EQ",
					 SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved"), 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Changes have been saved  Reason : " + e.getMessage(), 1,
					"EQ", 0, 1);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0821.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0821");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0822");
}
}
