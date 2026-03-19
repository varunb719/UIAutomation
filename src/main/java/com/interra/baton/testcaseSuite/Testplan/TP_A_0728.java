package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0728 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to define multiple position slate in SMPTE timecode."
				+ "Verify that user is able to delete created position slates.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0728,TP_A_0734");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0728(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0728 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0728");
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0728");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		loop: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("SlateLayout")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :Clicked to open the dropdown", 1,
//								"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//						break loop;
//					}
//				}
//
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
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
		// Set value as define option
		this.objArchive = new Archive("TESTPLAN_SLATELAYOUT");
		String xpath = this.objArchive.getXPath();
		WebElement eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//select[@name='segementSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) ==1 ? 1 : 0,1);
		Select select = new Select(eleouter);
		try {

			select.selectByValue("position");
			TLM.accessTLM().addReport("Selected value Position of slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
		}
		/***  Click + icon and enter the values  ***/
		
//		List<WebElement> ele = TestplanOR.getListOfElements("ADD_LAYOUT");
//		for(WebElement el1 : ele) {
//			if(el1.isDisplayed())
//				TLM.accessTLM().addReport("Clicking on PLUS Icon", WebUtility.accessWebUtility().clickElement(el1));
//		}
		
		
//		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[@class='addActionButtonSpan']"));
//		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
//		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		TestplanNew.accessTestplanNew().clickOnPlusIcon(2);
		
		eleouter = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		int ctr=0;
		int flag=0;
		String[] values=new String[]{"abc","10","02","05","14","08","slate2","03","08","12","04","09"}; 
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", eleouter)) {
			if (eleminner.getAttribute("dojoattachpoint") != null && eleminner.getAttribute("dojoattachpoint").equals("SlateLayoutItemAddContainer") && eleminner.isDisplayed())
			{
				flag++;
				TLM.accessTLM().addReport("Entering value for slate"+flag,1);
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name"+values[ctr], 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
						ctr++;
					} else
						if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in field"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("mm")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value in min field"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in sec field"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in msec field"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Duration")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in Duration field"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						}
				}

				if (flag == 2)
					break outer;
			}
		}

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		WebUtility.accessWebUtility().refreshBrowser();
        Browser.getBrowserInstance().delay(5);
		// Validate values saved
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		List<WebElement> list=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='Slate name']"));
		List<WebElement> hour=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='hh']"));
		List<WebElement> minute=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='mm']"));
		List<WebElement> second=  objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='ss']"));
		List<WebElement> ms= objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='msec']"));
		List<WebElement> duration= objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='Duration']"));
		for( WebElement element:list)
			TLM.accessTLM().addReport("Report|Testcase]:Name validated as:"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("abc") || element.getAttribute("value").equals("slate2") ? 1 : 0, 1);
		for( WebElement element:hour)
			TLM.accessTLM().addReport("Report|Testcase] Hour validated for start time as :"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("10")  || element.getAttribute("value").equals("03")? 1 : 0, 1);

		for( WebElement element:minute)

			TLM.accessTLM().addReport("Report|Testcase]:Minutevalue  validated as :"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("02") || element.getAttribute("value").equals("08") ? 1 : 0, 1);
		for( WebElement element:second)

			TLM.accessTLM().addReport("Report|Testcase]:Second value  validated as: "+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("05") || element.getAttribute("value").equals("12") ? 1 : 0, 1);
		for( WebElement element:ms)
			TLM.accessTLM().addReport("Report|Testcase]:MilliSecond value  validated as: "+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("14") || element.getAttribute("value").equals("04") ? 1 : 0, 1);
		for( WebElement element:duration)

			TLM.accessTLM().addReport("Report|Testcase]:Duration validated as "+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("09") || element.getAttribute("value").equals("08") ? 1 : 0, 1);
		
		// Delete slate2
		List<WebElement>icon= objBrowser.getDriverInstance().findElements(By.xpath(xpath+"//td[@dojoattachpoint='RemoveLayoutControl']"));
		TLM.accessTLM().addReport("Report| Testcase]: Clicked on delete icon for second slate", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(icon.get(1)) ==1 ? 1 : 0,1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		//Validate only one slate is displayed
		list.clear();
		 list=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='Slate name']"));
		 Boolean res= list.size()==1 && list.get(0).getAttribute("value").equals("abc");
	        TLM.accessTLM().addReport("Report|Testcase]: slate1 presence validated",1,"EQ",res.equals(true)? 1:0,1);
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0728.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0728");
	}
}


