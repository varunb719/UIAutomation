
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0393 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that user is able to set the multiple Severity for clipping in testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0393, TP_A_0394, TP_A_0396");
		attributeMap.put("SVN_REVISION", "78188");
	}

	public TP_A_0393(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0393", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0393");
		Testplan.accessTestplan().openTestplan("TP_A_0393");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Clipping", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);
		/** Click on the plus button in restriction tab **/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("div", tablist)) {
			tab.getTagName();
			System.out.println(tab.getAttribute("title"));
			if (tab.getAttribute("title") != null && tab.getAttribute("title").contains("Add")) {
				// tab.click();
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] :Clicked on plus button inside restriction pane", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(tab), 1);
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] :Clicked again on plus button inside restriction pane", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(tab), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
		tablist = tabparser.getElementObj();
		int flag = 0;
		List<WebElement> childlist = new ArrayList<WebElement>();
		childlist = ElementParser.accessParser().getListOfChildElements(tablist);
		System.out.println(childlist.get(0).getTagName());
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(0), "Report as", "DropDown",
				"Warning", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(0), "Audio Clipping persists",
				"Edit", "200", "Forward", 1);

		System.out.println(childlist.get(1).getTagName());
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(1), "Audio Clipping persists",
				"DropDown", "between", "Forward", 1);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
		tablist = tabparser.getElementObj();
		childlist.clear();
		childlist = ElementParser.accessParser().getListOfChildElements(tablist);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(1), "Audio Clipping persists",
				"Edit", "150", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(1), "Audio Clipping persists",
				"Edit", "250", "Forward", 2);

		System.out.println(childlist.get(2).getTagName());
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(2), "Report as", "DropDown",
				"Fatal", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(2), "Audio Clipping persists",
				"DropDown", "not between", "Forward", 1);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
		tablist = tabparser.getElementObj();
		childlist.clear();
		childlist = ElementParser.accessParser().getListOfChildElements(tablist);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(2), "Audio Clipping persists",
				"Edit", "300", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(childlist.get(2), "Audio Clipping persists",
				"Edit", "350", "Forward", 2);
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			}
		}

		/** Save Changes */
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
			Table objTable = new Table(tab1);
			int Row = objTable.getRowCount();
			for (int i = 0; i < Row; i++) {
				for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
					try {
						if (elem.getText().trim().equals("Clipping")) {
							// elem.click();
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim()
											+ " Feature ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
			}
		}
		// Validation
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_MULTIPLECOMPONENT");
		tablist = tabparser.getElementObj();
		flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)) {

			if ( elem.getAttribute("value") != null && (elem.getAttribute("value").equals("200")|| elem.getAttribute("value").equals("150") || elem.getAttribute("value").equals("250")|| elem.getAttribute("value").equals("300")
					|| elem.getAttribute("value").equals("350"))) {
				flag++;
			} 
		}
		
		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :User Can set multiple severity with different values.", 1, "EQ",
				flag , 5);
		/************************
		      TP_A_0394
		      Check that user is able to delete the multiple Severity for clipping in testplan
		 ************************/
		//Delete the checks added
    	Browser.getBrowserInstance().delay(3);
    	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
   	 tablist = tabparser.getElementObj();
   	for(WebElement tab : ElementParser.accessParser().getListOfElements("img",tablist )){
   		tab.getTagName();
   			System.out.println(tab.getAttribute("src"));
   			if(tab.getAttribute("src")!=null && tab.getAttribute("src").contains("delete.png") ){
   				//tab.click();
   				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :Clicked on delete button ",1,"EQ", WebUtility.accessWebUtility().clickElement(tab), 1);
   				break;
   		}
   	}
   	Browser.getBrowserInstance().delay(3);
   	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
  	 tablist = tabparser.getElementObj();
  	for(WebElement tab : ElementParser.accessParser().getListOfElements("img",tablist )){
  		tab.getTagName();
  			System.out.println(tab.getAttribute("src"));
  			if(tab.getAttribute("src")!=null && tab.getAttribute("src").contains("delete.png") ){
  				//tab.click();
  				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :Clicked on delete button ",1,"EQ", WebUtility.accessWebUtility().clickElement(tab), 1);
  				break;
  		}
  	}
  	for (WebElement element : ElementParser.accessParser().getListOfElements("div",
			ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
		if (null != element.getAttribute("data-dojo-attach-point")
				&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
			element.click();
			this.objBrowser.objTLM
					.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
		}
	}

   	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
   	Browser.getBrowserInstance().delay(3);
   	flag =0;
	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
	 tablist = tabparser.getElementObj();
	for(WebElement tab : ElementParser.accessParser().getListOfElements("img",tablist )){
			if(tab.getAttribute("src")!=null && tab.getAttribute("src").contains("delete.png") ){
				flag=1;
				break;
		}
	}
	this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :All the severity added has been deleted ",1,"EQ", flag==0?1:0, 1);

	/************************
    TP_A_0396
    Check that testplan is not getting saved if user select more than 49 msec 
************************/
	tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
	tablist = tabparser.getElementObj();
	WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Audio Clipping persists",
			"Edit", "49", "Forward", 1);
	flag=0;
	Browser.getBrowserInstance().setAPIStepMark(1);

	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
		this.objBrowser.objTLM.addReport(" [ Report | Testcases0627 ] : Exception : ." + tab1.getText(),1);
		if (tab1.getText().contains("Invalid criteria specified for Clipping > Audio Clipping persists. Error: Minimum allowed duration value is 50 millisecond(s)."))
		{
			flag++;
			break;
		}
	}
	this.objBrowser.objTLM.addReport(
			" [ Report | Testcases0627 ] : Baton Throws Error message if user enters value less than 50 milliseconds.",
			1, "EQ", flag, 1);
	
	SuiteUtility.accessSuiteUtility().closeBatonPopup();
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0393", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		Object object = null;
		Vector para = new Vector();
		para.addElement("TP_A_0393");
		try {
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......", 1, "EQ",
						1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......", 1, "EQ",
						0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}