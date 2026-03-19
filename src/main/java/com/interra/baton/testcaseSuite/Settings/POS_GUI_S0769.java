package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0769 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Mailing List can be edited and should be displayed Properly");
		attributeMap.put("JIRA_ID", "BTN-34841");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0769");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_S0769(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0769", 1);
		Navigator.navigateTo("E-mail Address Book");
		
		List<Map<String, String>> mailList = Configuration.accessConfiguration().getMailList();
		String firstMail   =  mailList.get(0).get("User");
		String secondMail  =  mailList.get(1).get("User");
		String thirdMail  =   mailList.get(2).get("User");
		
		HashMap<String, String> contactListInfo = new HashMap<>();
	    contactListInfo.put("name", "POS_GUI_S0769_ABC");
	    contactListInfo.put("email", firstMail);	  
	    JSONObject response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
	    
	    contactListInfo.put("name", "POS_GUI_S0769_DEF");
	    contactListInfo.put("email", secondMail);	  
	    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
	    
	    contactListInfo.put("name", "POS_GUI_S0769_GHI");
	    contactListInfo.put("email", thirdMail);	  
	    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);    
	    
	    HashMap<String, String> mailingListInfo = new HashMap<>();
	    String contactUid = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0769_ABC");
	    String contactUid_POS_GUI_S0769_DEF = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0769_DEF");
	    if (contactUid == null) {
	        TLM.accessTLM().addReport("[TEST] Contact UID not found!", 0);
	    } else {	        
	        mailingListInfo.put("contact_list", contactUid + ","+contactUid_POS_GUI_S0769_DEF);
	      
	    }
		mailingListInfo.put("name", "POS_GUI_S0769_ABC");
		mailingListInfo.put("desc", "POS_GUI_S0769_ABC description");		
		response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
		
		String mailingListUid = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", "POS_GUI_S0769_ABC");
		
		String contactUid_POS_GUI_S0769_GHI = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0769_GHI");

		// Add new contact UID to existing mailing list
		RestApiCaller.accessRestApiCaller().updateMailingList_AddContact(mailingListUid, contactUid_POS_GUI_S0769_GHI);		
		
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		String mailListId = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", "POS_GUI_S0769_ABC");
		//String contactUid_POS_GUI_S0769_DEF = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0769_DEF");
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
	    String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","POS_GUI_S0769");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert", mailListId + "," + contactUid_POS_GUI_S0769_DEF);
		alertInfo.put("Using Template","New Template");		
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		
		Alerts.accessAlerts().addAlerts(page, alertInfo);	

		HashMap<String, String> firstMailConfig  = new HashMap<>(mailList.get(0));
		HashMap<String, String> secondMailConfig = new HashMap<>(mailList.get(1));
		HashMap<String, String> thirdMailConfig = new HashMap<>(mailList.get(2));

		// ***** Validate FIRST mail *****
		int firstCount = SuiteUtility.accessSuiteUtility().getNumberOfMails(firstMailConfig);
		int secondCount = SuiteUtility.accessSuiteUtility().getNumberOfMails(secondMailConfig);
		int thirdCount = SuiteUtility.accessSuiteUtility().getNumberOfMails(thirdMailConfig);
				
		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+"MP3" +  File.separator+ "Err_Omkara.mp3";
		taskMap.put("media_file", path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Audio Test Plan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
       
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(20);
		
		Map<String, String> firstMailData = SuiteUtility.accessSuiteUtility().getMailContents(firstMailConfig, firstCount);
		boolean firstMailOK = firstMailData.get("Subject").trim().equals("Task is Completed");
		TLM.accessTLM().addReport( "[REPORT | Testcase] : FIRST email recipient got correct subject - Task is completed",  1, "EQ", firstMailOK ? 1 : 0, 1);
		
		
		Map<String, String> secondMailData = SuiteUtility.accessSuiteUtility().getMailContents(secondMailConfig, secondCount);
		boolean secondMailOK = firstMailData.get("Subject").trim().equals("Task is Completed");
		TLM.accessTLM().addReport( "[REPORT | Testcase] : Second email recipient got correct subject - Task is completed",  1, "EQ", secondMailOK ? 1 : 0, 1);
		
		Map<String, String> thirdMailData = SuiteUtility.accessSuiteUtility().getMailContents(secondMailConfig, secondCount);
		boolean thirdMailOK = firstMailData.get("Subject").trim().equals("Task is Completed");
		TLM.accessTLM().addReport( "[REPORT | Testcase] : Third email recipient got correct subject - Task is completed",  1, "EQ", thirdMailOK ? 1 : 0, 1);
		
	
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0769.", 1);
		try {
			RestApiCaller.accessRestApiCaller().deleteSingleAlert("POS_GUI_S0769", "ok");
			 String[] mailingNames = {"POS_GUI_S0769_ABC"};
	        String[] contactNames ={"POS_GUI_S0769_ABC", "POS_GUI_S0769_DEF","POS_GUI_S0769_GHI"};
	        List<String> deleteIds = new ArrayList<>();		       
	        for (String name : mailingNames) {
	            String mailingListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", name);
	            if (mailingListUID != null && !mailingListUID.isEmpty()) {
	                deleteIds.add(mailingListUID);
	                TLM.accessTLM().addReport("[CLEANUP] Found mailing list UID for " + name + " → " + mailingListUID, 1);
	            } else {
	                TLM.accessTLM().addReport("[CLEANUP] No UID found for mailing list: " + name, 2);
	            }
	        }	      
	        for (String name : contactNames) {
	            String contactListUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", name);
	            if (contactListUID != null && !contactListUID.isEmpty()) {
	                deleteIds.add(contactListUID);
	                TLM.accessTLM().addReport("[CLEANUP] Found contact UID for " + name + " → " + contactListUID, 1);
	            } else {
	                TLM.accessTLM().addReport("[CLEANUP] No UID found for contact: " + name, 2);
	            }
	        }
	        if (deleteIds.isEmpty()) {
	            TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] No valid UIDs found for deletion.", 0);
	            return;
	        }

	        String result = RestApiCaller.accessRestApiCaller().deleteEmailAddressBook(deleteIds);
	        boolean success = result.toLowerCase().contains("success");

	        // Step 6️⃣: Log final result
	        TLM.accessTLM().addReport(
	            "[ EmailAddressBookREST | cleanState ] Deletion of entries " +
	            (success ? "successful." : "failed.") + " | Details: " + result,
	            success ? 1 : 0
	        );
		

		    } catch (Exception e) {
		        TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_S0769: " + e.getMessage(), 0);
		        e.printStackTrace();
		    }
		}
			
		
	
}

