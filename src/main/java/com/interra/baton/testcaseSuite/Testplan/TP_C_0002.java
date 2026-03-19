package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_C_0002 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user can add Container formats to an existing testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0002");
		attributeMap.put("SVN_REVISION","<63489>");	
		attributeMap.put("Platform","ALL");	
	}
	public TP_C_0002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
//		import any built in testplan
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(Testplan.accessTestplan().isTestplanExists("Disabled_Formats_Global Testplan")==false){
	    	String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan";
	    	String Testplan="Disabled_Formats_Global Testplan.xml";
	    	// File file1 = new File(Path);           
	        Vector importtestplan = new Vector();	       
	        String testdata=  readFile(Path +"/"+ Testplan);    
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
	        catch (IOException e) {
	              e.printStackTrace();
	        }
	        importtestplan.clear();      
		}           
		
		if(Testplan.accessTestplan().isTestplanExists("Copied TestPlan")==false){
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Disabled_Formats_Global Testplan");
		para.addElement("Copied TestPlan");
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
		
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Supported Formats",1);
		String parentWindow = this.objBrowser.getDriverInstance().getWindowHandle();
		TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		ArrayList<String> list = new ArrayList<String>();
		list.add("MPEG2 Video");
		list.add("H.264 Video");
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("MPEG-2 Program",list); 
		FormatTable.put("Containers", innermap);
		
		Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);
		Testplan.accessTestplan().openTestplan("Copied TestPlan");
		TreeMap<String,ArrayList<String>> FormatTable1 = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list1 = new ArrayList<String>();
		list1.add("MPEG-2 Video");
		list1.add("H.264 Video");
		FormatTable1.put("Video", list1);
        Testplan.accessTestplan().isNodeExists("Copied TestPlan",FormatTable1);		    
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0002 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
	 
}