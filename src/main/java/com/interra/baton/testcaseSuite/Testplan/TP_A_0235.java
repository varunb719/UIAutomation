package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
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

public class TP_A_0235 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that to remove a setting � Button is Used>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0235");
		attributeMap.put("SVN_REVISION", "74675");
	}

	public TP_A_0235 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0235", 1);
		/******** Go to testplan page. ***********/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("TP_A_0557");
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
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0557 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		
		
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("TP_A_0557");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Black Frames","Silence");
			
		/********Verify New check combination added ***********/
		
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getText()!=null && elem.getText().equals("Black Frames occurs")) {
				flag++;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :"+ elem.getText()+ "found", 1, "EQ",
						1, 1);
			}
			if(elem.getText()!=null && elem.getText().equals("Silence")){
				flag++;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :"+ elem.getText()+ "found", 1, "EQ",
						1, 1);
			}
			if(flag==2){
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :combnation has been created", 1, "EQ",
				flag ==2?1:0, 1);
		
		/********TP_A_0235 Delete the check combination deleted ***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("src")!=null && elem.getAttribute("src").contains("delete_dark_color.png")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on the delete icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(1);
		flag = 1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("src")!=null && elem.getAttribute("src").contains("delete_dark_color.png")) {
				flag=0;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :combination has been deleted", 1, "EQ",
				flag ==1?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0557, TP_A_0235", 1);
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0557");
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
