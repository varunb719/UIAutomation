package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0041 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Selective Analysis is present in Settings tab of test plan and verify sub sections of Selective Analysis...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0041");
		attributeMap.put("SVN_REVISION","71477");	
	}
	public TP_J_0041(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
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
		/* open testplan */
	 	Testplan.accessTestplan().openTestplan("Global Test Plan");
		Browser.getBrowserInstance().delay(2); 
		/* go to Test Plan Settings*/
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
			if(elem.getText().trim().equals("Test Plan Settings")){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/* Getting common setting webelement as it is opened by default*/
		elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable  =null;
		List<WebElement> Divlist= ElementParser.accessParser().getListOfElements("div",wb);
		for(WebElement div : Divlist){
				if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")){
					if(div.isDisplayed()){
					Tableregion =div;
					break;
				}}
		}		
		int flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
		try{			
				objTable = new Table(elem);
				break;
			}
		catch(Exception e){
				e.printStackTrace();
				}
			}			
		List<String> list_2 = new ArrayList<String>();
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);
		for(int row=0;row<Row;row++){				
				if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Selective Analysis")){
					List<WebElement> list_1 = new ArrayList<WebElement>();					
					list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
					for(WebElement e:list_1){	
						if(e.getAttribute("role")!=null && e.getAttribute("role").equals("radio") && !e.getAttribute("id").contains("dijit") && e.getAttribute("aria-disabled")!="false"){
							list_2.add(e.getAttribute("id"));
						}						
						}
				}
		}
		if(list_2.contains("partialVerification") && list_2.contains("spotChecking") && list_2.contains("selectiveQualityAnalysis") ){
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0041 ] :Radio buttons for all these 3 sections should be disabled by default. ",1,"EQ",1, 1);												
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_J_0041 ] :Radio buttons for all these 3 sections should be disabled by default. ",1,"EQ",0, 1);								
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0041 ..... ",1); 
     }
}