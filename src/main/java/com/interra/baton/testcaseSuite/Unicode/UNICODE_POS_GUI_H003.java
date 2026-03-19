package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class UNICODE_POS_GUI_H003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user can delete a test plan successfully if testplan name is in Unicode. ...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_H003, UNICODE_POS_GUI_H004");
		attributeMap.put("SVN_REVISION", "<71303>");
	}

	public UNICODE_POS_GUI_H003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// TODO : Global Test Plan in prerqusites

		/*****************************
		 * Copy TestPlan.
		 ********************************/
		
//		Home.accessHome().batonLogin("admin","admin",1);
//		 Testplan.accessTestplan().copyTestplan("Global Test Plan", "호뮻호뮻호뮻", "OK");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "호뮻호뮻호뮻", "OK");
		// UNICODE_POS_GUI_H004

		int Flag = 0;
		Testplan.accessTestplan().selectTestplanAction("호뮻호뮻호뮻","See Description");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("ALL", webelementpop)) {

			if (Flag != 2) {
				if (Elem.getText().contains("호뮻호뮻호뮻")) {
					Flag += 1;
				}
				if (Elem.getText().contains("Global Test Plan")) {
					Flag += 1;
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | UNICODE_POS_GUI_H004 ] :Verified that user view the description of any Test Plan in Unicode Character successfully....... ",
				1, "EQ", Flag == 2 ? 1 : 0, 1);

		for (WebElement e : ElementParser.accessParser().getListOfElements("ALL", webelementpop)) {
			try {
				if (e.getAttribute("data-dojo-attach-point").equals("closeButtonNode")) {
					e.click();
					break;
				}
			} catch (Exception e2) {
			}
		}

		// UNICODE_POS_GUI_H003
		ArrayList<String> array = new ArrayList<String>();
		array.add("호뮻호뮻호뮻");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
		if (!Testplan.accessTestplan().isTestplanExists("호뮻호뮻호뮻")) {
			TLM.accessTLM().addReport(
					" [ REPORT | UNICODE_POS_GUI_H003 ] :  Unicode Name Test plan does not exist after deleting it... ", 1, "EQ",
					1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | UNICODE_POS_GUI_H003 ] :   Unicode Name Test plan does not exist after deleting it.... ", 1,
					"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for UNICODE_POS_GUI_H003 ..... ", 1);
//		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
//		Object object = null ;
//		Vector para = new Vector();
//		para.addElement("뮻호뮻호");
//		try{
//			object = AdminBaton.execute("Planner.TestPlans.remove", para);
//			if(object.toString().equals("true")){
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
//			}else{ 
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
//				}
//			}catch(Exception e){
//				e.printStackTrace();
//				}	

	}
}