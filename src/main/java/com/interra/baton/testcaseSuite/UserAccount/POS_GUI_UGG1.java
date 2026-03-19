package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a Group should not be registered if mandatory field is left Blank,"
				+ "Verify that admin user can add a Group successfully"
				+ "Verify that admin user can add a Group successfully without description");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG1,POS_GUI_UGG2,POS_GUI_UGG3");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG1.",	1);
		
		

		
		// Go to Account PAge
		Accounts.accessAccounts().gotoAccountsPage();
		
		/* Go to Setup-> Accounts-> Groups  */
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
		Browser.getBrowserInstance().delay(3);
		
		/* Click on “Add Group” button. */
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Group");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Group");
		
		/* Don't enter the text in 'Name' */
		/* Click on “Add Group” button */
		
	//	WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTag("registerGroup"));
	//	WebUtility.accessWebUtility().selectFormButton(null, "Add Group");
		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		//WebUtility.accessWebUtility().selectFormButton(webelementpop, "Add");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,	"registerGroup");
		TLM.accessTLM().addReport("Mandatory field which is left blank an Alert Icon with message “This value is required.” should be displayed and "
				+ "group should not be registered", 1, "EQ", 1, SuiteUtility.accessSuiteUtility().verifyToolTipText("This value is required."));
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		/*** POS_GUI_UGG2 starts here ***/
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Interra12");
		map.put("Description","Interra123");
		Accounts.accessAccounts().registerGroup(map, 1);;
		
		String str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(str.equals("Group Added successfully")) {
			TLM.accessTLM().addReport("Toaster Message Showing )", 1, "EQ", 1, 1);
		}
		else {
			TLM.accessTLM().addReport("Toaster Message Showing )", 1, "EQ", 1, 0);
		}
		ArrayList<String> list = new ArrayList<String>();
		List<WebElement> elm = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//th[@role='columnheader']"));

		for(WebElement elem : elm){
			list.add(elem.getText());
		}
		System.out.println(str);
	//	System.out.println(list);
		if( list.contains("Baton Groups") && list.contains("Description") && list.contains("Users"))
			TLM.accessTLM().addReport("No Error should be reported and Group Should be added successfully."
					+ "And with 3 columns (Baton Groups, Description and Users)", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("No Error should be reported and Group Should be added successfully."
					+ "And with 3 columns (Baton Groups, Description and Users)", 1, "EQ", 1, 0);
		
		
		
		/*** POS_GUI_UGG3 starts here ***/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Group");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Group");
		
		WebElement InputElement  = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Name *");
		WebUtility.accessWebUtility().setElementText(InputElement, "Interra2");
		WebElement webelementpop1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		//WebUtility.accessWebUtility().selectFormButton(webelementpop, "Add");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop1,	"registerGroup");
		
		str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);
		if(str.equals("Group Added successfully"))
			TLM.accessTLM().addReport(" No Error should be reported and Group Should be added successfully.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" No Error should be reported and Group Should be added successfully.", 1, "EQ", 1, 0);
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG1.",1);
		String [] group = {"Interra12","Interra2"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
	}
}
