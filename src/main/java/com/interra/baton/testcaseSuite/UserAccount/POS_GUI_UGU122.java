package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU122 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check Getting Data with API for Tasks that are scheduled with permission denied Test plan with non Admin user - Tasks details should be present  ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "21");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU122");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU122(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU122.",	1);
		/*
		1. Deny access to a test plan for a Non Admin user.
		2. Use the Baton API to retrieve task data.
		3. Verify the response data.
		*/
		
		
	
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().createUserInGroup("POS_GUI_UGU122", "TestPlan_rights");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);

				
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU122");
		
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");

		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext("AllFormatTestPlan", "Allowed");
		Browser.getBrowserInstance().delay(5);
		
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		
	   
		
		//RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(id, null);
		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+ File.separator+ "MXF"+ File.separator+ "10 minutes.mxf";
		taskMap.put("media_file", path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "AllFormatTestPlan");
        taskMap.put("needed_cores", "4");
		//RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
        Object result = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
        String id = null;
     // Check if the result is an instance of ArrayList and extract the 'id' as a String
	     if (result instanceof ArrayList) {
	         ArrayList<Object> idList = (ArrayList<Object>) result;
	         
	         // Assuming the elements in idList are maps, extract the 'id' field as a String
	         if (!idList.isEmpty()) {
	             // Get the first element of the list, which is a Map
	             Object firstItem = idList.get(0);
	             
	            //  Check if the first item is an instance of Map (assuming the format is Map<String, Object>)
	             if (firstItem instanceof Map) {
	                 Map<String, Object> itemMap = (Map<String, Object>) firstItem;
	                 
	                 // Extract the 'id' field as a String
	                  id = (String) itemMap.get("id");
	                 System.out.println("Extracted ID: " + id);
	             } else {
	                 System.out.println("First item is not a map.");
	             }
	         } else {
	             System.out.println("No items in the response.");
	         }
	     } else {
	         System.out.println("The result is not an ArrayList.");
	     }
	
	    Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU122", "POS_GUI_UGU122", 1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("POS_GUI_UGU122", "POS_GUI_UGU122");
		result = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(id, token);

        // Check if the result is a Map (which is common for JSON objects)
        if (result instanceof Map) {
            Map<String, Object> dataMap = (Map<String, Object>) result;
            boolean valueIsCorrect = dataMap.containsKey("testplan") && "AllFormatTestPlan".equals(dataMap.get("testplan"));

            // Pass or fail based on the check
            if (valueIsCorrect) {
                System.out.println("Pass: The key 'testplan' exists and its value is 'AllFormatTestPlan'.");
                TLM.accessTLM().addReport("[UserAccount | Testcase] : Testplan key and AllFormatTestPlan value is available in Task Response Data.", 1, "EQ", 1, 1);
            } else {
                System.out.println("Fail: The key 'testplan' does not exist or its value is not 'AllFormatTestPlan'.");
                TLM.accessTLM().addReport("[UserAccount | Testcase] : Testplan key and AllFormatTestPlan value is NOT available in Task Response Data.", 1, "EQ", 0, 1);
            }

            // Print out all the data or process it as needed
            for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                System.out.println("Key: " + key + ", Value: " + value);
            }
        } else {
            System.out.println("The result is not a Map.");
        }
        
         result =  RestApiCaller.accessRestApiCaller().getListOfAllTestplan("", null);
         Browser.getBrowserInstance().delay(5);
         
         if (result instanceof List) {
        	    List<?> resultList = (List<?>) result;  // Cast result to List of unknown type

        	    // Iterate through the list and check if the name is "AllFormatTestPlan"
        	    boolean found = false;
        	    for (Object item : resultList) {
        	        if (item instanceof Map) {
        	            Map<String, Object> map = (Map<String, Object>) item; // Cast item to Map
        	            if (map.containsKey("name") && "AllFormatTestPlan".equals(map.get("name"))) {
        	                found = true;
        	                break; // Exit the loop if we find the item
        	            }
        	        }
        	    }

        	    // Report based on whether "AllFormatTestPlan" was found
        	    if (found) {
        	        System.out.println("Pass: 'AllFormatTestPlan' exists in the result.");
        	        TLM.accessTLM().addReport("[ TestplanREST ] 'AllFormatTestPlan' exists in the result.", 1);
        	    } else {
        	        System.out.println("Fail: 'AllFormatTestPlan' does not exist in the result.");
        	        TLM.accessTLM().addReport("[ TestplanREST ] 'AllFormatTestPlan' does not exist in the result.", 0);
        	    }
        	} else {
        	    // If result is not a List, print an error message or handle appropriately
        	    System.out.println("Error: The result is not a List.");
        	    TLM.accessTLM().addReport("[ TestplanREST ] The result is not a List.", 0);
        	}
//        if(Testplan.accessTestplan().isTestplanExists("AllFormatTestPlan")) {
//        	TLM.accessTLM().addReport("[UserAccount | Testcase] : Denied TP should not display in ", 1, "EQ", 0, 1);
//        }
//        else{
//        	TLM.accessTLM().addReport("[UserAccount | Testcase] : Testplan key and AllFormatTestPlan value is NOT available in Task Response Data.", 1, "EQ", 1, 1);
//        }
    
      
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU120.",1);
		
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		String [] account1 = {"POS_GUI_UGU122"};
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
		
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);
		
		
		
		
    }
	
	

}
