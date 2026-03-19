package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0723 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user is able to Create copy of Auto QC Report and Eyeball QC report template"
				+ "Verify that user is able to Export Auto QC Report and Eyeball QC report template  ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0723, POS_GUI_S0724");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0723(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0723 ] : Execution initiated for POS_GUI_S0723 ..... ",1);
		String ReporttemplatePath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);
		
		
		
//		File fl = new File(ReporttemplatePath);
//		if(fl.isFile()) {
//			System.out.println("THis is filr ");;
//		}
//		if(fl.isDirectory()) {
//			System.out.println("this is directory");
//		}
//		if(fl.exists()) {
//			System.out.println("File exist ");
//		}
//		if(fl.isHidden()) {
//			System.out.println("FIle is hidden");
//		}
//		System.out.println(fl.getName());
//		System.out.println(fl.getAbsolutePath());
//		System.out.println(fl.getAbsoluteFile());
//		String flist[] = fl.list();
//		System.out.println(flist.length);
		
		
		
		
		
		
		
		
		String[] templatnames1 = { "New Report 1", "New Report 2" };

		ReportTemplates.accessReportTemplates().CopyReportTemplate("Auto QC Report", "New Report 1", "okButton");
		Browser.getBrowserInstance().delay(20);
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Eyeball QC Report", "New Report 2", "okButton");
		Browser.getBrowserInstance().delay(20);
		int flag = 0;
		for (String names : templatnames1) {
			if (ReportTemplates.accessReportTemplates().IsReportTemplateExists(names)) {
				flag++;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0723 ] : Templates Auto QC Report and Eyeball QC Report have been copied successfully   ",1, "EQ", flag, 2);
		flag=0;
		ReportTemplates.accessReportTemplates().ExportReportTemplate("Auto QC Report");
		ReportTemplates.accessReportTemplates().ExportReportTemplate("Eyeball QC Report");
		/***  Verify If Report template exported ***/
		String path =null;
		File flocation = new File(ReporttemplatePath);
		File newfile1 = null;
		File newfile2 = null;
		if(flocation.isDirectory()){
			for(File f : flocation.listFiles()){
				TLM.accessTLM().addReport("Found file " + f.getAbsolutePath(), 1);
				newfile1 = new File(f.getAbsoluteFile() + File.separator + "Auto QC Report");
				if(newfile1.isFile()){
					TLM.accessTLM().addReport("First Found file " + f.getAbsolutePath(), 1);
					  flag++;
					  break;
				}
			}
		}
		else {
			TLM.accessTLM().addReport("First DIRECTORY " + path +  "NOT FOUND ", 1,"EQ",1,0);
		}
		
		/*** Check for second file ***/
		
		
		Browser.getBrowserInstance().delay(10);
		if(flocation.isDirectory()){
			for(File f : flocation.listFiles()){
				TLM.accessTLM().addReport("Second Found file " + f.getAbsolutePath(), 1);
				newfile2 = new File(f.getAbsoluteFile() + File.separator + "Eyeball QC Report");
				if(newfile2.isFile()){
					TLM.accessTLM().addReport("Second Found file " + f.getAbsolutePath(), 1);
					  flag++;
					  break;
				}
			}
		}
		else {
			TLM.accessTLM().addReport("Second DIRECTORY " + path +  "NOT FOUND ", 1,"EQ",1,0);
		}
		
		
		
		
		
		System.out.println("Flag "+flag);
		// Validate template has been exported
//		List<String> originlist2= new ArrayList<String>();
//		originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(ReporttemplatePath),"(.*)", "pattern");
//		
//		
//			if (originlist2.contains("Auto QC Report") && originlist2.contains("Eyeball QC Report")) {
//				flag++;;
//				
//			}

		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0724 ] :Reports Auto QC and Eyeball QC ahas been exported successfully ", 1,"EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0723 ..... ",
				1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("New Report 1");
		array.add("New Report 2");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		Browser.getBrowserInstance().delay(10);
		String ReporttemplatePath = null;

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);
	}
}
