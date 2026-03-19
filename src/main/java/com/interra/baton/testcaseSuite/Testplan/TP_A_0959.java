package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0959 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify Subtitle and Caption alignment check are not available in L1 and L2.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0959");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0959(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0959", 1);
		int flag =0;
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_0959");
		WorkflowstageValues.put("Test Plan Level:", "1 (Only Headers)");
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
		
		
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		WebElement col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("td", col))
		{
			if(we.getText().equals("Caption Alignment"))
			{
				flag++;
			}
		}
		
		TLM.accessTLM().addReport("VALIDATION OF NON EXISTENCE OF CAPTION ALIGNMENT IN LEVEL 1 TP.", 1, "EQ",flag, 0);
		flag =0;
		
		
		Testplan.accessTestplan().selectTestplanSection("Subtitle");
		col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("td", col))
		{
			if(we.getText().equals("Subtitle Alignment"))
			{
				flag++;
			}
		}
		
		TLM.accessTLM().addReport("VALIDATION OF NON EXISTENCE OF SUBTITLE ALIGNMENT IN LEVEL 1 TP.", 1, "EQ",flag, 0);
		
		
		
		verifyforlevel2();
	}
	
	public static void verifyforlevel2()
	{
		int flag =0;
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_0959_2");
		WorkflowstageValues.put("Test Plan Level:", "2 (Full Parsing)");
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
		
		
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		WebElement col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("td", col))
		{
			if(we.getText().equals("Caption Alignment"))
			{
				flag++;
			}
		}
		
		TLM.accessTLM().addReport("VALIDATION OF NON EXISTENCE OF CAPTION ALIGNMENT IN LEVEL 2 TP.", 1, "EQ",flag, 0);
		flag =0;
		
		
		Testplan.accessTestplan().selectTestplanSection("Subtitle");
		col = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("td", col))
		{
			if(we.getText().equals("Subtitle Alignment"))
			{
				flag++;
			}
		}
		
		TLM.accessTLM().addReport("VALIDATION OF NON EXISTENCE OF SUBTITLE ALIGNMENT IN LEVEL 2 TP.", 1, "EQ",flag, 0);
	
	}
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0959.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0959");
	}

}



