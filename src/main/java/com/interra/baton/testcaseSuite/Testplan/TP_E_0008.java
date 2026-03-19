package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_E_0008 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that copy from is working fine for video description section..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0008");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0008(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
		
		this.RemoveAndImportTestPlan("Global Test Plan");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("TP_E_0008");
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
		ArrayList<String> array1 = new ArrayList<String>();
		array1.add("Disable log for all Auto QC features");
		array1.add("Disable check for all Auto QC features");
		Testplan.accessTestplan().selectTestplanAction("TP_E_0008",array1,1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		TreeMap<String,TreeMap<String, String>> FormatTable = new TreeMap<String, TreeMap<String, String>>();
		FormatTable=Testplan.accessTestplan().getLCDetailsForSpecificSection("TP_E_0008","Video Description");
		Testplan.accessTestplan().gotoTestplanPage();
		TreeMap<String,String> FormatTable1 = new TreeMap<String,String>();
		FormatTable1.put("Video","Video Description");			
		Testplan.accessTestplan().saveasTestplanSection("TP_E_0008","VD1",FormatTable1);
		Testplan.accessTestplan().gotoTestplanPage();
		ArrayList<String> array = new ArrayList<String>();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");	
		Testplan.accessTestplan().selectTestplanAction("TP_E_0008",array,1);
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().copyFromTestplanSection("TP_E_0008","VD1",FormatTable1);
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(5);
		TreeMap<String,TreeMap<String, String>> FormatTable2 = new TreeMap<String, TreeMap<String, String>>();
		FormatTable2=Testplan.accessTestplan().getLCDetailsForSpecificSection("TP_E_0008","Video Description");
		if(FormatTable.equals(FormatTable2)){
			TLM.accessTLM().addReport(" [ TESTCASES | TP_E_0008 ] : user is able to copy from is working fine for Video Description section",1,"EQ",1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ TESTCASES | TP_E_0008 ] : user is able to copy from is working fine for Video Description section",1,"EQ",0, 1);
		}
	}
	
	private void RemoveAndImportTestPlan(String TestPlan) {
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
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
		
			Browser.getBrowserInstance().delay(5);
	    	String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan";
	    	String TestplanName = TestPlan+".xml";
	    	// File file1 = new File(Path);           
	        Vector importtestplan = new Vector();	       
	        String testdata=  readFile(Path +"/"+ TestplanName);    
	        Object object1 = null ;
	        try {
	                   importtestplan.addElement(testdata);
	                   object1 = AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
	                   if(object1.toString().contains("True")){
	       				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 1, 1);
	       			}else{ 
	       				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 0, 1);
	       				}
	        } 
	        catch (Exception e) {
	              e.printStackTrace();
	        }	
}
	public String readFile (String file) {		 
		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while(scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0008 ..... ",1); 
     //DELETE TESTPLAN Copied TestPlan,DELETE SAMPLE SECTION
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_E_0008");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	  }
}