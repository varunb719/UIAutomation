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

public class TP_D_0078 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that able to tag unicode name testplan with tag named in unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0078");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_D_0078(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	ArrayList<String> tagname = new ArrayList<String>();
	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0078", 1);
		HashMap<String, String> tags=new HashMap<String,String>();
		tags.put("«§-D", "unicode_Tag");
		Testplan.accessTestplan().createTag(tags);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "«§-D");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch( WorkflowstageAndDescription, ElementeryFormats, 0);
		
		
		// Click on Apply tags option
		Browser.getBrowserInstance().delay(4);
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
		taglist.put("«§-D", "Add");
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

		String tag=Testplan.accessTestplan().hoveroverTag("«§-D");
		TLM.accessTLM().addReport("Report|Testcase]: Tags applied", 1, "EQ", (tag.contains("«§-D") ==true) ? 1:0 ,1);
		tagname.add("«§-D");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ REPORT | cleanState ] : Execution  initiated for TP_D_0078", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("«§-D");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
		Testplan.accessTestplan().deleteTag(tagname);
	}
}	

