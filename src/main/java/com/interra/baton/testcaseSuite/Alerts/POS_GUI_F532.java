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
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F532 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check sorting in both tables");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F532");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_F532(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		try { 
			TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F532", 1);
			
			 Navigator.navigateTo("E-mail Address Book");
			
			HashMap<String, String> mailingListInfo = new HashMap<>();
			mailingListInfo.put("name", "POS_GUI_F532_ABC");
			mailingListInfo.put("desc", "POS_GUI_F532_ABC description");		
			JSONObject response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
			
			mailingListInfo.put("name", "POS_GUI_F532_DEF");
			mailingListInfo.put("desc", "POS_GUI_F532_DEF description");		
	        response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
	        
	        mailingListInfo.put("name", "POS_GUI_F532_GHI");
			mailingListInfo.put("desc", "POS_GUI_F532_GHI description");		
	        response = RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
	
			String message = response.optString("message", "");
			String uid = response.optString("uid", "");
			int statusCode = response.optInt("status_code", 0);
	
			TLM.accessTLM().addReport("[TEST] Mailing list creation " + (statusCode == 200 ? "successful: " : "failed: ") + mailingListInfo.get("name")  + " | Message: " + message, statusCode == 200 ? 1 : 0
			);
			System.out.println("API Response: " + response.toString(2));
			HashMap<String, String> contactListInfo = new HashMap<>();
		    contactListInfo.put("name", "POS_GUI_F532_ABC");
		    contactListInfo.put("email", "abc@test.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    contactListInfo.put("name", "POS_GUI_F532_DEF");
		    contactListInfo.put("email", "abc@test.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    contactListInfo.put("name", "POS_GUI_F532_GHI");
		    contactListInfo.put("email", "abc@test.com");	  
		    response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
		    
		    TLM.accessTLM().addReport("[TEST] Contact list creation " + (statusCode == 200 ? "successful: " : "failed: ") + contactListInfo.get("name") + " | Message: " + message,
		        statusCode == 200 ? 1 : 0  );
		    
		 
		    
		    Navigator.navigateTo("E-mail Address Book");
	        Browser.getBrowserInstance().delay(4);

	        // Step 5️⃣: Validate Sorting for Mailing Lists Table
	        TLM.accessTLM().addReport("---- VALIDATING SORTING ON MAILING LIST TABLE ----", 1);
	        this.validateGridSorting("gridList", "Name");
	        this.validateGridSorting("gridList", "Contacts");

	        // Step 6️⃣: Validate Sorting for Email Address Table
	        TLM.accessTLM().addReport("---- VALIDATING SORTING ON EMAIL ADDRESS TABLE ----", 1);
	        this.validateGridSorting("gridContact", "Name");
	        this.validateGridSorting("gridContact", "E-mail");

	       // TLM.accessTLM().addReport("[TEST RESULT] Sorting validation completed successfully for both tables.", 1);

		    
		   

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
	        this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F532 ..... ", 1);

	        // Step 1️⃣: Define the lists you created in executeTestcase()
	        String[] mailingNames = {"POS_GUI_F532_ABC", "POS_GUI_F532_DEF", "POS_GUI_F532_GHI"};
	        String[] contactNames = {"POS_GUI_F532_ABC", "POS_GUI_F532_DEF", "POS_GUI_F532_GHI"};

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
	        TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_F532: " + e.getMessage(), 3);
	        e.printStackTrace();
	    }
	}
	public void validateGridSorting(String gridAttachPoint, String columnLabel) {
	    try {
	        WebDriver driver = Browser.getBrowserInstance().getDriverInstance();

	        
	        String headerXpath = "//div[@data-dojo-attach-point='" + gridAttachPoint + "']//th[contains(.,'" + columnLabel + "')]";
	        String rowXpath = "//div[@data-dojo-attach-point='" + gridAttachPoint + "']//table//a";

	        WebElement header = driver.findElement(By.xpath(headerXpath));

	        // 🔹 We'll validate BOTH directions
	        for (int i = 0; i < 2; i++) {
	            // Step 1️⃣ Click header to trigger sorting
	            header.click();
	            Browser.getBrowserInstance().delay(2);

	            // Step 2️⃣ Determine sorting order
	            String classAttr = header.getAttribute("class");
	            String sortOrder = classAttr.contains("dgrid-sort-down") ? "descending" : "ascending";
	            TLM.accessTLM().addReport("[SORT] Sorting order detected as: " + sortOrder + " for column '" + columnLabel + "'", 1);

	            // Step 3️⃣ Get all visible rows from the grid
	            List<WebElement> cellElements = driver.findElements(By.xpath(rowXpath));
	            List<String> uiValues = new ArrayList<>();

	            for (WebElement el : cellElements) {
	                String text = el.getText().trim();
	                if (!text.isEmpty()) uiValues.add(text);
	            }

	            if (uiValues.isEmpty()) {
	                TLM.accessTLM().addReport("[SORT] No data found in grid '" + gridAttachPoint + "'", 0);
	                return;
	            }

	            // Step 4️⃣ Build golden sorted list (expected order)
	            List<String> goldenValues = new ArrayList<>(uiValues);
	            goldenValues.sort(String::compareToIgnoreCase);
	            if (sortOrder.equals("descending")) Collections.reverse(goldenValues);

	            // Step 5️⃣ Compare lists
	            boolean isMatch = uiValues.equals(goldenValues);
	            TLM.accessTLM().addReport(
	                "[VALIDATION] Sorting validation for '" + columnLabel + "' (" + sortOrder + ") → " + (isMatch ? "PASSED" : "FAILED") +
	                "\nExpected: " + goldenValues + "\nActual: " + uiValues,
	                isMatch ? 1 : 0
	            );

	            // Step 6️⃣ Wait before next check
	            Browser.getBrowserInstance().delay(1);
	        }

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("[ERROR] Exception in validateGridSorting (" + columnLabel + "): " + e.getMessage(), 3);
	        e.printStackTrace();
	    }
	}


}
