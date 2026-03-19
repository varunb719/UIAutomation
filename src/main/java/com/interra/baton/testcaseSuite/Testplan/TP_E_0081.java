package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_E_0081 {

	public HashMap<String, String> attributeMap;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that added section criteria in testplan is displayed Template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0081");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public TP_E_0081(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);

	}
	/*** Start here ***/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_E_0081", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_E_0081");
		Testplan.accessTestplan().openTestplan("TP_E_0081");
		/*** create criteria  ***/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "TP_E_0081");
		data.put("Match", "all");
		data.put("Audio Type", "Music and Effects");
		Testplan.accessTestplan().createNewCriteria("Audio Quality", data);
		Browser.getBrowserInstance().delay(10);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAVE_AS_BUTTON"));
		WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",ele)){
			if(elem.getAttribute("name").equals("saveAsSectionNameField")){
				System.out.println(elem.getAttribute("name"));
				elem.sendKeys("TP_E_0081");
				break;
			}
		} 
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
 		/*** Open Audio Quality Section ***/
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Quality");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio Quality");
		//TLM.accessTLM().addReport("[Validation Point] : Created Section is found ",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickOnLink("TP_E_0081"),1);
		TLM.accessTLM().addReport("Deleting Newly Create Section(Section is Created) :",1,"EQ",TestplanNew.accessTestplanNew().clickOnSectionAction("TP_E_0081", "delete"), 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ cleanState ] : Execution initiated for TP_E_0081", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_E_0081");
	}
}




/*** Insert Criteria Name  ***/


//TestplanNew.accessTestplanNew().openSectionTemplate("Audio Quality");
//		TestplanNew.accessTestplanNew().editDescriptionAndMap("Audio Quality");
//		WebElement ele = TestplanOR.getElement("CREATENEWCRITERA");
/*** CLicking on Criteria Button ***/
//		TLM.accessTLM().addReport("Clicking on Criteria Button ",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(ele),1);




//WebElement ele =  SuiteUtility.accessSuiteUtility().getInputElementAfterText("Name *");
//TLM.accessTLM().addReport("Insert Criteria Name as (TP_E_0081) ",1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(ele,"TP_E_0081"), 1);
//ele = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Track Id");
//TLM.accessTLM().addReport("Insert Track ID as (123)",1,"EQ",WebUtilityNew.accessWebUtilityNew().setElementText(ele,"123"), 1);
///*** Clicking on ADD Button To Create Criteria ***/
//TLM.accessTLM().addReport("Clicking on Add Button ",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("ADD_BUTTON")), 1);


