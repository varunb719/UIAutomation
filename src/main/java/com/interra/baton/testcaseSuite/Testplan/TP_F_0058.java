package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_F_0058 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Summary diff is displayed and get highlighted in Testplan Tab while comparing the testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_F_0058,TP_F_0059");
		attributeMap.put("SVN_REVISION", "75282");
	}

	public TP_F_0058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_F_0058", 1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		DescriptionValues.put("Name:", "TP_F_0058_A");
		DescriptionValues.put("Summary:", "Test Plan From Scratch for TP_F_0058_A");
		DescriptionValues.put("Description:", "Test Plan Description for TP_F_0058_A");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(3);
		
		/*** Creating Testplan2 after enabling TestPlan Level  3 (Full Decoding) ***/
		WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		WorkflowstageValues = new TreeMap<String, String>();
		DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		DescriptionValues.put("Name:", "TP_F_0058_B");
		DescriptionValues.put("Summary:", "Test Plan From Scratch for TP_F_0058_B");
		DescriptionValues.put("Description:", "Test Plan Description for TP_F_0058_B");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		Arraylist1 = new ArrayList<String>();
		Arraylist2 = new ArrayList<String>();
		Arraylist3 = new ArrayList<String>();
		Arraylist4 = new ArrayList<String>();
		Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(3);
		
		int res1 = TestplanNew.accessTestplanNew().testPlanComparision("TP_F_0058_A","TP_F_0058_B","Test Plan","Summary");
		TLM.accessTLM().addReport("[ TP_F_0058 ] : Difference between Testplan1 and Testplan2 is found",1,"EQ",res1,0);
		
		/*** Change Description for Test Plan TP_F_0058_A ***/
		Testplan.accessTestplan().openTestplan("TP_F_0058_A");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Description");
		wb = ElementParser.accessParser().processElementAsForm("NORMALTABLE").getElementObj();
		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		System.out.println("Switched to frame");
		wb = ElementParser.accessParser().processElementAsForm("BODY_MAIN").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("dijitEditorBody")) {
				elem.clear();
				elem.sendKeys("Test Plan Description for TP_F_0058_A");
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(30);
		
		/*** Change Description for Test Plan TP_F_0058_B ***/
		Testplan.accessTestplan().openTestplan("TP_F_0058_B");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Description");
		wb = ElementParser.accessParser().processElementAsForm("NORMALTABLE").getElementObj();
		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		System.out.println("Switched to frame");
		wb = ElementParser.accessParser().processElementAsForm("BODY_MAIN").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("dijitEditorBody")) {
				elem.clear();
				elem.sendKeys("Test Plan Description for TP_F_0058_B");
				elem.click();
				break;
			}
		}
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(30);
		
		int res2 = TestplanNew.accessTestplanNew().testPlanComparision("TP_F_0058_A","TP_F_0058_B","Test Plan","Description");
		TLM.accessTLM().addReport("[ TP_F_0059 ] : Difference between Testplan1 and Testplan2 is found",1,"EQ",res2,0);
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
  }

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_F_0058", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0058_A");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0058_B");
	}

}
