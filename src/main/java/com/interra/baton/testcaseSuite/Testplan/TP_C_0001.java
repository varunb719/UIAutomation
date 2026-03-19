package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;


public class TP_C_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the sections displayed in Testplan->supported formats tab.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0001");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_C_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		/* copied testplan through admin*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		if(Testplan.accessTestplan().isTestplanExists("Global Test Plan")==false){
	    	String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan";
	    	String Testplan="Global Test Plan.xml";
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
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("Copied TestPlan");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				//System.out.println(object.toString());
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
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
	    WebElement wb = elementparser.getElementObj();
	    String[] list = new String[]{"Containers","Elementary Video Formats","Elementary Audio Formats","Elementary Text Formats","Elementary Image Formats"};	
	    List<String> list1=new ArrayList<String>();
	    int flag=0;
	    for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", wb)){
	    	if(spanObj.getAttribute("data-dojo-attach-point")!=null && spanObj.getAttribute("data-dojo-attach-point").equals("titleNode")){
	    		System.out.println(spanObj.getText().trim());
	    		list1.add(spanObj.getText().trim());    		
	    	}
	    }
	    TLM.accessTLM().addReport(" [ REPORT | TP_C_0001 ] :sections are  present in supported tab.. ",1,"EQ",Arrays.asList(list).equals(list1)?1:0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0001 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}