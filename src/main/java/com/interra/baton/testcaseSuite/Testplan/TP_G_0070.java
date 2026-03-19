package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_G_0070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "On creating testplan from scratch new check [Source Scan Type] in VC3/DNxHD has been added.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_G_0070");
		attributeMap.put("SVN_REVISION", "89255");
	}
	public TP_G_0070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	    /*** Start Here  ***/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_G_0070", 1);
		int Confirmationflag = 0;
		/***   Create test plan from scratch  ***/
		TreeMap<String,TreeMap<String,String >> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String,String >>();
		TreeMap<String,String> WorkflowstageValues = new TreeMap<String,String>();
		WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		TreeMap<String,String>DescriptionValues = new TreeMap<String,String >();
		DescriptionValues.put("Name:","TP_G_0070");
		DescriptionValues.put("Summary:","Summary");
		DescriptionValues.put("Description:","Description");
		WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		WorkflowstageAndDescription.put("Description",DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String,ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("Containers");
		ElementeryFormats.put("Containers", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, Confirmationflag);
		TreeMap<String,TreeMap<String,String>> map = Testplan.accessTestplan().getLCDetailsForSpecificSection("TP_G_0070","DNxHD Video");
		/*** Verifying Log And Check of Source Scan Attributes  ***/
		for(String outterKey : map.keySet()){
			if(outterKey.contains("Source Scan Type")){
				if(map.get(outterKey).get("Check").equals("false") && map.get(outterKey).get("Log").equals("false")){
					TLM.accessTLM().addReport("[ Report | Source Scan Type Check and Log are Disable ]",1, "EQ", 1, 1);
					return;
				}
			}
		}
		TLM.accessTLM().addReport("[ Report | Source Scan Type Check and Log are Disable ]",1, "EQ", 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [Report | cleanState ] : Execution initiated for TP_G_0070", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0070");
	}
}
