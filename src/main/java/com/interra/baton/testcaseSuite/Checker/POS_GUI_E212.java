package com.interra.baton.testcaseSuite.Checker;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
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

public class POS_GUI_E212 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;

    private void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "In project folder open the file checker.cfg and check that python 313 upper version used is used	");
        attributeMap.put("JIRA_ID", "BTN-43202");
        attributeMap.put("PRIORITY", "1");
        attributeMap.put("TESTCASE_ID", "POS_GUI_E212");
    }

    public POS_GUI_E212(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    public final void executeTestcase() throws IOException {

        TLM.accessTLM().addReport(" Execution started for POS_GUI_E212 ", 1);

     //   RestApiCaller.accessRestApiCaller().deleteAlltask(null);
        try {
        	String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams" + File.separator + "2232.mxf"   ;
    	    HashMap<String, String> taskMap = new HashMap<>();
    		taskMap.put("media_file", Path);
            taskMap.put("priority", "Normal");
            taskMap.put("test_plan", "AllFormatTestPlan");
            taskMap.put("needed_cores", "2");
    		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);	
    		
    		String TaskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
    		System.out.println(TaskID);
    		String streamName = new File(Path).getName().replaceAll("(?i)\\.mxf$", "");
    		String folderName = streamName + "_mxf_" + TaskID;

    		// Issue is in open state - in which Baton folder install dir wrong path so manually - discussed in meeting- will change later
    		File projectDir = new File("C:" + File.separator + "Baton" 
    		        + File.separator + "projects" 
    		        + File.separator + folderName);

    		if (!projectDir.exists()) {
    		    throw new Exception("Project folder does not exist: " + projectDir.getAbsolutePath());
    		}
    		File checkerCfg = new File(projectDir, "checker.cfg");

    		if (!checkerCfg.exists()) {
    		    throw new Exception("checker.cfg not found in: " + projectDir.getAbsolutePath());
    		}

    		 String python64home = null;

             try (BufferedReader br = new BufferedReader(new FileReader(checkerCfg))) {
                 String line;
                 while ((line = br.readLine()) != null) {
                     line = line.trim();
                     if (line.startsWith("python64home")) {
                         python64home = line.split("=", 2)[1].trim();
                         break;
                     }
                 }
             }

             if (python64home == null || python64home.isEmpty()) { 
            	 TLM.accessTLM().addReport("FAIL: python64home missing or empty in checker.cfg", 0, "EQ", 0, 1); 
            	 return; 
            	}

             File pythonHomeDir = new File(python64home);
             if (!pythonHomeDir.exists()) { 
            	 TLM.accessTLM().addReport("FAIL: python64home path does not exist: " + python64home, 0, "EQ", 0, 1); return; 
            	 }

             String folder = pythonHomeDir.getName();
             if (!folder.startsWith("python")) { 
            	 TLM.accessTLM().addReport("FAIL: Invalid python64home folder name: " + folder, 0, "EQ", 0, 1);
            	 return; 
            	 }

             String numeric = folder.replace("python", "");
             int major = Integer.parseInt(numeric.substring(0, 1));
             int minor = Integer.parseInt(numeric.substring(1));

             boolean valid = (major > 3) || (major == 3 && minor >= 13);
             if (!valid) {
            	 TLM.accessTLM().addReport("FAIL: Python version must be >= 3.13. Found python" + major + "." + minor, 0, "EQ", 0, 1);
            	 return;
            	 }

             TLM.accessTLM().addReport("PASS: python64home is valid (python" + major + "." + minor + ") at " + python64home, 1, "EQ", valid==true?1:0, 1);

         } catch (Exception e) {
             TLM.accessTLM().addReport("FAIL: Exception during execution — " + e.getMessage(), 0, "EQ", 0, 1);
             e.printStackTrace();
         }
     }

    public final void cleanState() {

        TLM.accessTLM().addReport("CleanState started for POS_GUI_E212 ", 1);

        try {

        	 RestApiCaller.accessRestApiCaller().deleteAlltask(null);

        } catch (Exception e) {
            TLM.accessTLM().addReport("ERROR: Exception during cleanup — " + e.getMessage(), 0, "EQ", 0, 1);
            e.printStackTrace();
        }
    }
}
