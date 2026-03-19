package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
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

public class TP_K_0005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user would be able to edit Level and Description of Eye Ball QC check present at global level. .>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0005");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0005(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0005", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		//Add eyeball check
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Audio");
		map.put("Name *", "QCCheck");
		map.put("Label *", "EyeBallQC_K05");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		int flag = 0;
		WebElement elem = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("a", elem)) {
			if (ele.getText().trim().equals("QCCheck")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Eyeball check found", 1);
				TLM.accessTLM().addReport("[Report|Testcase]:Clicked on the check" + ele.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Change the description and label
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String feature = "Eyeball_K03";
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (flag == 0 && ele.getText().contains("Label")) {
				for (WebElement ele2 : ElementParser.accessParser().getListOfElements("input", ele)) {
					if (ele2.getAttribute("class") != null && ele2.getAttribute("aria-required") != null
							&& ele2.getAttribute("class").equals("dijitReset dijitInputInner")
							&& ele2.getAttribute("aria-required").equals("true")) {
						WebUtility.accessWebUtility().setElementText(ele2, feature);
						flag++;
					}
				}
			}
//			if (ele.getText().contains("Description")) {
//				for (WebElement ele2 : ElementParser.accessParser().getListOfElements("textarea", ele)) {
//					int rep=WebUtility.accessWebUtility().setElementText(ele2, "Modified description for EyeBallQC_K05");
//					if(rep==1)
//					{
//						TLM.accessTLM().addReport("Report|Testcase]: Reset description successfully", 1);
//						flag++;
//						break;
//					}
//
//				}
//			}
			/*******************/
			if (ele.getText().contains("Description")) {
				TLM.accessTLM().addReport("Report|Testcase]: Reset description successfully", 1, "EQ", 
						WebUtility.accessWebUtility().setElementText(ElementParser.accessParser().getListOfElements("textarea", ele).get(0), "Modified description for EyeBallQC_K05"),1);
				flag++;
			}
			/*********************************/
			
			
			
			if (flag == 2) {
				for (WebElement el : ElementParser.accessParser().getListOfElements("a", popup)) {
					if (el.getAttribute("data-dojo-attach-point") != null
							&& el.getAttribute("data-dojo-attach-point").equals("save")) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Modified Eye Ball Check has been saved ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);

						break outer;

					}
				}
			}
		}

		/* Validate changes are reflected in testplan */
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		loop: for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
			Table objTable = new Table(tab1);
			int Row = objTable.getRowCount();
			if (Row > 0) {
				flag = 0;
				for (int i = 0; i < Row; i++) {
					for (WebElement ele : objTable.getElementObjListOfCell(i, 0)) {

						if (ele.getText().trim().equals(feature)) {
							flag = 1;
							break loop;
						}
					}
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Changed label of Eyeball QC is reflected in testplan", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0005", 1);
		List<String> list = new ArrayList<String>();
		list.add("QCCheck");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
	}
}
