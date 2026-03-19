package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F530 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Now Different columns for Contacts and address book is displayed");
		attributeMap.put("JIRA_ID", "BTN-36820");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F530");
		attributeMap.put("SVN_REVISION", "None");
	}

	public POS_GUI_F530(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		try { 
			TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F530", 1);
			
			 Navigator.navigateTo("E-mail Address Book");
			
			HashMap<String, String> mailingListInfo = new HashMap<>();
			mailingListInfo.put("name", "POS_GUI_F530_MailingList");
			mailingListInfo.put("desc", "POS_GUI_F530_MailingList description");		
			JSONObject response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
	
			String message = response.optString("message", "");
			String uid = response.optString("uid", "");
			int statusCode = response.optInt("status_code", 0);
	
			TLM.accessTLM().addReport("[TEST] Mailing list creation " + (statusCode == 200 ? "successful: " : "failed: ") + mailingListInfo.get("name")  + " | Message: " + message, statusCode == 200 ? 1 : 0
			);
			System.out.println("API Response: " + response.toString(2));
			HashMap<String, String> contactListInfo = new HashMap<>();
		    contactListInfo.put("name", "POS_GUI_F530_ContactList");
		    contactListInfo.put("email", "abc@gmail.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    TLM.accessTLM().addReport("[TEST] Contact list creation " + (statusCode == 200 ? "successful: " : "failed: ") + contactListInfo.get("name") + " | Message: " + message,
		        statusCode == 200 ? 1 : 0  );
		    
		    Navigator.navigateTo("E-mail Address Book"); 
		    
			WebElement gridMailingList  = SuiteUtility.accessSuiteUtility().getAnchorInsideDiv("gridList", mailingListInfo.get("name"));
			WebElement gridContactList = SuiteUtility.accessSuiteUtility().getAnchorInsideDiv("gridContact", contactListInfo.get("name"));
			
			TLM.accessTLM().addReport(" Two dfferent list should be displayed One for contacts and other for Mailing List. " , (gridMailingList !=null && gridMailingList.getAttribute("title").contains(mailingListInfo.get("name"))
					&& gridContactList != null  && gridContactList.getAttribute("title").contains(contactListInfo.get("name")) ) ? 1 : 0  );

		}catch (Exception e) {
            TLM.accessTLM().addReport("[ERROR] Exception during POS_GUI_F530 execution: " + e.getMessage(), 1);
            e.printStackTrace();
        }
	    
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		 try {	
			TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F530 ..... ", 1);
			String mailingListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", "POS_GUI_F530_MailingList");
			String contactListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_F530_ContactList");
			RestApiCaller.accessRestApiCaller().deleteEmailAddressBook(null);
	   
	        List<String> deleteIds = new ArrayList<>();
	        if (mailingListUID != null && !mailingListUID.isEmpty()) {
	            deleteIds.add(mailingListUID);
	        }
	        if (contactListUID != null && !contactListUID.isEmpty()) {
	            deleteIds.add(contactListUID);
	        }
	        if (deleteIds.isEmpty()) {
	            TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] No valid UIDs found for deletion.", 0      );
	            return;
	        }
	        String result = RestApiCaller.accessRestApiCaller().deleteEmailAddressBook(deleteIds);
	        TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Deletion of entries " +         (result.toLowerCase().contains("success") ? "successful." : "failed.") +
	            " | Details: " + result,
	            result.toLowerCase().contains("success") ? 1 : 0
	        );

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_F530: " + e.getMessage(), 1);
	        e.printStackTrace();
		    }
}
}
