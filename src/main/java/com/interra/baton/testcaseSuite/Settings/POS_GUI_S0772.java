package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0772 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private final void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "Verify that option to import contact has been added"
        		+ "verify that delmiters are support as ,,:,;,");
        attributeMap.put("JIRA_ID", "BTN-34841");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "POS_GUI_S0772,POS_GUI_S0774");
        attributeMap.put("SVN_REVISION", "");
    }

    public POS_GUI_S0772(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    public final void executeTestcase() {
        try {
        	
        	// Discussed this tc with aditya and show him to merge these two test case for import and delmiters check
          
            Navigator.navigateTo("E-mail Address Book");
            SuiteUtility.accessSuiteUtility().waitForPageLoading();

            /***************************************
             CREATE MAILING LISTS
             ***************************************/
            String ML1 = "POS_GUI_S0772_ABC";
            String ML2 = "POS_GUI_S0772_DEF";

            HashMap<String, String> mlInfo = new HashMap<>();

            mlInfo.put("name", ML1);
            mlInfo.put("desc", ML1 + " description");
           RestApiCaller.accessRestApiCaller().createMailingList(mlInfo);

            mlInfo.put("name", ML2);
            mlInfo.put("desc", ML2 + " description");
            RestApiCaller.accessRestApiCaller().createMailingList(mlInfo);

            /***************************************
             FILE PATH SETUP
             ***************************************/
            String base = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
                    + "batonDump" + File.separator + "EmailAlertTemplate" + File.separator;

            String file1 = base + "EmailContact1.csv";
            String file2 = base + "EmailContact2.csv";
            String file3 = base + "EmailContact3.csv";
            String file4 = base + "EmailContact4.csv";

            /***************************************
             IMPORT OPERATIONS
             ***************************************/
            List<String> listML1 = new ArrayList<>();
            listML1.add(ML1);

            List<String> listML2 = new ArrayList<>();
            listML2.add(ML2);

            Alerts.accessAlerts().importContact(file1, "Whitespace", listML1);
            Alerts.accessAlerts().importContact(file2, "Semi-colon (;)", listML2);
            Alerts.accessAlerts().importContact(file3, "Colon (:)", listML2);
            Alerts.accessAlerts().importContact(file4, "Comma (,)", listML1);

            Browser.getBrowserInstance().delay(2);
            Navigator.navigateTo("E-mail Address Book");
            Browser.getBrowserInstance().delay(2);
                    
            
           TLM.accessTLM().addReport("[VALIDATION] Validating first contact from all CSV files", 1);

           List<String> csvFiles = List.of(file1, file2, file3, file4);

           for (String csvFile : csvFiles) {

               // Read only first line
               String line = readFileAsList(csvFile).get(0);

               // Split by space, comma, colon or semicolon
               String[] tokens = line.trim().split("[\\s,;:]+");

               String contactName = tokens[0];
               String email = tokens[1];

               // Validate only required emails
               if (email.equals("btn_mailList1@nda.interrasystems.com")
                   || email.equals("btn_mailList2@nda.interrasystems.com") ||  email.equals("btn_mailList3@nda.interrasystems.com") 
                   ||  email.equals("btn_mailList4@nda.interrasystems.com")) {

                   WebElement contactRow =
                           SuiteUtility.accessSuiteUtility().getAnchorInsideDiv("gridContact", contactName);

                   WebElement emailSpan =
                           SuiteUtility.accessSuiteUtility().getSpanElementText(email);

                   boolean exists = contactRow != null && emailSpan != null;

                   TLM.accessTLM().addReport("[VALIDATION] Contact & Email exists → " + contactName + " | " + email,1,"EQ", exists ? 1 : 0,1);
               }
           }
        } catch (Exception e) {
            TLM.accessTLM().addReport("[TC S0772] Exception: " + e.getMessage(), 0);
            e.printStackTrace();
        }
    }

      /***************************************
     CLEAN STATE
     ***************************************/
    
    private List<String> readFileAsList(String filePath) throws Exception {
        return java.nio.file.Files.readAllLines(java.nio.file.Paths.get(filePath));
    }
    public final void cleanState() {
        try {
            TLM.accessTLM().addReport("[TC S0772] Cleanup Started", 1);

            String ML1 = "POS_GUI_S0772_ABC";
            String ML2 = "POS_GUI_S0772_DEF";

            String base = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
                    + "batonDump" + File.separator + "EmailAlertTemplate" + File.separator;

            String[] csvFiles = {
                    base + "EmailContact1.csv",
                    base + "EmailContact2.csv",
                    base + "EmailContact3.csv",
                    base + "EmailContact4.csv"
            };

            List<String> deleteIds = new ArrayList<>();
            List<String> contactNames = new ArrayList<>();

            /* ------------------ READ CONTACT NAMES FROM CSVs ------------------ */
            for (String csvFile : csvFiles) {
                List<String> lines = java.nio.file.Files.readAllLines(
                        java.nio.file.Paths.get(csvFile));

                for (String line : lines) {
                    // Split by space, comma, colon, semicolon
                    String contactName = line.trim().split("[\\s,;:]+")[0];

                    if (!contactNames.contains(contactName)) {
                        contactNames.add(contactName);
                    }
                }
            }

            /* ------------------ GET MAILING LIST UIDs ------------------ */
            for (String mailingList : new String[]{ML1, ML2}) {
                String uid = Alerts.accessAlerts()
                        .getUidOfGivenEmailEntry("maillist", mailingList);

                if (uid != null && !uid.isEmpty()) {
                    deleteIds.add(uid);
                    TLM.accessTLM().addReport(
                            "[CLEANUP] Found mailing list UID → " + mailingList + " : " + uid, 1);
                } else {
                    TLM.accessTLM().addReport(
                            "[CLEANUP] Mailing list not found → " + mailingList, 2);
                }
            }

            /* ------------------ GET CONTACT UIDs ------------------ */
            for (String contact : contactNames) {
                String uid = Alerts.accessAlerts()
                        .getUidOfGivenEmailEntry("contact", contact);

                if (uid != null && !uid.isEmpty()) {
                    deleteIds.add(uid);
                    TLM.accessTLM().addReport(
                            "[CLEANUP] Found contact UID → " + contact + " : " + uid, 1);
                } else {
                    TLM.accessTLM().addReport(
                            "[CLEANUP] Contact not found → " + contact, 2);
                }
            }

            /* ------------------ DELETE ------------------ */
            if (deleteIds.isEmpty()) {
                TLM.accessTLM().addReport(
                        "[ EmailAddressBookREST | cleanState ] No valid UIDs found for deletion.", 0);
                return;
            }

            String result = RestApiCaller.accessRestApiCaller()
                    .deleteEmailAddressBook(deleteIds);

            boolean success = result.toLowerCase().contains("success");

            TLM.accessTLM().addReport(
                    "[ EmailAddressBookREST | cleanState ] Deletion " +
                            (success ? "successful" : "failed") +
                            " | Details: " + result,
                    success ? 1 : 0
            );

        } catch (Exception e) {
            TLM.accessTLM().addReport(
                    "[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_S0772: "
                            + e.getMessage(), 0);
            e.printStackTrace();
        }
    }

}
