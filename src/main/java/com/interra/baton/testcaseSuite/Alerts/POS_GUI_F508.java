package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootState;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F508 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private final void initializeTestcase() {
        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO",
                "Check that 'Report File Naming Convention' option is displayed in E-mail Alert Templates for Type Task and Profile " +
                		"Check that 'Report File Naming Convention' option is displayed in E-mail Alert Templates when copy the existing E-mail template" +
                		"Check that 'Report File Naming Convention' option is displayed in E-mail Alert Templates when Create a new E-mail template");
        attributeMap.put("JIRA_ID", "");
        attributeMap.put("PRIORITY", "1");
        attributeMap.put("TESTCASE_ID", "POS_GUI_F508, POS_GUI_F509,POS_GUI_F510");
        attributeMap.put("SVN_REVISION", "NONE");
    }

    public POS_GUI_F508(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase *
     ************************/
    public final void executeTestcase() {
        try {

            TLM.accessTLM().addReport("[Report] Execution initiated for POS_GUI_F508", 1);
            
            RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("New Template", null);
            RootState.accessRootState().addEmailAlertsTemplate();
            String copyEmailTemplate =  RestApiCaller.accessRestApiCaller().actionOnEmailTemplate("Detailed Alert E-mail","POS_GUI_F508","copy",null);
            
            List<Map<String, Object>> emailTemplates = RestApiCaller.accessRestApiCaller().getListOfAllEmailTemplate(null);
            Browser.getBrowserInstance().delay(2);
            
           
            for (Map<String, Object> tmpl : emailTemplates) {
            	SuiteUtility.accessSuiteUtility().waitForPageLoading();
            	Browser.getBrowserInstance().delay(2);
            	System.out.println(tmpl);
                Navigator.navigateTo("E-mail Alert Templates");

            	SuiteUtility.accessSuiteUtility().waitForPageLoading();
                Browser.getBrowserInstance().delay(2);
                String EmailTemplateName = tmpl.get("name").toString();
                String type = tmpl.get("type").toString().toLowerCase();
                System.out.println("************"+ EmailTemplateName+"************");
                TLM.accessTLM().addReport("Checking Template: " + EmailTemplateName + " | Type = " + type, 1);               
                WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(EmailTemplateName));
                SuiteUtility.accessSuiteUtility().waitForPageLoading();
                Browser.getBrowserInstance().delay(2);

                WebElement rfcElement = SuiteUtility.accessSuiteUtility().getSpanElement("Report File Naming Convention");

				boolean rfcExists   = (rfcElement != null);
				boolean rfcVisible  = (rfcElement != null && rfcElement.isDisplayed());               
				if (type.equals("task") || type.equals("profile")) {
				    int result = (rfcExists && rfcVisible) ? 1 : 0;
				    TLM.accessTLM().addReport("Report File Naming Convention should be VISIBLE → " + EmailTemplateName,  1, "EQ", result, 1);
				} else if (type.equals("system")) {
				    int result = (!rfcExists || !rfcVisible) ? 1 : 0;
				    TLM.accessTLM().addReport( "Report File Naming Convention should be HIDDEN → " + EmailTemplateName, 1, "EQ", result, 1
				    );
				}        
                Browser.getBrowserInstance().delay(2);
            }

        } catch (Exception e) {
            TLM.accessTLM().addReport("[ERROR] Exception during POS_GUI_F508 execution: " + e.getMessage(), 1);
            e.printStackTrace();
        }
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
        try {
        	
        } catch (Exception e) {
            TLM.accessTLM().addReport("[ EmailAddressBookREST | cleanState ] Exception during cleanup POS_GUI_F508 "
                    + e.getMessage(), 1);
            e.printStackTrace();
        }
    }
}
