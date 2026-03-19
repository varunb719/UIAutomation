
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_K_0010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Baton should show newly added checks at version viewer when user create any version of test plan. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0010");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0010(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0010", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP1143");
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck1143");
		map.put("Label *", "EyeBallQC1143");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);

		/******** Verify New Eye Ball QC check added ***********/
		Testplan.accessTestplan().openTestplan("TP1143");
		Testplan.accessTestplan().createTestplanVersion("TP1143", "NEWEYEBALLCHECK");

//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
//		WebElement wb = elementparser.getElementObj();
//		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("img", wb)) {
//			if (spanObj.getAttribute("src").contains("icon_version-preview.png")) {
//				TLM.accessTLM().addReport(" [ REPORT | TC_TP_0070  ] : Clicked on the version viewer ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(spanObj), 1);
//				break;
//			}
//		}


		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@title='View Version']")).click();

		WebElement Popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", Popup)) {
			if (spanObj.getAttribute("data-dojo-attach-point") != null
					&& spanObj.getAttribute("data-dojo-attach-point").equals("titleNode")
					&& spanObj.getText().equals("Eyeball QC(Video)")) {
				TLM.accessTLM().addReport(" [ REPORT | TC_TP_0070  ] : Clicked on the Eyeball check on version viewer ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(spanObj), 1);
				break;
			}
		}		
		
		Popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag = 0;	
		outer : for (WebElement spanObj : ElementParser.accessParser().getListOfElements("div", Popup)) {
			if (spanObj.getAttribute("class") != null && spanObj.getAttribute("class").equals("sectionViewPane1")
					&& spanObj.isDisplayed()) {

				for (WebElement tr : ElementParser.accessParser().getListOfDescendantElements(spanObj)) {
					System.out.println(tr.getAttribute("name"));
					if (tr.getTagName().equals("tr") && tr.getAttribute("name") != null
							&& tr.getAttribute("name").equals("QCCheck1143")) {
						flag++;
						break outer;
					}
				}
			}
		}
		

		TLM.accessTLM().addReport(" [ REPORT | TC_TP_0070  ] : Eyeball check is visible on verion viewer ",
				1, "EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0010", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		Testplan.accessTestplan().deleteTestplanVersion("TP1143", "1", "NEWEYEBALLCHECK", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP1143");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	}
}
