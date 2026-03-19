
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0088 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new setting Mark Regions for Baton Media Player is available.-when setting is override and enabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0088");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0088(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_J_0088, TP_J_0918", 1);
		
		int flag=0;
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0088");
		Testplan.accessTestplan().openTestplan("TP_J_0088");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
	
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement wb = elementparser1.getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("RegionMarking")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						elem.click();
//						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
//								1, 1);
//						break outer;
//					}
//				}
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				flag++;
//				elem.click();
//				break;
//			}
//
//		}
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Region Marking");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("showRegionsInPlayer") && elem.getAttribute("role").equals("checkbox") && !elem.isSelected()) {
						elem.click();
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Mark Regions for Baton Media Player" ,1,"EQ",1, 1);
						break; 
					}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		/** Export Required TestPlan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement("TP_J_0088");
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
          flag= 0;
          System.out.println(Report);
  		if (Report.contains("name=\"RegionMarking\" label=\"Region Marking\"") && Report.contains("override=\"true\"") && Report.contains("name=\"showRegionsInPlayer\" type=\"boolean\" label=\"Mark Regions for Baton Media Player\" restriction=\"true\"")){
  			flag++;
  		}
  		TLM.accessTLM().addReport(
  				" [ REPORT | Testcase ] : Verify that new setting Mark Regions for Baton Media Player is available.-when setting is override and enabled.", 1, "EQ",
  				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0915 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0088");
	}
}