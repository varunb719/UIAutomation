package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebDriver;

import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_C_0012 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private int flag=0;
	private XmlRpcClient AdminBaton; 
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that other formats support can be added to the Data testplan.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_C_0012");
		attributeMap.put("SVN_REVISION","<74603>");	
	}
	public TP_C_0012(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Data Test Plan");
		para.addElement("TP_C_0848");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("TP_C_0848","Supported Formats",1);
	   TreeMap<String, TreeMap<String,ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String,ArrayList<String>>>();
	   TreeMap<String, ArrayList<String>> innermap=new TreeMap<String,ArrayList<String>>(); 
	   TreeMap<String, ArrayList<String>> innermap1=new TreeMap<String,ArrayList<String>>(); 
	   TreeMap<String, ArrayList<String>> innermap2=new TreeMap<String,ArrayList<String>>(); 
	   ArrayList<String> list = new ArrayList<String>();
	   ArrayList<String> list1 = new ArrayList<String>();
	   ArrayList<String> list2 = new ArrayList<String>();
	   list.add("ON");
	   list.add("TestPlanFormat.ASFFile");
	   innermap.put("ASF",list); 
	   FormatTable.put("Containers", innermap);
	   list1.add("ON");
	   list1.add("TestPlanFormat.DPXVideo");
	   innermap1.put("DPX Video",list1); 
	   FormatTable.put("Elementary Video Formats", innermap1);
	   list2.add("ON");
	   list2.add("TestPlanFormat.AACAudio");
	   innermap2.put("AAC Audio",list2); 
	   FormatTable.put("Elementary Audio Formats", innermap2);
       Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);
       
       Testplan.accessTestplan().selectTestplanSection("ASF");
       Testplan.accessTestplan().selectTestplanSection("DPX Video");
       Testplan.accessTestplan().selectTestplanSection("H.264 Video");
       Testplan.accessTestplan().selectTestplanSection("VC1 Video");
       Testplan.accessTestplan().selectTestplanSection("AAC Audio");
       Testplan.accessTestplan().selectTestplanSection("WMA Audio");
       
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0012 ..... ",1);
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_C_0848");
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
