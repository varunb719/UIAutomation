package com.interra.baton.testcaseSuite.Testplan;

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

public class TP_A_0664 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh Baton setup, 4096/3840x2160 resoultion added inside video track properties.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0664");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0664(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0664", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "TP_A_0664");
		Testplan.accessTestplan().openTestplan("TP_A_0664");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
        // Check Stored Wxh and Display WxH properties
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		WebElement el1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Stored WxH");
		SuiteUtility.accessSuiteUtility().setCheckBox(el1, 1);
		Browser.getBrowserInstance().delay(5);
		el1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Display WxH");
		SuiteUtility.accessSuiteUtility().setCheckBox(el1, 1);
//		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Stored WxH", "CheckBox", "ON", "Backward");
//		WebUtility.accessWebUtility().editFormElementForLabel(elem, "Display WxH", "CheckBox", "ON", "Backward");
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		int flag=0,ctr,count=0;
		for(WebElement eleinner : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (eleinner.getText().contains("Stored WxH") || eleinner.getText().contains("Display WxH")) {
				count++;
				//Click to view other options in dropdown
				outer:for(WebElement elem2:ElementParser.accessParser().getListOfElements("div", eleinner)){
					if ( elem2.getAttribute("data-dojo-attach-point") !=null && elem2.getAttribute("data-dojo-attach-point").equals("_buttonNode") && elem2.getAttribute("class") != null 
							&& elem2.getAttribute("class") .equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton dijitArrowButtonContainer")){
						TLM.accessTLM().addReport("Report|Testcase]: Viewing other restriction options", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem2) ==1 ? 1:0 ,1);
						elem2.click();
						//Select input Ultra HD 3840 *2160 
						WebElement ele=ElementParser.accessParser().processElementAsForm("CHECK_LIST").getElementObj();
						for(WebElement el:ElementParser.accessParser().getListOfElements("div", ele)){
							if(el.getText().trim().equals("Ultra HD 3840x2160")){
								TLM.accessTLM().addReport("Report|Testcase]: Added restriction "+el.getText() +" for "+eleinner.getText(), 1, "EQ",
										WebUtility.accessWebUtility().clickElement(el) ==1 ? 1:0, 1);
								flag++;
								break outer;
							}
						}
					}
				}
				// Add another resolution
				ctr=0;
				for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", eleinner)){
					if(eleminner.getAttribute("class") != null && eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon") 
							&& eleminner.getAttribute("data-dojo-attach-point") != null && eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")){
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0, 1);
						break;
					}
				}
				loop:for( WebElement element:ElementParser.accessParser().getListOfElements("div", eleinner)){
					if ( element.getAttribute("data-dojo-attach-point") !=null && element.getAttribute("data-dojo-attach-point").equals("_buttonNode") && element.getAttribute("class") != null 
							&& element.getAttribute("class") .equals("dijitReset dijitRight dijitButtonNode dijitArrowButton dijitDownArrowButton dijitArrowButtonContainer")){

						ctr++;
						if(ctr==2){
							TLM.accessTLM().addReport("Report|Testcase]: Viewing other restriction options", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(element) ==1 ? 1:0 ,1);
                          //Select input 4096*2160
							WebElement ele=ElementParser.accessParser().processElementAsForm("CHECK_LIST").getElementObj();
							for(WebElement ele3:ElementParser.accessParser().getListOfElements("div", ele)){
								if(ele3.getText().trim().equals("Native 4K DCI 4096x2160")){

									TLM.accessTLM().addReport("Report|Testcase]: Added restriction "+ele3.getText() +"For" + eleinner.getText(), 1, "EQ",
											WebUtility.accessWebUtility().clickElement(ele3) ==1 ? 1:0, 1);
									flag++;
									break loop;
								}
							}	
						}
					}
				}
				if(count==2)
					break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Both resolutions are added for both properties" , 1, "EQ", flag, 4);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		WebUtility.accessWebUtility().refreshBrowser();
		flag=0;
		ctr = 0;
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		/*** Validate it is added"**/
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (elem2.getText().contains("Stored WxH") || elem2.getText().contains("Display WxH"))  {
				ctr++;
				outer:	for(WebElement el:ElementParser.accessParser().getListOfElements("div", elem2))
				{
					if(el.getAttribute("class") !=null && el.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer"))
					{
						for(WebElement elinner:ElementParser.accessParser().getListOfElements("input", el))
						{
							if( elinner.getAttribute("role") !=null && elinner.getAttribute("role").equals("textbox") &&  elinner.getAttribute("value") !=null &&
									elinner.getAttribute("value").equals("3840x2160") || elinner.getAttribute("value").equals("4096x2160") )
							{
								flag++;
								TLM.accessTLM().addReport("Report|Testcase]: Value "+elinner.getAttribute("value")+"found for"+elem2.getText() , 1, "EQ", 1, 1);
								if(flag==2 || flag==4)
									break outer;
							}
						}
					}
				}
			}

			if(ctr==2)
				break;
		}				
		TLM.accessTLM().addReport("Report|Testcase]: Both resolutions saved for both properties", 1, "EQ", flag, 4);

	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0664.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0664");
	}

}
			
		
