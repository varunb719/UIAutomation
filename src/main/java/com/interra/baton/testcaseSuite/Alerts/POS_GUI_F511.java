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

public class POS_GUI_F511 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private final void initializeTestcase() {
        attributeMap = new HashMap<String, String>();
        attributeMap.put("SCENARIO",
                		"Check that 'Report File Naming Convention' option is displayed in E-mail Alert Templates when Restore the deleted E-mail template");
        attributeMap.put("JIRA_ID", "");
        attributeMap.put("PRIORITY", "3");
        attributeMap.put("TESTCASE_ID", "POS_GUI_F511");
        attributeMap.put("SVN_REVISION", "NONE");
    }

    public POS_GUI_F511(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase *
     ************************/
    public final void executeTestcase() {
        try {
            TLM.accessTLM().addReport("[Report] Execution initiated for POS_GUI_F511", 1);
            String templateName = "Detailed Alert E-mail";
            RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate(templateName, null);
            RestApiCaller.accessRestApiCaller().actionOnEmailTemplateRestore(templateName, "restore", null);
            Navigator.navigateTo("E-mail Alert Templates");
            SuiteUtility.accessSuiteUtility().waitForPageLoading();
            Browser.getBrowserInstance().delay(2);
            WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText(templateName));
            SuiteUtility.accessSuiteUtility().waitForPageLoading();
            Browser.getBrowserInstance().delay(2);
            WebElement rfcElement = SuiteUtility.accessSuiteUtility().getSpanElement("Report File Naming Convention");

            boolean exists = (rfcElement != null);
            boolean visible = exists && rfcElement.isDisplayed();
            TLM.accessTLM().addReport("Report Naming File Convention should be VISIBLE → " + templateName,
                    1,
                    "EQ",
                    (exists && visible) ? 1 : 0,
                    1
            );

            Browser.getBrowserInstance().delay(2);

        } catch (Exception e) {
            TLM.accessTLM().addReport("[ERROR] Exception during POS_GUI_F511 execution: " + e.getMessage(), 1);
            e.printStackTrace();
        }
    }
    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
            TLM.accessTLM().addReport("[Report] Execution initiated for POS_GUI_F511", 1);
         
    }
}
