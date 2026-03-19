package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0732 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that proper error message is displayed if user creates position slate with an existing slate ID (Audio/Video slate)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0732");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0732(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0732 ", 1);
		// Calling importing and copy testplan Api & Open testplan and go to container settings
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0732");
		Testplan.accessTestplan().openTestplan("TP_A_0732");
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
					} 
					else if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("msec")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 10 in msec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "10")== 1? 1 : 0,1);
						break outer;

					}
				}
		
			}
		}
		
	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		// Validate No error is reported
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : Slate defined successfuly " + confirm, 1, "EQ",
					confirm.contains("Changes have been saved") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Changes have been saved  Reason : " + e.getMessage(), 1,
					"EQ", 0, 1);
		}
		
		// Add a position slate
		
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("select", elem))
		{
			if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("segementSelect"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on slate type dropdown", 1, "EQ",
						             WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1:0, 1);
				Select select = new Select(eleminner);
				try {

					select.selectByValue("position");
					TLM.accessTLM().addReport("Selected value Position of slate ", 1);
				} catch (Exception e) {
					TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
				}
				break;
			}
		}
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getAttribute("class") != null
					&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		//Enter second slate values
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		List<WebElement> list=new ArrayList<WebElement>();
		for(WebElement ele: ElementParser.accessParser().getListOfElements("div", elem))
		{
			if(ele.getAttribute("dojoattachpoint") != null && ele.getAttribute("dojoattachpoint").equals("SlateLayoutItemAddContainer"))
			{
				list.add(ele);
			}
		}
		WebElement ele_slate=list.get(1);
		flag=0;
		for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", ele_slate)) {
			if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
				TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "abc") == 1 ? 1 : 0, 1);
				
				flag++;
			} else
				if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "10") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("mm")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value in min field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "5") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in sec field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "8") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in msec field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "14") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Duration")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in Duration field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "25") == 1 ? 1 : 0, 1);
					flag++;
				}


			if (flag == 6)
				break;
		}
		flag=0;
          Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		try
		{
		WebElement popup= SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elepop: ElementParser.accessParser().getListOfElements("div", popup))
		{
			if(elepop.getText().contains("Error: Slate(s) are not unique."))
			{
				flag=1;
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e.toString(),1);
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error reported and slate not saved",1, "EQ", flag, 1);
		
		
			}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0732", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0732");
	
		}
}		

