package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0775 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    /***********************
     * Testcase Attributes *
     ***********************/
    private final void initializeTestcase() {

        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO", "Check Contacts can be exported also");
        attributeMap.put("JIRA_ID", "BTN-34841");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "POS_GUI_S0775");
        attributeMap.put("SVN_REVISION", "");
    }

    public POS_GUI_S0775(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase *
     ************************/
    public final void executeTestcase() {

        TLM.accessTLM().addReport("[ Testcase | executeTestcase ] Execution started for POS_GUI_S0775", 1);

        Navigator.navigateTo("E-mail Address Book");

        List<Map<String, String>> mailList = Configuration.accessConfiguration().getMailList();
        String firstMail  = mailList.get(0).get("User");
        String secondMail = mailList.get(1).get("User");
        String thirdMail  = mailList.get(2).get("User");

        /********************************
         * Create Contacts for Export
         ********************************/
        HashMap<String, String> contactListInfo = new HashMap<>();

        contactListInfo.put("name", "POS_GUI_S0775_ABC");
        contactListInfo.put("email", firstMail);
        RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);

        contactListInfo.put("name", "POS_GUI_S0775_DEF");
        contactListInfo.put("email", secondMail);
        RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);

        contactListInfo.put("name", "POS_GUI_S0775_GHI");
        contactListInfo.put("email", thirdMail);
        RestApiCaller.accessRestApiCaller().createContactList(contactListInfo);

        /********************************
         * Fetch UIDs of Contacts
         ********************************/
        String uid_ABC = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0775_ABC");
        String uid_DEF = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0775_DEF");
        String uid_GHI = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", "POS_GUI_S0775_GHI");

        JSONArray uidList = new JSONArray();
        uidList.put(uid_ABC);
        uidList.put(uid_DEF);
        uidList.put(uid_GHI);

        /********************************
         * Export and Save CSV
         ********************************/
        String savedCsvPath = RestApiCaller.accessRestApiCaller().exportEmailAddressBook(uidList);

        if (savedCsvPath == null) {
            TLM.accessTLM().addReport(
                "[CSV EXPORT] FAILED → No CSV returned from API",
                0, "EQ", 0, 1
            );
            return;
        }

        File csvFile = new File(savedCsvPath);

        if (!csvFile.exists()) {
            TLM.accessTLM().addReport(
                "[CSV EXPORT] File NOT FOUND → " + savedCsvPath,
                0, "EQ", 0, 1
            );
            return;
        }

       
        /********************************
         * Validate CSV Contents
         ********************************/
        try {
            List<String> lines = java.nio.file.Files.readAllLines(csvFile.toPath());

            boolean foundABC = false;
            boolean foundDEF = false;
            boolean foundGHI = false;

            for (String line : lines) {
                if (line.contains("POS_GUI_S0775_ABC") && line.contains(firstMail)) foundABC = true;
                if (line.contains("POS_GUI_S0775_DEF") && line.contains(secondMail)) foundDEF = true;
                if (line.contains("POS_GUI_S0775_GHI") && line.contains(thirdMail)) foundGHI = true;
            }

            TLM.accessTLM().addReport(
                "[CSV EXPORT] POS_GUI_S0775_ABC entry → " + firstMail,
                foundABC ? 1 : 0, "EQ", foundABC ? 1 : 0, 1
            );

            TLM.accessTLM().addReport(
                "[CSV EXPORT] POS_GUI_S0775_DEF entry → " + secondMail,
                foundDEF ? 1 : 0, "EQ", foundDEF ? 1 : 0, 1
            );

            TLM.accessTLM().addReport(
                "[CSV EXPORT] POS_GUI_S0775_GHI entry → " + thirdMail,
                foundGHI ? 1 : 0, "EQ", foundGHI ? 1 : 0, 1
            );

        } catch (Exception e) {
            TLM.accessTLM().addReport(
                "[CSV EXPORT] ERROR reading CSV → " + e.getMessage(),
                0, "EQ", 0, 1
            );
        }
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {

        TLM.accessTLM().addReport("[ Testcase | cleanState ] Execution initiated for POS_GUI_S0775", 1);

        try {

            String[] contactNames = {"POS_GUI_S0775_ABC", "POS_GUI_S0775_DEF", "POS_GUI_S0775_GHI"};
            List<String> deleteIds = new ArrayList<>();

            for (String name : contactNames) {
                String contactUID = Alerts.accessAlerts().getUidOfGivenEmailEntry("contact", name);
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
