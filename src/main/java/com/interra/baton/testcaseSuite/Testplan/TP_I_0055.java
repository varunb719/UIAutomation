package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_I_0055 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the new sub category \"Atmos has been added under AC3 audio section of a testplan With below checks when test plan has been imported : --Bit Rate --Complexity Index --Object Count");
		attributeMap.put("JIRA_ID", "Btn-35226");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0055");
		attributeMap.put("SVN_REVISION","92538");	
	}
	public TP_I_0055(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0055..... ",1); 
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_I_0055");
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
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("[ TP_I_055 ] : {Bit Rate} has been added in test plan ",1, "EQ", TestplanNew.accessTestplanNew().Verify_SubCategory("Bit Rate"), 1);
		TLM.accessTLM().addReport("[ TP_I_055 ] : {Complexity Index}  has been added in test plan ",1, "EQ", TestplanNew.accessTestplanNew().Verify_SubCategory("Complexity Index"), 1);
		TLM.accessTLM().addReport("[ TP_I_055 ] : {Object Count} has been added in test plan ",1, "EQ", TestplanNew.accessTestplanNew().Verify_SubCategory("Object Count"), 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0055..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0055");
	}
}