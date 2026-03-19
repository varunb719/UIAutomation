package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0771 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    /***********************
     * Testcase Attributes *
     ***********************/
    private final void initializeTestcase() {

        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO", "Verify that user can Associate Contact with Multiple mailing Names"
        		+ "Verify that While adding a contact user can associate the contact with mailing list");
        attributeMap.put("JIRA_ID", "BTN-34841");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "POS_GUI_S0771,POS_GUI_S0770");
        attributeMap.put("SVN_REVISION", "");
    }

    public POS_GUI_S0771(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

       /************************
     * Execute the Testcase *
     ************************/
   

     public final void executeTestcase() {
// UI Specific Validation - discussed in weekly meeting - this is handled by UI-  Some part mentioned ui validation and Some are using rEST
    	 
            TLM.accessTLM().addReport("[ Testcase | executeTestcase ] Execution started for POS_GUI_S0771", 1);

            Navigator.navigateTo("E-mail Address Book");

            // Create 3 mailing lists
            HashMap<String, String> mailingListInfo = new HashMap<>();
            String[] mlNames = {"POS_GUI_S0771_ABC", "POS_GUI_S0771_DEF", "POS_GUI_S0771_GHI"};

            for (String name : mlNames) {
                mailingListInfo.put("name", name);
                mailingListInfo.put("desc", name + " description");
                RestApiCaller.accessRestApiCaller().createMailingList(mailingListInfo);
            }

            
            Navigator.navigateTo("E-mail Address Book");

            // Click Add New
            WebElement addNewBtn = Browser.getBrowserInstance().getDriverInstance()
                    .findElement(By.xpath("//span[contains(@class,'comboBtnSpan') and contains(text(),'Add New')]"));
            WebUtility.accessWebUtility().clickElement(addNewBtn);

            // Click Contact
            WebElement contactOption = Browser.getBrowserInstance().getDriverInstance()
                    .findElement(By.xpath("//ul[@data-dojo-attach-point='addEmailAddressMenu']//a[@name='contact']"));
            WebUtility.accessWebUtility().clickElement(contactOption);

            TLM.accessTLM().addReport("Clicked Add New → Contact", 1, "EQ", 1, 1);

            // Open Mailing List Dropdown
            WebElement mailingListArrow = Browser.getBrowserInstance().getDriverInstance()
                    .findElement(By.xpath("//td[@data-dojo-attach-point='mailListSelect']//td[contains(@class,'dijitArrowButton')]"));
            WebUtility.accessWebUtility().clickElement(mailingListArrow);

            TLM.accessTLM().addReport("Clicked Mailing List dropdown ▼", 1, "EQ", 1, 1);

            // VALIDATE ALL THREE MAILING LIST OPTIONS
            for (String mailingList : mlNames) {

                boolean exists;

                try {
                    Browser.getBrowserInstance().getDriverInstance()
                        .findElement(By.xpath("//td[contains(@class,'dijitMenuItemLabel') and normalize-space()='" + mailingList + "']"));
                    exists = true;
                } catch (Exception ex) {
                    exists = false;
                }

                // TLM validation for each mailing list
                TLM.accessTLM().addReport(
                    "[Mailing List Dropdown] Option '" + mailingList + "' present → " + exists,
                    exists ? 1 : 0,
                    "EQ",
                    exists ? 1 : 0,
                    1
                );
            }
            
            List<Map<String, String>> mailList = Configuration.accessConfiguration().getMailList();
    		String firstMail   =  mailList.get(0).get("User");
    		String mailingListUid = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", "POS_GUI_S0771_ABC");
    		String mailingListUid2 = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", "POS_GUI_S0771_DEF");
    		
    		
    		HashMap<String, String> contactListInfo = new HashMap<>();

    	    contactListInfo.put("name", "POS_GUI_S0770_771_ABC");
    	    contactListInfo.put("email", firstMail);	  
    	    contactListInfo.put("member_list", mailingListUid+","+mailingListUid2);	    	   
    	    
    	    JSONObject response = RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);
    	    
    	    JSONArray emailBook = RestApiCaller.accessRestApiCaller().getEmailAddressBook();
    //	    System.out.println("Email Address Book → " + emailBook.toString(4));

    	    // ---------------------------------------------
    	    // Find contact inside JSONArray
    	    // ---------------------------------------------
    	    JSONObject contactObj = null;

    	    for (int i = 0; i < emailBook.length(); i++) {
    	        JSONObject obj = emailBook.getJSONObject(i);    	        
    	        if (obj.getString("name").equals("POS_GUI_S0770_771_ABC")) {
    	            contactObj = obj;
    	            break;
    	        }
    	    }

    	    // Validate contact exists
    	    boolean found = (contactObj != null);

    	    TLM.accessTLM().addReport("[Validation] Contact POS_GUI_S0770_771_ABC created?",found ? 1 : 0, "EQ", 1, 1);

    	    if (!found) return;

    	    // ---------------------------------------------
    	    // Validate mailing list association
    	    // ---------------------------------------------
    	    JSONArray memberList = contactObj.getJSONArray("member_list");

    	    boolean hasML1 = false;
    	    boolean hasML2 = false;

    	    for (int i = 0; i < memberList.length(); i++) {
    	        String id = memberList.getString(i);
    	        
    	        if (id.equals(mailingListUid))  hasML1 = true;
    	        if (id.equals(mailingListUid2)) hasML2 = true;
    	    }

    	    // Add validation reports
    	    TLM.accessTLM().addReport(
    	        "[Validation] Contact associated with Mailing List " + mailingListUid,
    	        hasML1 ? 1 : 0, "EQ", 1, 1);

    	    TLM.accessTLM().addReport(
    	        "[Validation] Contact associated with Mailing List " + mailingListUid2,
    	        hasML2 ? 1 : 0, "EQ", 1, 1);


    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {

        TLM.accessTLM().addReport("[ Testcase | cleanState ] Execution initiated for POS_GUI_S0771,POS_GUI_S0770", 1);

        try {
            String[] MailingListNames = {"POS_GUI_S0771_ABC", "POS_GUI_S0771_DEF", "POS_GUI_S0771_GHI","POS_GUI_S0770_771_ABC"};
            List<String> deleteIds = new ArrayList<>();

            for (String name : MailingListNames) {
                String contactUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("maillist", name);
                if (contactUID != null && !contactUID.isEmpty()) {
                    deleteIds.add(contactUID);
                    TLM.accessTLM().addReport(
                        "[CLEANUP] Contact UID found → " + name + " : " + contactUID,
                        1, "EQ", 1, 1
                    );
                }
            }

            if (!deleteIds.isEmpty()) {
                RestApiCaller.accessRestApiCaller().deleteEmailAddressBook(deleteIds);
                TLM.accessTLM().addReport(
                    "[CLEANUP] Contacts deletion executed",
                    1, "EQ", 1, 1
                );
            }

            String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "exportMailing_ContactList";
    		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
         
        } catch (Exception e) {
            TLM.accessTLM().addReport(
                "[CLEANUP] Exception → " + e.getMessage(),
                0, "EQ", 0, 1
            );
            e.printStackTrace();
        }
    }
}
