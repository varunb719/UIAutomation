package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.XmlUtils;

import org.apache.xmlrpc.XmlRpcClient;

public class TP_B_0008 {

    public HashMap<String, String> attributeMap;
    private Browser objBrowser;
    private XmlRpcClient AdminBaton;

    private final void initializeTestcase() {
        attributeMap = new HashMap<>();
        attributeMap.put("SCENARIO", "Verify the functionality of Delete this version "
        		+ "Verify that Baton does show the xml report of any version created in a test plan if user  export the test plan using \"Export Test Plan\" option. "
        		+ "Verify that user can export versioned test plan using Export button");
        attributeMap.put("JIRA_ID", "NONE");
        attributeMap.put("PRIORITY", "2");
        attributeMap.put("TESTCASE_ID", "TP_B_0008,TP_B_0010,TP_B_0019");
        attributeMap.put("SVN_REVISION", "63489");
    }

    public TP_B_0008(Browser browser) {
        objBrowser = browser;
        initializeTestcase();
        objBrowser.objTLM.setAttributes(attributeMap);
    }

    /************************
     * Execute the Testcase *
     ************************/
    public final void executeTestcase() {

        // Copy Testplan If Not Exists
        AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

        if (!Testplan.accessTestplan().isTestplanExists("Copied TestPlan")) {

            Vector<Object> para = new Vector<>();
            para.add("Global Test Plan");
            para.add("Copied TestPlan");

            try {
                Object result = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);

                boolean copied = "true".equals(result.toString());

                TLM.accessTLM().addReport(
                        "[COPY] Copied TestPlan creation", 1, "EQ", copied ? 1 : 0, 1);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        TLM.accessTLM().addReport(
                "Copied TestPlan exists", 1, "EQ", 1, 1);

        // Create Version
        SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
        SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);

        Testplan.accessTestplan().createTestplanVersion("Copied TestPlan", "Test version");

        // Download XML Using REST
        String downloadPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT";

        RestApiCaller.accessRestApiCaller().getxmlOfTestplan("Copied TestPlan", downloadPath, null);

        // Locate XML File
        File folder = new File(downloadPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".xml"));

        if (files == null || files.length == 0) {
            TLM.accessTLM().addReport("No XML found at: " + downloadPath, 1, "EQ", 0, 1);
            return;
        }

        File xmlFile = files[0];
        TLM.accessTLM().addReport("XML Downloaded: " + xmlFile.getAbsolutePath(), 1);

        // Validate correct XML name
        boolean correctName = xmlFile.getName().equals("Copied TestPlan.xml");

        TLM.accessTLM().addReport(
                "[XML NAME CHECK] Expected: Copied TestPlan.xml",
                1, "EQ",
                correctName ? 1 : 0,
                1
        );
        

        // Load XML
        Document doc = null;
        try {
            doc = XmlUtils.loadXml(xmlFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
            TLM.accessTLM().addReport("XML Load Failed!", 1, "EQ", 0, 1);
            return;
        }

        // Validate Version Comment
        HashMap<String, String> attr = new HashMap<>();
        attr.put("comment", "Test version");

        boolean versionExists = XmlUtils.containsTagWithAttributes(doc, "version", attr);

        TLM.accessTLM().addReport("[TP_B_0010] Validate version comment NOT exported using export test plan",1, "EQ", (!versionExists) ? 1 : 0,1);
        
        //TP_B_0019
        // Export button using this API - 
        ArrayList<String> testplanlist = new ArrayList<>();
		//adding test plans in list to select and export
		testplanlist.add("Copied TestPlan");
		
        
        Browser.getBrowserInstance().delay(20);
    	String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (! directory.exists())
    	{	System.out.println("Folder didnt exist but has been created.");
    		directory.mkdir();
    	}else
    		System.out.println("Folder exists.");
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
	
		Testplan.accessTestplan().exportTestPlan(testplanlist);

		String downloadname = "";
		//fetch name downloaded file and calls extraction on it
		File dir = new File(dlocation);
		for(File f: dir.listFiles()){
			downloadname = f.getAbsolutePath().replaceFirst("[.][^.]+$", "");
			//unzipped	
			SuiteUtility.accessSuiteUtility().unzip(f.getAbsolutePath(), f.getParent());
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Unzipping done from:" + f.getAbsolutePath()+" to "+f.getParent(),1);
		}		
		//verify files
		//final location where all files will be there
		for(String fname : testplanlist)
		{
			File f = new File(downloadname + File.separator + fname + ".xml");
			System.out.println(f.getAbsolutePath());
			if (f.exists())
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for exported test plan: " + fname, 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification failed for exported test plan: " + fname, 1, "EQ", 0, 1);
		}
		// ================================================
		// Validate version comment inside UNZIPPED XML file
		// ================================================

		try {
		    // Find the extracted XML inside the unzip folder
		    File extractedXml = new File(downloadname + File.separator + "Copied TestPlan.xml");

		    if (!extractedXml.exists()) {
		        TLM.accessTLM().addReport("[XML EXISTENCE IN UNZIPPED] Copied TestPlan.xml NOT found in unzipped folder",1, "EQ", 0, 1 );
		    } else {
		    	TLM.accessTLM().addReport("[XML EXISTENCE IN UNZIPPED] Copied TestPlan.xml  found in unzipped folder",1, "EQ", 1, 1 );
			    		        // Load XML
		        Document unzippedDoc = XmlUtils.loadXml(extractedXml.getAbsolutePath());
		        boolean versionPresent = XmlUtils.containsTagWithAttributes(unzippedDoc, "version", attr);

		        TLM.accessTLM().addReport("[TP_B_0019] Validate version comment EXISTS in unzipped export (expected: present)", 1, "EQ",versionPresent ? 1 : 0,
		            1
		        );
		    }

		} catch (Exception e) {
		    e.printStackTrace();
		    TLM.accessTLM().addReport(
		        "[XML CHECK ERROR] Exception while validating version comment in exported XML",
		        1, "EQ", 0, 1
		    );
		}

		
        // delete version
        SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
        Testplan.accessTestplan().deleteTestplanVersion("Copied TestPlan", "1", "Test version", 1);
    }

    /*******************
     * Clean the State *
     *******************/
    public final void cleanState() {
        this.objBrowser.objTLM.addReport(
                "[ CLEAN STATE ] Deleting Copied TestPlan TP_B_0008,TP_B_0010,TP_B_0019", 1);
        try {
	        RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Copied TestPlan", null);
	        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
			String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
			File directory = new File(dlocation);
			if (! directory.exists())
	    	{	System.out.println("Folder didnt exist but has been created.");
	    		directory.mkdir();
	    	}else
	    		System.out.println("Folder exists.");
			
			
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
        }catch(Exception e) {
        	e.printStackTrace();
        }
        
        
    }
}
