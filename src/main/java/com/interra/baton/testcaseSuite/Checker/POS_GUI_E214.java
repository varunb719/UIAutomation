package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E214 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "Verify localhost checker registration is blocked by default and allowed after enabling loopback_address in features.yaml");
        attributeMap.put("JIRA_ID", "BTN-49001");
        attributeMap.put("PRIORITY", "1");
        attributeMap.put("TESTCASE_ID", "POS_GUI_E214,POS_GUI_E216");
    }

    public POS_GUI_E214(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    public final void executeTestcase() throws IOException {

        TLM.accessTLM().addReport("[TC] Execution started for POS_GUI_E214 / POS_GUI_E216", 1);

        try {

            String port = SuiteUtility.accessSuiteUtility().getCheckerport();
            try {
            	RestApiCaller.accessRestApiCaller().deleteAllChecker(null);
            }catch(Exception e) {
            	System.out.println("Already deleted checker");
            }
    		
            String message = RestApiCaller.accessRestApiCaller().registerChecker("localhost", Integer.parseInt(port), null);
            System.out.println(message);
            boolean blocked = message.contains("Loopback address 127.0.0.1 (localhost) is not allowed");
            TLM.accessTLM().addReport("STEP: Localhost checker registration blocked with correct error message", 1, "EQ", blocked ? 1 : 0, 1);

            String yamlFilePath = "C:\\Baton\\api_server\\config\\features.yaml";
            String content = java.nio.file.Files.readString(java.nio.file.Paths.get(yamlFilePath));
            content = content.replaceAll("(loopback_address\\s*:\\s*)false", "$1true");
            java.nio.file.Files.write(java.nio.file.Paths.get(yamlFilePath), content.getBytes());
            TLM.accessTLM().addReport("STEP: loopback_address set to TRUE in features.yaml", 0, "EQ", 1, 1);

            boolean stopStatus = SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager v1\"", "successfully");
            TLM.accessTLM().addReport("STEP: Baton Verification Manager service stopped", 0, "EQ", stopStatus ? 1 : 0, 1);

            boolean startStatus = SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager v1\"", "successfully");
            TLM.accessTLM().addReport("STEP: Baton Verification Manager service started", 0, "EQ", startStatus ? 1 : 0, 1);
            boolean vmReady = false;
            long start = System.currentTimeMillis();

            while (System.currentTimeMillis() - start < 120000) {
                try {
                    Navigator.navigateTo("Tasks");
                    vmReady = true;
                    break;
                } catch (Exception e) {
                    Browser.getBrowserInstance().delay(5);
                }
            }

            TLM.accessTLM().addReport("STEP: Baton UI Tasks page accessible after service restart", 0, "EQ", vmReady ? 1 : 0, 1);
            if (!vmReady) return;
//			String ip = SuiteUtility.accessSuiteUtility().localChecker();
//			message = RestApiCaller.accessRestApiCaller().registerChecker(ip, 9000, null);
            message = RestApiCaller.accessRestApiCaller().registerChecker("localhost", Integer.parseInt(port), null);
            System.out.println(message);
          
			RestApiCaller.accessRestApiCaller().setCheckerUsesAtDefaultLimit(null);
              System.out.println(message);
         
            TLM.accessTLM().addReport("STEP: Checker successfully registered with localhost after enabling loopback", 1, "EQ",
            		message.contains("Checker registered")?1:0, 1);
            
            RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Baton Default Report", null);
    		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator +"GXFStreams"+ File.separator+"dv.gxf";
    		HashMap<String, String> taskMap = new HashMap<>();
    		taskMap.put("media_file", Path);
            taskMap.put("priority", "Normal");
            taskMap.put("test_plan", "General eXchange Format (GXF) Test Plan");
            taskMap.put("needed_cores", "2");
    		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
    		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path,"Task","TestPDF_ReportTemplate");
    		
    		Map<String, String> data = RMLParser.accessRMLParser().parseVerificationSummary(rml_filename);
            System.out.println("Verification Summary : ");
            System.out.println(data);

            TLM.accessTLM().addReport("STEP: Checker successfully registered with localhost after enabling loopback", 1, "EQ",
            		(data!=null ) ? 1:0, 1);
         
            
        } catch (Exception e) {
            TLM.accessTLM().addReport("ERROR: Exception during execution — " + e.getMessage(), 0, "EQ", 0, 1);
            e.printStackTrace();
        }
    }

    public final void cleanState() {

        TLM.accessTLM().addReport("[TC] CleanState started for POS_GUI_E214 / POS_GUI_E216", 1);

        try {

            String yamlFilePath = "C:\\Baton\\api_server\\config\\features.yaml";
            String content = java.nio.file.Files.readString(java.nio.file.Paths.get(yamlFilePath));
            content = content.replaceAll("(loopback_address\\s*:\\s*)true", "$1false");
            java.nio.file.Files.write(java.nio.file.Paths.get(yamlFilePath), content.getBytes());
            TLM.accessTLM().addReport("CLEANUP: loopback_address reverted to FALSE in features.yaml", 0, "EQ", 1, 1);

            boolean stopStatus = SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Verification Manager v1\"", "successfully");
            TLM.accessTLM().addReport("STEP: Baton Verification Manager service stopped", 0, "EQ", stopStatus ? 1 : 0, 1);

            boolean startStatus = SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Verification Manager v1\"", "successfully");
            TLM.accessTLM().addReport("STEP: Baton Verification Manager service started", 0, "EQ", startStatus ? 1 : 0, 1);
 

            boolean vmReady = false;
            long start = System.currentTimeMillis();

            while (System.currentTimeMillis() - start < 120000) {
                try {
                    Navigator.navigateTo("Tasks");
                    vmReady = true;
                    break;
                } catch (Exception e) {
                    Browser.getBrowserInstance().delay(5);
                }
            }

            TLM.accessTLM().addReport("STEP: Baton UI Tasks page accessible after service restart", 0, "EQ", vmReady ? 1 : 0, 1);
            if (!vmReady) return;
			String ip = SuiteUtility.accessSuiteUtility().localChecker();
			String message = RestApiCaller.accessRestApiCaller().registerChecker(ip, 9000, null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
			
	           

        } catch (Exception e) {
            TLM.accessTLM().addReport("ERROR: Exception during cleanup — " + e.getMessage(), 0, "EQ", 0, 1);
            e.printStackTrace();
        }
    }
}
