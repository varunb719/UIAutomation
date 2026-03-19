package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0213 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that export functionality is working fine for newly created report template in unicode.>");
		attributeMap.put("JIRA_ID", "BTN-23582");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0213,POS_GUI_S0215");
		attributeMap.put("SVN_REVISION","64785");	
	}
	
	public POS_GUI_S0213(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0213 ] : Execution initiated for POS_GUI_S0213.",1);
		
		String filepath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "C:"+ File.separator +"Baton" + File.separator+"api_server"+ File.separator+"var"+ File.separator+ "backup";
		}
		else{
			filepath = "Volumes"+ File.separator +"batonSites" + File.separator+"VerificationManager"+ File.separator+ "backup";
		};
//		if(dest1.exists()){
//			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0212 ] : Location is already exist. ",1);
//		}else{
//			dest1.mkdir();
//		}
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(filepath);
		
		ReportTemplates.accessReportTemplates().addNewReportTemplate("ë®»í˜¸ë");
		ReportTemplates.accessReportTemplates().ExportReportTemplate("ë®»í˜¸ë");
		//Validate template has been exported
		
		Browser.getBrowserInstance().delay(5);
		
		File location = new File(filepath);
		File[] files = location.listFiles();
		String pathabs = files[0].getAbsolutePath();
		File location1 = new File(pathabs);
		File[] filesinside = location1.listFiles();
		String path1 = filesinside[0].getAbsolutePath();
		
		SuiteUtility.accessSuiteUtility().filecopy(path1, SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/ReportTemplate");
		
//		File[] files = dest1.listFiles();
		int flag=0;
		for(File file1: filesinside){
			if(file1.getName().equals("ë®»í˜¸ë")){
			flag+=1;
			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0213 ] : "+file1.getName()+" report template is Exported successfully...... ",1,"EQ",1, 1);
//			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0213 ] : Deleting "
//			+file1.getName()+" report templates from the destination path.. ",1,"EQ",file1.delete()?true?1:0:false?0:1, 1);
				break;
			}		}
	if(flag==0){
		TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0212 ] :The Functionality Of Export Button is not working fine. ",1,"EQ",0, 1);
	}
		
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("ë®»í˜¸ë");
    	ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
    	if(ReportTemplates.accessReportTemplates().IsReportTemplateExists("ë®»í˜¸ë")){
    		TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0213 ] :Report Template Exist ",1,"EQ",0, 1);
    	}
    	
    	
		ReportTemplates.accessReportTemplates().ImportReportTemplate("ë®»í˜¸ë",false);
		if(ReportTemplates.accessReportTemplates().IsReportTemplateExists("ë®»í˜¸ë")){
			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0213 ] :Report Template with unicode name has been imported successfully ",1,"EQ",1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0213 ] :Report Template with unicode name has been imported successfully ",1,"EQ",0, 1);
		}
	}


   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0213 ..... ",1);
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("ë®»í˜¸ë");
     	 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/ReportTemplate/ë®»í˜¸ë");
}
}


