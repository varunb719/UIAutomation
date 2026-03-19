package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0578 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;

	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to save the criteria with 'Audio Type in Audio quality and Audio description");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0578");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0578(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0578.", 1);
		/** Copy TestPlan */
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Audio Test Plan", "TP_A_0578");
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("TP_A_0578");
		Testplan.accessTestplan().selectTestplanSection("Audio Description");
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		data.put("Match", "all");
		// create criteria. 
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("Audio Description", data);
		func();

		// Create criteria in audio quality
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("Audio Quality", data);
		func();
	}

	void func()
	{
		this.objArchive = new Archive("TESTPLAN_CRITERIA_SETTING");
		String xpath = this.objArchive.getXPath();
		WebElement eleouter = objBrowser.getDriverInstance().findElement(By.xpath("//select[@name='Audio Type']"));
		Select select=new Select(eleouter);
		try
		{
			select.selectByValue("Effects");
			select.selectByValue("Music and Effects");
			select.selectByValue("Foreign Language");
			select.selectByValue("Audio Description");
		}
		catch(Exception ex) {
			TLM.accessTLM().addReport("Report|Testcase]:"+ex.toString() , 1);
		}
//		objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@name='Audio Channels']")).sendKeys("20");


//		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA_SETTING").getElementObj();

		WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().editFormElementForLabel(ele, "Name *", "Edit", "Criteria1", "Forward");

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Add");
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		Browser.getBrowserInstance().delay(5);
//		ElementParser Buttonparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
//		WebElement Bwb = Buttonparser.getElementObj();
//		for(WebElement element : ElementParser.accessParser().getListOfElements("span", Bwb)){
//			try{
//				if(element.getAttribute("class").equals("dijitReset dijitInline dijitButtonText") && element.getAttribute("class") != null)
//				{
//					if(element.getText().equals("Add")){
//						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on Add..",1,"EQ",
//								WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
//						try{
//							element.click();
//						}catch(Exception e){}
//						break;
//					}
//
//				}
//
//			}catch(Exception e){
//				System.out.println(e.getMessage());
//			}
//
//		}
		// Validate criteria saved successfully
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved successfully") ? 1 : 0, 1);

		} catch (Exception ex) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + ex.toString(), 1, "EQ", 0, 1);

		}
	}




	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0578.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0578");
	}
}
