package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0005 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton suggest test plan name while Test Plan Copy operation. ...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0005");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {	
		this.Importingtestplan();
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0005..... ",1); 
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().selectTestplanAction("Global Test Plan","copy");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		// not able to get  input text 
		int flag=0;
		List<WebElement> list = new ArrayList<WebElement>();
		for(WebElement elem :ElementParser.accessParser().getListOfElements("input", webelementpop)){	
			if(elem.getAttribute("value")!=null && elem.getAttribute("value").equals("Copy of Global Test Plan")){
				flag+=1;
			}
		}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");	
		this.objBrowser.delay(4);
		boolean TestplanName=Testplan.accessTestplan().isTestplanExists("Copy of Global Test Plan");
		if(TestplanName==true){
			flag+=1;			
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0005 ] :  Baton suggest test plan name while Test Plan Copy operation.  .. ",1, "EQ",flag==2?1:0, 1);			
	}
	private void Importingtestplan() throws XmlRpcException{
		//Copy any built in testplan
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0005..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy of Global Test Plan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	  }
}