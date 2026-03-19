package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

public class TP_C_0003 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can add Elementary Video Formats to an existing testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0003");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_C_0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {	
		//import any built in testplan		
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
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Disabled_Formats_Global Testplan");
			para.addElement("Copied TestPlan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}
			
			
				TLM.accessTLM().addReport(" [ REPORT | TP_C_0003 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
			}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_C_0003 ] :   Copied TestPlan testplan  is  already exist.... ",1, "EQ",1, 1);			
		}	
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Supported Formats",1);
		String parentWindow = this.objBrowser.getDriverInstance().getWindowHandle();
		TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		ArrayList<String> list = new ArrayList<String>();		
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("DV Video",list); 
		innermap.put("MPEG2 Video",list); 
		FormatTable.put("Elementary Video Formats", innermap);
		Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);	
		TreeMap<String,ArrayList<String>> FormatTable1 = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list1 = new ArrayList<String>();
		list1.add("DV Video");
		list1.add("MPEG-2 Video");	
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0003 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}