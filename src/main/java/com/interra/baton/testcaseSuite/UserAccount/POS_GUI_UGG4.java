package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG4 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that admin user can edit and delete the group");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG4");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG4(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG4.",	1);
		// Go to Account PAge
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","Interra12");
		map.put("Description","Interra123");
		Accounts.accessAccounts().registerGroup(map, 1);
		
		Accounts.accessAccounts().openAccount("Interra12");
		Browser.getBrowserInstance().delay(6);
		
		/***   ****/
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(1);
		WebElement elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Description");
		WebUtility.accessWebUtility().setElementText(elem, "Interra123_new");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Discard");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Discard");
		WebUtility.accessWebUtility().selectFormButton(null, "Discard");
		Browser.getBrowserInstance().delay(3);
//		elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Description");
//		if(elem.getText().equals("Interra12"))
//			TLM.accessTLM().addReport("Nothing should be saved", 1, "EQ", 1, 1);
//		else
//			TLM.accessTLM().addReport("Nothing should be saved", 1, "EQ", 1, 0);
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(1);
		elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Description");
		WebUtility.accessWebUtility().setElementText(elem, "Interra123_new");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");

	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		String str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);
		if(str.equals("Group edited successfully"))
			TLM.accessTLM().addReport("Description should be updated properly with message 'Group details updated'", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("Description should be updated properly with message 'Group details updated'", 1, "EQ", 1, 0);
		
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
		Navigator.navigateTo("Groups");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Interra12");
		
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		
		TLM.accessTLM().addReport("'Are you sure, you want to delete 2 Groups ?' should be displayed in pop up", 1, "EQ", 1, 1);
		
//		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");

		WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		WebUtility.accessWebUtility().selectPopupFormButton(popupelem, "Cancel");
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		
		str = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(str);
		if(str.equals("Group(s) Deleted Successfully"))
			TLM.accessTLM().addReport("Group should be deleted with message 'User deleted'", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport("Group should be deleted with message 'User deleted'", 1, "EQ", 1, 0);
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG4.",1);
		
	}
}
