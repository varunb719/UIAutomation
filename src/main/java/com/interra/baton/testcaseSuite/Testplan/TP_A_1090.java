package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1090 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the new sub category Atmos has been added under AC3 audio section of a testplan With below checks is getting reflected in the Test Plan's Flat view --Bit Rate --Complexity Index --Object Count1");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1090");
		attributeMap.put("SVN_REVISION","92538");	
	}
	public TP_A_1090(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1090..... ",1); 
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_1090");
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
		
		TestplanNew.accessTestplanNew().ClickOnSection("Audio");
		Testplan.accessTestplan().selectTestplanSection("Dolby AC3/Atmos Audio");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		value.add("Check");	
		map.put("Bit Rate", value);
		map.put("Complexity Index", value);
		map.put("Object Count", value);
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
//		WebElement sec = sectionparser.getElementObj();
//		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
//		for (WebElement elem : List2) {
//			try {
//				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
//					elem.click();
//					break;
//				}
//			} catch (Exception e) {
//			}
//		}
		Browser.getBrowserInstance().delay(20);
		/******** Click on See Flat View ***********/
		Testplan.accessTestplan().openTestplan("TP_A_1090");
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN");
		WebElement tab = tabparser.getElementObj();
		List<WebElement> List = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem1 : List) {
			try {
				if (elem1.getAttribute("data-dojo-attach-point") != null
						&& elem1.getAttribute("data-dojo-attach-point").equals("flatViewNode")) {
					TLM.accessTLM().addReport(" [ REPORT | TC_TP_1149  ] : Clicked on See Flat View button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem1), 1);
					break;
				}
			} catch (Exception e) {
			}
		}	
		int flag = 0;
		
		String[] ids = {
	            "AC3Audio.Common.ComplexityIndex",
	            "AC3Audio.Common.AtmosBitRate",
	            "AC3Audio.Common.ObjectCount"
	        };

		System.out.println("Length of ids: " + ids.length);
	        // Iterate over the array and call the method for each ID
	        for (String id : ids) {
	        	if (id == null || id.isEmpty() || id == "") {
	                System.out.println("Skipping blank ID");
	                continue;
	            }
	        	System.out.println("id = " + id);
	            WebElement result = SuiteUtility.accessSuiteUtility().getSpanElementID(id);
	            System.out.println("Result for " + id + ": " + result.getText());
	            if(result.getText().contains("Bit Rate") || result.getText().contains("Complexity Index") || result.getText().contains("Object Count")  ) {
	            	flag++;
	            }
	        }
		
//		String XPath = "//span[text()='Dolby AC3/Atmos Audio']//following::table[not(contains(@style,'display: none'))]";
//		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(XPath))){
//			for(WebElement elements : ElementParser.accessParser().getListOfElements("span", elem)){
//				System.out.println(elements.getText());
//				if(elements.getText().equals("Bit Rate")  || elements.getText().equals("Complexity Index") || elements.getText().equals("Object Count") )
//					flag++;
//			}
//		}
		System.out.println(flag);
		TLM.accessTLM().addReport("New sub category Atmos has been added under AC3 audio section of a testplan With below checks is getting reflected in the Test Plan's Flat view --Bit Rate --Complexity Index --Object Count1", 1, "EQ", flag== 3? 1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1090..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1090");
	}
}