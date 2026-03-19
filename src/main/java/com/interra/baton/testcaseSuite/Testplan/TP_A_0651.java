package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0651 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that in the testplan Video Description Color Information Color Matrix dropdown restriction 2020 should be changed in the  testplan UI and now displayed new restriction input as 2020(constant) and 2020(Non-constant) in the dropdown."
				+ "Verify that new option is added �Video ATSC A/72�, �Video ATSC A/53�, �Video SCTE 20�, �Container SMPTE 436M�, and �Container SMPTE 291 M� for �Location of CC�.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0651,TP_A_0666");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0651(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0651", 1);
		/******** Open testplan and select section . ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0651");
		Testplan.accessTestplan().openTestplan("TP_A_0651");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		// Select check for Colour information feature
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Color Information", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		// Validate that new restriction inputs are displayed
		WebElement eleminner = null, elem_s = null;
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ele)) {
			if (elem.getText().trim().contains("Color Matrix")) {
				eleminner = elem;
				break;
			}
		}
		ArrayList<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfFollowingSiblingElements(eleminner);
		ele = list.get(0);
		int ctr = 0;
	    for (WebElement elem : ElementParser.accessParser().getListOfElements("select", ele)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Color Matrix")) {
				elem_s = elem;
				break;
			}
		}
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("option", elem_s)) {

			if (eleinner.getText().equals("2020(Non-Constant)")) {
				ctr++;
				TLM.accessTLM().addReport("Report| Testcase]: restriction input 2020(Nonconstant) displayed", 1, "EQ",
						1, 1);
			} else if (eleinner.getText().equals("2020(Constant)")) {
				ctr++;
				TLM.accessTLM().addReport("Report| Testcase]: restriction input 2020(constant) displayed", 1, "EQ", 1,
						1);
			}
			if (ctr == 2)
				break;
		}

		TLM.accessTLM().addReport("Report| Testcase]: Both values are displayed", 1, "EQ", ctr, 2);
		
		/** TP_A_0666 starts**/
		WebUtility.accessWebUtility().refreshBrowser();
		Testplan.accessTestplan().selectTestplanSection("Container Description");

		// Select check for Location of Closed captions feature
//		map.clear();
//		map.put("Location of Closed Captions", value);
//		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
//		  ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
//		loop:for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", ele)) {
//                  if(elem.getText().contains("Location of Closed Captions"))
//                  {
//		                for(WebElement eleinner: ElementParser.accessParser().getListOfElements("table", elem)) {
//                       	if(eleinner.getAttribute("role") != null && eleinner.getAttribute("role").equals("listbox"))
//                  { 
//                	  TLM.accessTLM().addReport("Report|Testcase]: Clicked on Location of closed captions", 1, "EQ", 
//                			  WebUtility.accessWebUtility().clickElement(eleinner) ==1 ? 1: 0,1);
//      				break loop;
//      			}
//      		}
//          }
//		}
//		 ctr = 0;
//		 ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//		 WebElement wb = elementparser1.getElementObj();
//		 System.out.println("negi"+wb.getText());
//		 for (WebElement elem2 : ElementParser.accessParser().getListOfElements("td", wb)) {
//			 if(elem2.getText().trim().equals("Video (ATSC A/72)") || elem2.getText().trim().equals("Video (ATSC A/53)") ||  
//					 elem2.getText().trim().equals("Video (SCTE-20)") || elem2.getText().trim().equals("Container (SMPTE 291M)") 
//					 || elem2.getText().trim().equals("Container (SMPTE 436M)")) 
//			 {
//				 ctr++;
//				 TLM.accessTLM().addReport("Report|Testcase]:Value found:"+elem2.getText(), 1, "EQ", 1, 1);
//			 }
//			 if(ctr==5)
//				 break;
//
//		 }
		
		//new method
		int flag =0;
		TestplanNew.accessTestplanNew().setCheckForFeature("CCLocation");
		Select sel = new Select(TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("CCLocation"));
		String ops = "";
		for(WebElement elem: sel.getOptions())
		{
			ops = ops + elem.getText();
		}
		System.out.println("OPS" + ops);
		if(ops.contains("Video (ATSC A/72)") && ops.contains("Video (ATSC A/53)") && ops.contains("Video (SCTE-20)") && ops.contains("Container (SMPTE 291M)") && 
				ops.contains("Container (SMPTE 436M)") && ops.contains("Video (Divicom 608)"))
			flag =1;
		
		
	TLM.accessTLM().addReport("Report|Testcase]:All Values found in dropdown of field Location of Closed Captions",1,"EQ",flag,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0651", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0651");

	}

}
