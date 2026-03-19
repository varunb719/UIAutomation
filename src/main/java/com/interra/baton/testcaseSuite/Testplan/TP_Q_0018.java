
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0018 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to delete multiple vendor form Vendor database page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_Q_0018");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0018(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0018", 1);
		int flag =0;
		
		TestplanNew.accessTestplanNew().importVendorCSV("MULTIVENDOR.csv");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectCheckboxBeforeText("Anurag");
		TestplanNew.accessTestplanNew().selectCheckboxBeforeText("Akash");
		TestplanNew.accessTestplanNew().selectCheckboxBeforeText("Varun");
		
		
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("Clicking on delete button ", 1, "EQ" , SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Delete"),1);
		
		TLM.accessTLM().addReport("Clicking to cancel the deletion of vendors", 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("CANCEL_BUTTON")),1);
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Anurag']")).size()>0 &&
		Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Akash']")).size()>0 &&
		Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Varun']")).size()>0
		)
		{	flag =1;
		}
		TLM.accessTLM().addReport("VERIFICATION OF VENDOR DATA NOT GETTING DELETED ON CANCELLING THE DELETE OPERATION", 1, "EQ", flag,1);

		flag =0;
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("Clicking on delete button ", 1, "EQ" , SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete"),1);
		
		TLM.accessTLM().addReport("Clicking to accept the deletion of vendors", 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("OK_BUTTON")),1);
		
		Browser.getBrowserInstance().delay(2);
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Anurag']")).size()==0 &&
		Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Akash']")).size()==0 &&
		Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[text()='Varun']")).size()==0)
		{	flag =1;
		}
			
		TLM.accessTLM().addReport("Verification of vendor details being deleted after selection and clicking on the delete button", 1,"EQ", flag,1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0018", 1);
		TestplanNew.accessTestplanNew().clearVendorList();
	}
}
