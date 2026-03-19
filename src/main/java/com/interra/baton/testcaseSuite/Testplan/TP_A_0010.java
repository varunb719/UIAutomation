package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0010 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can rename in-build Test Plan successfully....>"
				+ "Verify that long named testplan can be searched on the Test Plan page, and search text box appears properly for this case");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0010");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0010(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/***************************** Copy TestPlan. ********************************/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP10");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("RenameTestplan");
		Testplan.accessTestplan().renamingTestplan("TP10","RenameTestplan");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0010 ] :  rename in-build Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0010 ] :  rename in-build Test Plan successfully... ",1, "EQ",0, 1);	
		}
		
		Testplan.accessTestplan().renamingTestplan("RenameTestplan","RenamingTestPlanWithLongNameTCTP0010");
		/*******************
		 * TP_A_1253
		 * Verify that long named testplan can be searched on the Test Plan page, and search text box appears properly for this case *
		 *******************/

		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("RenamingTestPlanWithLongName");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> testPlanName = new ArrayList<String>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
//		for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {					
//			if(Elem.getText().equals("뮻호뮻호")) {									
//				this.objBrowser.objTLM.addReport("MESS : Testplan 뮻호뮻호 is  found ",1);
//				break;
//			}							
//		}
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
					// System.out.println("Inner Row error");
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("RenamingTestPlanWithLongNameTCTP0010")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}
		
	}
	/*******************
	 * Clean the State 
	 * @throws XmlRpcException *
	 *******************/
	
	  public final void cleanState() throws XmlRpcException{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0010 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("RenameTestplan");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("RenamingTestPlanWithLongNameTCTP0010");
		
		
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