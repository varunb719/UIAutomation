package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0013 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the level of the test plan does not change after renaming any test plan......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0013");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
//		Copy any built in testplan
//		OR need create or imort API 
		Testplan.accessTestplan().testplanSettingsSection("Global Test Plan","Settings",1);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		String value= null;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)){
			if(Elem.getAttribute("value")!=null && Elem.getAttribute("value").equals("3 (Full Decoding)") && Elem.isSelected()){
				value =Elem.getAttribute("value");
				TLM.accessTLM().addReport(" [ MESS | TP_A_0013 ] :In global testplan value is : 3 (Full Decoding) ",1, "EQ",1, 1);
			}
			}
		Testplan.accessTestplan().renamingTestplan("Global Test Plan","RenameTestplan");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0013 ] :  rename in-build Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0013 ] :  rename in-build Test Plan successfully... ",1, "EQ",0, 1);	
		}
		Testplan.accessTestplan().testplanSettingsSection("RenameTestplan","Settings",1);
		
//		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		wb = elementparser.getElementObj();
//		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)){
//			if(Elem.getAttribute("value")!=null && Elem.getAttribute("value").equals("3 (Full Decoding)") && Elem.isSelected()){
//				TLM.accessTLM().addReport(" [ REPORT | TP_A_0013 ] : level of the test plan does not change after renaming any test plan.. ",1, "EQ",1, 1);
//				return;}
//			}
		int flag =0;
		WebElement elem = TestplanOR.getElement("TESTPLAN_LEVEL_DROPDOWN");
		if(elem.getText().trim().equals("3 (Full Decoding)"))
			flag=1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0013 ] : level of the test plan does not change after renaming any test plan.. ",1, "EQ",flag, 1);
		

	
	}
	
	/*******************
	 * Clean the State 
	 * @throws XmlRpcException *
	 *******************/
	
	  public final void cleanState() throws XmlRpcException{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0013 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("RenameTestplan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
		this.Importingtestplan();
     }
	  public void Importingtestplan() throws XmlRpcException{
			//Copy any built in testplan
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			if(Testplan.accessTestplan().isTestplanExists("Global Test Plan")==false){		
		    	String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan";
		    	String Testplan="Global Test Plan.xml";  //  Video Test Plan.xml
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
		        catch (Exception e) {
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
}