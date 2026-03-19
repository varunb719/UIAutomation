package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0074 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that tag option is working properly when testplan is created from scratch.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_D_0074");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_D_0074(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0074", 1);
		// Create testplan from scratch
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "뮻호뮻호뮻호");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);

		// Click on Apply tags option
		Browser.getBrowserInstance().delay(8);
		WebElement wbj = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", wbj)) {
			if (ele.getAttribute("class") != null && ele.getAttribute("class").equals("ApplyTags")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Select tags to apply
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format", "Add");
		taglist.put("Frame Rate", "Add");
		Testplan.accessTestplan().editTags(taglist);

		// Validate tags are applied successfully
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		String tag=Testplan.accessTestplan().hoveroverTag("뮻호뮻호뮻호");
		TLM.accessTLM().addReport("Report|Testcase]: Tags applied", 1, "EQ", ((tag.contains("50.00") && tag.contains("29.97")&& tag.contains("24.00") && tag.contains("4K")) ==true) ? 1:0 ,1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0074", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("뮻호뮻호뮻호");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
	}
}
