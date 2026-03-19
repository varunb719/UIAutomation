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

public class TP_J_0079 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can specify maximum 3 Not Checking Region");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0079");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_J_0079(Browser browser) {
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

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for TP_J_0079",
				1);
		
		/************* Open TestPlan. *******************/

		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		
		//System.out.println("Opened test plan");
		/*************
		 * TP_J_0079 Verify that user can specify maximum 3 Not Checking Region

		 ******************/
		//Open video and image settings
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video settings");
		//System.out.println("clicked Video and Image Settings");
		
		
		Browser.getBrowserInstance().delay(2);
		//Testplan.accessTestplan().OpenRelatedSettings();
		flag = 0;
		
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement elem = eleparser.getElementObj();
		//clicks on checkbox
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Video Quality", "CheckBox","ON", "Forward", 1);
		
		for(WebElement e : ElementParser.accessParser().getListOfElements("span", elem)){
			System.out.println(e.getAttribute("class"));
		if(e.getAttribute("class")!=null && e.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon") && e.isDisplayed()){
			e.click();
			e.click();
			e.click();

			break;
		}
		}
		
		 eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		 elem = eleparser.getElementObj();
		
		//enter values for first row of region
		
		
		System.out.println("Dropdowns selected. ");
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","0", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","0", "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 4);
		
		Browser.getBrowserInstance().delay(5);	
		//enter values for second row of region
	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","11", "Forward", 5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","11", "Forward", 6);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 7);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 8);
		System.out.println("Values set for the other set of fields.");
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","22", "Forward", 9);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","22", "Forward", 10);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 11);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 12);
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","33", "Forward", 13);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","33", "Forward", 14);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 15);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "Edit","10", "Forward", 16);
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "DropDown","Not-Checking Region", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "DropDown","Not-Checking Region", "Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "DropDown","Not-Checking Region", "Forward", 5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Region", "DropDown","Not-Checking Region", "Forward", 7);
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on save changes button.", 1, "EQ", 1, 1);
		
		//CHECK AND VERIFY THE ERROR MESSAGE
		
		WebElement batonpopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	

		for(WebElement ele : ElementParser.accessParser().getListOfElements("div" , batonpopup)){
				if(ele.getAttribute("class")!=null && ele.getAttribute("data-dojo-attach-point")!= null && ele.getAttribute("data-dojo-attach-point").equals("containerNode")&& ele.getAttribute("class").equals("dijitDialogPaneContent")){
					if(ele.getText().contains("Maximum 3 not-checking regions can be specified"))
					{TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Error message verified.Maximum 3 not-checking regions can be specified", 1, "EQ", 1, 1);
					break;
					}else
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Message couldnt be verified. Actual msg: " + ele.getText() , 1, "EQ", 0, 1);
				}		
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Popup closed. "  , 1, "EQ", SuiteUtility.accessSuiteUtility().closeBatonPopup(), 1);
			

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : No actions to be taken for TP_J_0079 ", 1);
	

	}

	


}
