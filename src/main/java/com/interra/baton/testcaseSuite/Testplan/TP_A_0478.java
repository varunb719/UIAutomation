package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0478 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private Archive objArchive = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the following complex restriction can be specified for 'Frame Size' in the DV Format specific Section"
				+ " of a Test Plan:More than 200 bytes,Less than 500 bytes (v >= 890) and (v <= 902) ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0478,TP_A_420");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0478(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0478. ", 1);
          Testplan.accessTestplan().copyTestPlanUsingAPI("DV Test Plan", "TP_A_0478");
		Testplan.accessTestplan().openTestplan("TP_A_0478");
		Testplan.accessTestplan().selectTestplanSection("DV Video");
		HashMap<String,ArrayList<String>> map=new HashMap<String,ArrayList<String>>();
		ArrayList<String>value=new ArrayList<String>();
		value.add("Check");
		map.put("Frame Size",value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		this.objArchive = new Archive("TESTPLAN_RESTRICTION_PANE");
		String xpath = this.objArchive.getXPath();
		WebElement eleadd=objBrowser.getDriverInstance().findElement(By.xpath(xpath+"//span[@class='dijitReset dijitInline dijitIcon plusIcon']"));
		TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleadd) ==1 ? 1:0 ,1);
		TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleadd) ==1 ? 1:0 ,1);
		TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleadd) ==1 ? 1:0 ,1);
		String val[]={"200","500","890","902"};
		//this.objArchive = new Archive("TESTPLAN_RESTRICTION_PANE");
		//xpath = this.objArchive.getXPath();
	/*	for(int ctr=1;ctr<=4;ctr++)
				{
			WebElement ele_input =objBrowser.getDriverInstance().findElement(By.xpath(xpath+"//input[@name='Frame Size']["+ctr+"]"));
			WebUtility.accessWebUtility().setElementText(ele_input, val[ctr-1]);
				}*/
		int ctr=0;
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath(xpath+"//input[@name='Frame Size' and @data-dojo-attach-point='textbox,focusNode']")))
		{	
			int res=WebUtility.accessWebUtility().setElementText(elem, val[ctr]);
		   TLM.accessTLM().addReport("Report|Testcase]: Set value as :"+val[ctr], 1,"EQ",res,1);
		ctr++;
		}
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		 ctr=0;
		for(WebElement element:ElementParser.accessParser().getListOfElements("span",elem))
		{
			//if(element.getAttribute("class") != null && element.getAttribute("class").equals("dijitReset dijitInline dijitSelectLabel dijitValidationTextBoxLabel customFormSelectLabel") 
			if(element.getAttribute("role")!= null && element.getAttribute("role").equals("option"))
			{
				ctr++;
				if(ctr==3 ||  ctr==5)
				{
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(element) ==1 ? 1:0,1);
					WebElement eleinner=ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
					for(WebElement ele: ElementParser.accessParser().getListOfElements("td",eleinner))
					{
						if(ele.getText().trim().equals("less than"))
						{
							TLM.accessTLM().addReport("Report|Testcase]: Changed the criteria setting", 1,"EQ",
									WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1:0,1);
							break;
						}
					}
					if(ctr==5)
						break;
				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		/************************TP_A_0420***/	
		String message=null;
		String bgcolor=null;
	//	try
	//	{
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("TOASTER_FORM");
			WebElement wb=elementparser.getElementObj();
			try{
			for (WebElement ele : wb.findElements(By.tagName("div"))) 
			{
			 bgcolor=ele.getCssValue("background-color");
			 message=	ele.getText().trim();
			 break;
			}
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:"+e.toString(),1);
		}
			TLM.accessTLM().addReport("Report|Testcase]: message validated", 1,"EQ",message.contains("Changes have been saved successfully")?1:0,1); 
                  TLM.accessTLM().addReport("Report|Testcase: Background color validated as green for toaster message", 1 ,"EQ",
                		 bgcolor.equals("rgba(153, 255, 153, 1)") ? 1:0,1);
              /***********************************TP_A_420 ends**********************/    
                  // Validate the changes
                  ctr=0;
                  WebUtility.accessWebUtility().refreshBrowser();
                  Browser.getBrowserInstance().delay(4);
                  Testplan.accessTestplan().selectTestplanSection("DV Video");
                  Testplan.accessTestplan().ClickOnTestPlanCheck("Frame Size");
                  for(WebElement element : objBrowser.getDriverInstance().findElements(By.xpath(xpath+"//input[@name='Frame Size' and @data-dojo-attach-point='textbox,focusNode']")))
          		{	
                	  if(element.getAttribute("value").equals(val[ctr]))
                	  {
                		  TLM.accessTLM().addReport("Report|Testcase]:Value valiated:"+val[ctr], 1);
                		  ctr++;
                	  }
          		}
                  TLM.accessTLM().addReport("Complex restriction saved", 1,"EQ",ctr,4);
			}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0478", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0478");
	}
	
}

