package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1126 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that new icon is shown with Language, Echo and Reverb."
				+ " ( check with dropout and PSE flash, icon should be changed )");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1126,TP_A_1127");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1126(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * Author:Garima
	 *
	 ************************/
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1126", 1);
		TLM.accessTLM().addReport("Copy Test Plan : All Format Test plan " , 1);
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "TP_A_1126", "OK");
		Browser.getBrowserInstance().delay(25);
		TLM.accessTLM().addReport("Open Test Plan : All Format Test plan " , 1);			
		TestplanNew.accessTestplanNew().openTestplan("TP_A_1126");
		
		VerifyNewIconForFeature();
		
		Navigator.navigateTo("Tasks");
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		 DescriptionValues.put("Name:", "TestPlanFromScratch1126");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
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
		 Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		 
		 TLM.accessTLM().addReport("Open Test Plan : All Format Test plan " , 1);			
		 TestplanNew.accessTestplanNew().openTestplan("TestPlanFromScratch1126");
			
		 Browser.getBrowserInstance().delay(5);
		 VerifyNewIconForFeature();
		
		
	}
	
	public void VerifyNewIconForFeature() {
		//TestplanNew.accessTestplanNew().searchFeature("Language");
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().checkNewIconExist("AudioLanguage");	
		
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().checkNewIconExist("Echo");	
		

		TestplanNew.accessTestplanNew().openSectionTemplate("Audio");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().checkNewIconExist("Reverb");	
		
		TestplanNew.accessTestplanNew().openSectionTemplate("Video");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().checkNewIconExist("Video Dropout");	

		TestplanNew.accessTestplanNew().openSectionTemplate("Video");

		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().checkNewIconExist("Flashy Video");	
		
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1126,TP_A_1127", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1126");
		
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch1126");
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
