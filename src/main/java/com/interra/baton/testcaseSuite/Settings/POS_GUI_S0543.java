package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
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

public class POS_GUI_S0543 {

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
		attributeMap.put("SCENARIO","Verify that Flashiness Report Button is present in Report/Actions "
				+ "tab in Verification Report and is working properly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0543");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0543 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0543  .",1);
		try{
			Home.accessHome().batonLogout(1);
		}
		catch(Exception e){
			
		}
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		//String XMLTestPlan = "D:\\WorksSpace_7x\\AutomatedBatonSuite\\src\\com\\interra\\baton_automation\\batonDump\\TestPlan\\All_pse";
		String XMLTestPlan = "All_pse.xml";
		
		Testplan.accessTestplan().importTestplan(XMLTestPlan);
		
		/*******************************************************************
		*  Schedule a file.  
		/*******************************************************************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("All_pse");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/StreamsForQualityChecks/External/VideoQualityChecks/Flashiness/Downloaded/london.m2v");	
		/*******************************************************************/
		Object taskID = null;
		try {
			taskID = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				e2.printStackTrace();
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		VerificationReport.accessVerificationReport().openVRInNewWindow("london.m2v");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		int flash_option = 0;
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
				if(elem.getAttribute("title").equals("Other Actions")){
//				if(elem.getAttribute("title").equals("Configure Report Display")){
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					List<WebElement> pt = ElementParser.accessParser().getListOfParentElements(elem);
					for(int i = 0; i < pt.size(); i++)
					{
						if(pt.get(i).getAttribute("style").equals("display: inline-block; padding-left: 5px; padding-right: 5px; margin-top: 5px; background-repeat: no-repeat;"))
						{
							List<WebElement> list_child = ElementParser.accessParser().getListOfChildElements(pt.get(i));
							for(int j  = 0; j < list_child.size(); j++)
							{
								if(list_child.get(j).getText().trim().contains("PSE Video Flash Report"))
								{
									flash_option++;
									this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on PSE Video Flash Report option",1, "EQ", 
											WebUtility.accessWebUtility().clickElement(list_child.get(j)),1);
									break outerloop;
								}
							}
						}
					}
				}
			}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report option is present under dropdown",1, "EQ", 
				flash_option,1);
		
		WebElement pse_popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report Pop Up has appeared successfully",1, "EQ", 
				(pse_popup != null) ? 1:0 ,1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0543.",1);		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_pse", null);
//		
		
	}
}