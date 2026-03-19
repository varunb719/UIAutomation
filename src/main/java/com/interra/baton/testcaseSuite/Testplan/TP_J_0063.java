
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

public class TP_J_0063 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	private XmlRpcClient AdminBaton;
	int Row,Col;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can select only 1 check out of Partial Verification,Spot Checking and Partial Quality Analysis.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0063");
		attributeMap.put("SVN_REVISION","71589");	
	}
	public TP_J_0063(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {    
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0063 ..... ",1); 
		//Calling importing and copy testplan Api 
			this.Importingtestplan();
			// open testplan
			Testplan.accessTestplan().openTestplan("abc");			
			Browser.getBrowserInstance().delay(2); 
			for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))){
			if(elem.getText().trim().equals("Test Plan Settings")){
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the "+ elem.getText().trim() + " .. ",
						1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}			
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
			
			for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
			try{			
					objTable = new Table(elem);
					break;
				}
			catch(Exception e){
					e.printStackTrace();
					}
				}		
			Row =objTable.getRowCount();
			Col =objTable.getColCountOfRow(Row-1);		
			for(int row=0;row<Row;row++){
				    if(flag==1){break;}			    
				    else if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().equals("Selective Analysis")){
						flag=1;
						List<WebElement> list_1 = new ArrayList<WebElement>();	
						List<WebElement> list2 = new ArrayList<WebElement>();
						list2 = ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row,2));			
						if(!list2.get(0).isSelected()){
							list2.get(0).click();
						}
						int flag=0;
						//partial-quality-analysis
						elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
						wb= elementparser1.getElementObj();
						list_1 = new ArrayList<WebElement>();
						list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
						for(WebElement e:list_1){	
							if(e.getAttribute("role")!=null &&e.getAttribute("role").equals("radio") && e.getAttribute("value").equals("partial-quality-analysis") ){
							  e.click();
							  break;
							}
					   }						
						elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
						wb= elementparser1.getElementObj();
						list_1 = new ArrayList<WebElement>();
						list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
						for(WebElement e:list_1){	
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("true") && e.getAttribute("value").equals("partial-quality-analysis") ){
								flag+=1;
								
							}
											
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") &&  e.getAttribute("value").equals("partial-verification")){
								flag+=1;
								
								
							}
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") &&  e.getAttribute("value").equals("spot-checking")){
								flag+=1;
								
								
							}
							if(flag==3){
								break;
							}			
								
							}
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0063 ] : Only partial-quality-analysis gets selected in Selective Analysis... ",
								1,"EQ",flag== 3 ? 1:0, 1);
						
					//	spot-checking
						for(WebElement e:list_1){	
							if(e.getAttribute("role")!=null &&e.getAttribute("role").equals("radio") && e.getAttribute("value").equals("spot-checking") ){
							  e.click();
							  break;
							}
					   }							
						elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
						wb= elementparser1.getElementObj();
						flag= 0 ;
						list_1 = new ArrayList<WebElement>();
						list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
						for(WebElement e:list_1){	
							if(flag==3){break;}
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") && e.getAttribute("value").equals("partial-quality-analysis") ){
								flag+=1;
								
							}
											
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") &&  e.getAttribute("value").equals("partial-verification")){
								flag+=1;
								
								
							}
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("true") &&  e.getAttribute("value").equals("spot-checking")){
								flag+=1;
								
								
							}
							if(flag==3){
								break;
							}			
								
						}
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0063 ] : spot-checking  gets selected in Selective Analysis... ",
								1,"EQ",flag==3?1:0, 1);
						
						//partial-verification
						for(WebElement e:list_1){	
							if(e.getAttribute("role")!=null &&e.getAttribute("role").equals("radio") && e.getAttribute("value").equals("partial-verification") ){
							  e.click();
							  break;
							}
					   }		
						flag = 0;
						elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
						wb= elementparser1.getElementObj();
						list_1 = new ArrayList<WebElement>();
						list_1 = ElementParser.accessParser().getListOfElements("ALL",objTable.getCellInstance(row+1,1));	
						for(WebElement e:list_1){	
							if(flag==3){
								break;
							}							
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("true") &&  e.getAttribute("value").equals("partial-verification")){
								flag+=1;
								
								
							}
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") &&  e.getAttribute("value").equals("spot-checking")){
								flag+=1;
								
								
							}
							if(e.getAttribute("aria-checked")!=null  && e.getAttribute("aria-checked").equals("false") &&  e.getAttribute("value").equals("partial-quality-analysis")){
								flag+=1;								
								
							}
						}
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0063 ] : partial-verification gets selected in Selective Analysis... ",
								1,"EQ",flag==3?1:0, 1);
						
				    }}
					 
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
	    Testplan.accessTestplan().copyTestplan("Global Test Plan","abc","OK");		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0063 ..... ",1); 
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("abc");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
		 
     }
}