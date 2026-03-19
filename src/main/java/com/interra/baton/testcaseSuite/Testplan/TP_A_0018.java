package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import br.eti.kinoshita.testlinkjavaapi.model.TestPlan;

public class TP_A_0018 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that most recent Test Plan moves to the top followed by second most and so on..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0018");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0018 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
	
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='recentlyViewedImage']"));
		if(elem.getAttribute("class").trim().equals("deactivated")){
			elem.click();
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan1");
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
		Browser.getBrowserInstance().delay(4);
		object = null ;
		para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan2");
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
		Browser.getBrowserInstance().delay(4);
		object = null ;
		para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan3");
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
		Browser.getBrowserInstance().delay(4);
		String[] arr = new String[]{"Global Test Plan","Copied TestPlan3","Copied TestPlan2","Copied TestPlan1"};
		for (String Testplan1 : arr){
			int flag=0;
			Browser.getBrowserInstance().delay(4);
			Testplan.accessTestplan().openTestplan(Testplan1);
			Browser.getBrowserInstance().delay(4);
			Testplan.accessTestplan().gotoTestplanPage();
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			List<WebElement> list = new ArrayList<WebElement>();
			list = ElementParser.accessParser().getListOfElements("a",wb);
			System.out.println(list);
			if(list.get(0).getText().equals(Testplan1)){
				 flag+=1;
				 TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : Most recent Test Plan moves to the top ",1,"EQ",1, 1);
			}
			if(flag!=1){
				TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : Most recent Test Plan moves to the top ",1,"EQ",0, 1);
			}
//			int i=Arrays.asList(arr).indexOf(Testplan1);
//			int size=Arrays.asList(arr).size();
//			System.out.println(arr[i+1]);
//			System.out.println("List == " + list);
//			System.out.println(" list get 0 == " + list.get(0).getText());
//			if(list.get(0).getText().equals("Global Test Plan") && list.get(2).getText().equals(arr[i+1])){
//				flag+=1;
//				TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : top followed by second most",1,"EQ",1, 1);	
//				
//			}
//			if(list.get(0).getText().equals("Copied TestPlan1") && list.get(2).getText().equals(arr[i-1])){
//				flag+=1;
//				TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : top followed by second most",1,"EQ",1, 1);	
//				
//			}
//			if(!list.get(0).getText().equals("Global Test Plan") && !list.get(0).getText().equals("Copied TestPlan1") ){
//				if(list.get(2).getText().equals(arr[i-1])){
//					flag+=1;
//					TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : top followed by second most",1,"EQ",1, 1);
//				}
//				if(flag!=2){
//					  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : top followed by second most",1,"EQ",0, 1);
//				  }			
//			}
//			if(flag!=2){
//				  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0018 ] : top followed by second most",1,"EQ",0, 1);
//			  }
		}	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0018 ..... ",1);
		ArrayList<String> array = new ArrayList<String>();
		 array.add("Copied TestPlan1");
		 array.add("Copied TestPlan2");
		 array.add("Copied TestPlan3");
    	 Testplan.accessTestplan().deleteTestplan(array,"OK");

		
     }
}