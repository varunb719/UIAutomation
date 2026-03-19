package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0867 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that no error will be thrown when value of the Freeze Frame Persists field is entered more than value 2  in any of the lower limit or Upper Limit and the between option is selected.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0867");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0867(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0867", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_0867");
		Testplan.accessTestplan().openTestplan("TP_A_0867");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		// Select check for Freeze frame feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Freeze Frames", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		int ctr=0;
		//Change unit to framees
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleinner: ElementParser.accessParser().getListOfElements("div", ele )){
			if(eleinner.getAttribute("class") !=null && eleinner.getAttribute("class").equals("dijitReset dijitInputField dijitButtonText")){
				ctr++;
				if(ctr==3){
					TLM.accessTLM().addReport("[Report| Testcase]: Clicked on dropdown for unit",1,"EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1:0,1);
					break;
				}
			}
		}
		WebElement eleminner = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement el:ElementParser.accessParser().getListOfElements("td", eleminner)){
			if(el.getText().trim().equals("frame(s)")){
				TLM.accessTLM().addReport("Report | Testcase] : Clicked on frames unit", 1, "EQ",WebUtility.accessWebUtility().clickElement(el) ==1 ? 1:0, 1);
				break;
			}
		}
		// Change to between
		ctr=0;
		ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleinner: ElementParser.accessParser().getListOfElements("div", ele )){
			if(eleinner.getAttribute("class") !=null && eleinner.getAttribute("class").equals("dijitReset dijitInputField dijitButtonText")){
				ctr++;
				if(ctr==2){
					TLM.accessTLM().addReport("[Report| Testcase]: Clicked on dropdown for between option",1,"EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1:0,1);
					break;
				}
			}
		}
		eleminner=ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement el:ElementParser.accessParser().getListOfElements("td", eleminner)){
			if(el.getText().trim().equals("between")){
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on between", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(el) ==1 ? 1:0, 1);
				break;
			}
		}	    
		//Enter values between which are >2
		ctr=0;
		ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", ele)){
			if(elem.getAttribute("class") !=null && elem.getAttribute("class").equals("dijitReset dijitInputInner")){
				ctr++;
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value 3 in  field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(elem, "3")== 1? 1 : 0,1);
				break;
			}
		}
		ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("input", ele)){
			if(elem.getAttribute("class") !=null && elem.getAttribute("class").equals("dijitReset dijitInputInner")){
				ctr++;
			}
			if(ctr==3){
				ctr++;
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value 4 in field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(elem, "4")== 1? 1 : 0,1);
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Set both values", 1,"EQ",ctr,4);
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();  // change 
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(8);
		//Validate values are saved
		WebUtility.accessWebUtility().refreshBrowser();
		ctr = 0;
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Freeze Frames");
		ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		outer : for (WebElement elem2 : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (elem2.getText().contains("Freeze Frame persists"))  {
				for(WebElement el:ElementParser.accessParser().getListOfElements("div", elem2)){
					if(el.getAttribute("class") !=null && el.getAttribute("class").equals("dijit dijitReset dijitInline dijitLeft dijitTextBox dijitValidationTextBox customValidationTextBox")){
						for(WebElement elinner:ElementParser.accessParser().getListOfElements("input", el)){
							if(elinner.getAttribute("type") !=null && elinner.getAttribute("type").equals("text") &&  elinner.getAttribute("value") !=null &&
									(elinner.getAttribute("value").equals("3") || elinner.getAttribute("value").equals("4")) ){
								ctr++;
								TLM.accessTLM().addReport("Report|Testcase]: Value "+elinner.getAttribute("value")+"found"  , 1, "EQ", 1, 1);
								break;
							}
						}
					}
					if(ctr==2)
						break outer;
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Values are saved without any error. Ctr" + ctr, 1, "EQ", ctr, 2);
	}

		/*******************
		 * Clean the State *
		 *******************/
		public final void cleanState() {
			this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0867.",1);
			Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0867");
		}

	}
	
	
