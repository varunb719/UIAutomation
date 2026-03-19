package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0445 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Flashiness Report Button is present in Report/Actions tab in Verification Report and is working properly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0445");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0445 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0445  .",1);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}

		
		/** Open Global Test plan. **/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/************************** Change Required checks***********************************/

		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(fe, "PSE Video Flash", "CheckBox", "OFF", "Forward", 1);

		/*******************************************************************************************************/
		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on Save Changes button to save",1, "EQ", 
							WebUtility.accessWebUtility().clickElement(elem),1);
					break;
				}
			}catch(Exception e){}
		} 
		Browser.getBrowserInstance().delay(5);
		boolean tp = Testplan.accessTestplan().isTestplanExists("POS_GUI_S0445_TestPlan");
		if(tp == true)
		{
			ArrayList<String> tp_array = new ArrayList<String>();
			tp_array.add("POS_GUI_S0445_TestPlan");
			Testplan.accessTestplan().deleteTestplan(tp_array, "OK");
			this.objBrowser.objTLM.addReport("POS_GUI_S0445_TestPlan has been deleted successfully which was created previously!!",1);
		}
		else
		{
			this.objBrowser.objTLM.addReport("POS_GUI_S0445_TestPlan does no exists previously!!!",1);
		}

		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "POS_GUI_S0445_TestPlan", "okButton");


		Browser.getBrowserInstance().delay(20);
		/** Open Newly Created Copied Test plan. **/
		Testplan.accessTestplan().openTestplan("POS_GUI_S0445_TestPlan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		fe = featuresparser.getElementObj();

		this.objBrowser.objTLM.addReport(" [ REPORT | TestCases ] : PSE Video Flash in copied test Plan is been disabled too....", 1, "EQ",
				WebUtility.accessWebUtility().editFormElementForLabelForTestplan(fe, "PSE Video Flash", "CheckBox", "OFF", "Forward", 1), 1);

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0445.",1);
		
		boolean tp = Testplan.accessTestplan().isTestplanExists("POS_GUI_S0445_TestPlan");
		if(tp == true)
		{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_S0445_TestPlan", null);
		}
		else
		{
			this.objBrowser.objTLM.addReport("POS_GUI_S0445_TestPlan does no exists!!!",1, "EQ",0,1);
		}
		
	}
}