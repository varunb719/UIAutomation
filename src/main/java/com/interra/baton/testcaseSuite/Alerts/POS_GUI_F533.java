package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F533 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify thatAdd to Mailing List option should be displayed disabled if no Mailing list is registered and Error should be reported in Case no Mailing list is selected");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F533");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_F533(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		
//		BTN-3884 :  Bug Related	POS_GUI_F533	Verify thatAdd to Mailing List option should be displayed disabled if no Mailing list is registered and Error should be reported in Case no Mailing list is selected	"Pre-requisite : 
//1) Some Contacts are already present in Address Book
//2) Mailing List should not be registered.
//
//Steps :
//1) Go to planner | Alerts| Email Address Book
//2) Check Email Address and Mailing List only Contacts should be added and Mailing list should not be present
//3) Now Select Some Email Address And check ""Add to Mailing List"" button.
//4) Now Register Some Mailing List and Select Email Address Again
//5) Click on Add to Mailing List Button
//6)Do not Select any Mailing List and Click on OK"	"At Step 3 : Add to Mailing List Option Should be Disabled.
//At Step 6 : Error ""Please select Valid Mailing List"" should be reported."				Win,Mac	Manual	P2		BTN-36820	Aditya																						
		try { 
			TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F533", 1);
			
		
			
			HashMap<String, String> contactListInfo = new HashMap<>();
		    contactListInfo.put("name", "POS_GUI_F533_ABC");
		    contactListInfo.put("email", "abc@test.com");	  
		    JSONObject response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    
		    String message = response.optString("message", "");
			String uid = response.optString("uid", "");
			int statusCode = response.optInt("status_code", 0);
	
		    contactListInfo.put("name", "POS_GUI_F533_DEF");
		    contactListInfo.put("email", "abc1@test.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    contactListInfo.put("name", "POS_GUI_F533_GHI");
		    contactListInfo.put("email", "abc2@test.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    TLM.accessTLM().addReport("[TEST] Contact list creation " + (statusCode == 200 ? "successful: " : "failed: ") + 
		    		contactListInfo.get("name") + " | Message: " + message,
		        statusCode == 200 ? 1 : 0  );
		    
		    SuiteUtility.accessSuiteUtility().waitForPageLoading();
			
		    Browser.getBrowserInstance().delay(4);
		    Navigator.navigateTo("E-mail Address Book");
	        Browser.getBrowserInstance().delay(4);
	        
			WebElement gridContactList = SuiteUtility.accessSuiteUtility().getAnchorInsideDiv("gridContact", contactListInfo.get("name"));
			
			TLM.accessTLM().addReport(" Contact should be displayed One for contacts . " , gridContactList != null  && 
					gridContactList.getAttribute("title").contains(contactListInfo.get("name"))  ? 1 : 0  );
			
			
			 WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("POS_GUI_F533_ABC"));
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("POS_GUI_F533_DEF"));
			
		   WebElement btn = SuiteUtility.accessSuiteUtility().getButtonDOJOAttachPoint("addToCLSelected");
		    if (btn != null) {
		        String cls = btn.getAttribute("class");
		        int status = cls.contains("Disabled") ? 1 : 0;
		        TLM.accessTLM().addReport("Add to Mailing Lists button " +  (status == 1 ? "disabled" : "enabled"), status);
		    } else {
		        objBrowser.objTLM.addReport("Button not found", 0);
		    }
		  
	        
	        // add mailisng list disable pending
	      
	        HashMap<String, String> mailingListInfo = new HashMap<>();
			mailingListInfo.put("name", "POS_GUI_F533_ABC");
			mailingListInfo.put("desc", "POS_GUI_F532_ABC description");		
			response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
			
			mailingListInfo.put("name", "POS_GUI_F532_DEF");
			mailingListInfo.put("desc", "POS_GUI_F532_DEF description");		
	        response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
	        
	        
	        WebUtility.accessWebUtility().refreshBrowser();
		    SuiteUtility.accessSuiteUtility().waitForPageLoading();
			
	        WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("POS_GUI_F533_GHI"));
			
	        Browser.getBrowserInstance().delay(4);
	        
	        btn = SuiteUtility.accessSuiteUtility().getButtonDOJOAttachPoint("addToCLSelected");
		    if (btn != null) {
		        String cls = btn.getAttribute("class");
		        int status = cls.contains("Enabled") ? 1 : 0;
		        TLM.accessTLM().addReport("Add to Mailing Lists button " +  (status == 1 ? "enabled" : "desabled"), status);
		    } else {
		        objBrowser.objTLM.addReport("Button not found", 0);
		    }
			

		}catch (Exception e) {
            TLM.accessTLM().addReport("[ERROR] Exception during POS_GUI_F530 execution: " + e.getMessage(), 3);
            e.printStackTrace();
        }
	    
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
	    try {
	    	TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F533 ..... ", 1);
	    	  // Step 1️⃣: Define the lists you created in executeTestcase()
	        String[] mailingNames = {"POS_GUI_F533_ABC", "POS_GUI_F532_DEF"};
	        String[] contactNames = {"POS_GUI_F533_ABC", "POS_GUI_F533_DEF", "POS_GUI_F533_GHI"};

	        List<String> deleteIds = new ArrayList<>();

	        // Step 2️⃣: Get UIDs for Mailing Lists
	        for (String name : mailingNames) {
	            String mailingListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", name);
	            if (mailingListUID != null && !mailingListUID.isEmpty()) {
	                deleteIds.add(mailingListUID);
	                TLM.accessTLM().addReport("[CLEANUP] Found mailing list UID for " + name + " → " + mailingListUID, 1);
	            } else {
	                TLM.accessTLM().addReport("[CLEANUP] No UID found for mailing list: " + name, 2);
	            }
	        }

	        // Step 3️⃣: Get UIDs for Contact Lists
	        for (String name : contactNames) {
	            String contactListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", name);
	            if (contactListUID != null && !contactListUID.isEmpty()) {
	                deleteIds.add(contactListUID);
	                TLM.accessTLM().addReport("[CLEANUP] Found contact UID for " + name + " → " + contactListUID, 1);
	            } else {
	                TLM.accessTLM().addReport("[CLEANUP] No UID found for contact: " + name, 2);
	            }
	        }

	        // Step 4️⃣: Validate collected IDs
	        if (deleteIds.isEmpty()) {
	            TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] No valid UIDs found for deletion.", 0);
	            return;
	        }

	        // Step 5️⃣: Perform deletion using REST API
	        String result = RestApiCaller.accessRestApiCaller().deleteEmailAddressBook(deleteIds);
	        boolean success = result.toLowerCase().contains("success");

	        // Step 6️⃣: Log final result
	        TLM.accessTLM().addReport(
	            "[ EmailAddressBookREST | cleanState ] Deletion of entries " +
	            (success ? "successful." : "failed.") + " | Details: " + result,
	            success ? 1 : 0
	        );



	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_F533: " + e.getMessage(), 3);
	        e.printStackTrace();
	    }
	}
	


}
