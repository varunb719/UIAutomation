package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0618 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to add restrictions using + icon and the restriction is saved properly."
				+ "Verify that user is able to remove restrictions using - icon and the restriction is saved properly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0618,TP_A_0619");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0618(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0618 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "TP_A_0618");
		Testplan.accessTestplan().openTestplan("TP_A_0618");
		// Enable log and check for chunks feature
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		int flag=0;
		WebElement eleinner=null;
		//		// Check enable feature bit rate
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(tablist, "Bitrate", "CheckBox", "ON", "Forward");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		 for(WebElement element: ElementParser.accessParser().getListOfElements("tr",tablist))
		{
			if(element.getText().contains("Bitrate"))
			{
				flag=1;
				eleinner=element;
                  break;
			}
		}
		if(flag==1)
		TLM.accessTLM().addReport("Report|Testcase]:  Feature Frame layout found", 1, "EQ", flag, 1);
			else{
				TLM.accessTLM().addReport("Report|Testcase]:  Feature Frame layout found", 1, "EQ", flag, 1);
				return;
			}
		
				for(WebElement elem: ElementParser.accessParser().getListOfElements("span", eleinner))
				{
					if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon") )
					{
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon:" , 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break ;
					}
				
			
		}
		 flag=0;
		List<WebElement> list_2 = new ArrayList<WebElement>();
		List<WebElement> value= new ArrayList<WebElement>();
		List<WebElement> list = new ArrayList<WebElement>();
		ArrayList<String> num=new ArrayList<String>();
		num.add("60");
		num.add("30");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem1: ElementParser.accessParser().getListOfElements("tr",tablist))
		{
			if(elem1.getText().contains("Bitrate"))
			{
				list_2 = ElementParser.accessParser().getListOfChildElements(elem1);
			}
		}
		outer1: for (WebElement ele_child : list) {
			if (ele_child.getText().trim().equals("more than")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown:", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_child) == 1 ? 1:0,1);										
				WebElement wb = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
				for(WebElement eleminner:ElementParser.accessParser().getListOfElements("td",wb))
				{						
					if(eleminner.getText().trim().equals("less than"))
					{
						TLM.accessTLM().addReport("Report|Testcase]: Restriction changed to :"+eleminner.getText(), 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1:0,1);
						flag++;
						break outer1 ;
					}
				}
			}
		}

		// Set value in fields 
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem1: ElementParser.accessParser().getListOfElements("tr",tablist))
		{
			if(elem1.getText().contains("Bitrate"))
			{
				for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", elem1))
				{
					if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Bitrate") 
							&& eleminner.getAttribute("class") != null &&  eleminner.getAttribute("class").equals("dijitReset dijitInputInner")
							&& eleminner.getAttribute("data-dojo-attach-point") != null &&eleminner.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")) 
					{
						value.add(eleminner);
					}

				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: A new field is added on clicking + icon",1,"EQ",value.size()==2 ? 1:0,1);
		TLM.accessTLM().addReport("Report|Testcase]: Set value to 60", 1, "EQ", WebUtility.accessWebUtility().setElementText(value.get(0), "60") ==1 ? 1 :0,1);

		TLM.accessTLM().addReport("Report|Testcase]: Set value to 30", 1, "EQ", WebUtility.accessWebUtility().setElementText(value.get(1), "30") ==1 ? 1 :0,1);

		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		String message=null;
		try
		{
			message=SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Change saved successfully", 1, "EQ", message.contains("Changes have been saved successfully") ? 1:0, 1);

		}
		catch(Exception ex) {
			TLM.accessTLM().addReport("Report|Testcase]:" +ex.toString(), 1);
		}

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		list_2.clear();
		// Validate the values 
		WebElement ele=null;
		flag=0;
		try
		{
			loop: for(WebElement element: ElementParser.accessParser().getListOfElements("tr",tablist))
			{
				if(element.getText().contains("Bitrate"))
				{
					ele=element;
					for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", ele))
					{
						if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Bitrate") && eleminner.getAttribute("class") != null
								&& eleminner.getAttribute("class").equals("dijitReset dijitInputInner") && eleminner.getAttribute("value") != null && num.contains(eleminner.getAttribute("value"))) 
						{
							TLM.accessTLM().addReport("Report|Testcase]: Value found:"+eleminner.getAttribute("value"), 1);
							flag++;
							num.remove(eleminner.getAttribute("value"));
						}
						if(flag==2)
							break ;
					}
					for(WebElement elem: ElementParser.accessParser().getListOfElements("span", element))
					{
						if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon") )
						{
							list_2.add(elem);
						}
					}
					break loop;
				}
			}
		}
		catch(Exception e1) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e1.toString(),1);
		}
		TLM.accessTLM().addReport("Report|Testcase]: Both values validated", 1, "EQ", flag, 2);


		TLM.accessTLM().addReport("Report|Testcase]: Clicked on remove icon for second restriction:" , 1, "EQ",
				WebUtility.accessWebUtility().clickElement(list_2.get(1)) == 1 ? 1 : 0, 1);

		// Save and validate second restriction is removed
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
//		message=null;
//		try
//		{
//			message=SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
//			TLM.accessTLM().addReport("Report|Testcase]: Change saved successfully", 1, "EQ", message.contains("Changes have been saved successfully") ? 1:0, 1);
//
//		}
//		catch(Exception ex) {
//			TLM.accessTLM().addReport("Report|Testcase]:" +ex.toString(), 1);
//		}
		value.clear();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		// Validate second restriction is removed
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem1: ElementParser.accessParser().getListOfElements("tr",tablist))
		{
			if(elem1.getText().contains("Bitrate"))
			{
				for(WebElement eleminner: ElementParser.accessParser().getListOfElements("input", elem1))
				{
					if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Bitrate") && eleminner.getAttribute("class") != null
							&& eleminner.getAttribute("class").equals("dijitReset dijitInputInner") && eleminner.getAttribute("data-dojo-attach-point") != null &&eleminner.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")) 
					{
						value.add(eleminner);
					}

				}
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Second restriction deleted successfully" ,1, "EQ",value.size() ==1 
				&& value.get(0).getAttribute("value").equals("60") ?1:0,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_618", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0618");
	}
	
	
}
