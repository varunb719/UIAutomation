package com.interra.baton.testcaseSuite.Monitor;

import java.awt.Desktop;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J398 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify option for 'Captions/Subtitles Data' is present in 'More Options' in search page.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J398"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J398 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J398.", 1);
		/*** Opening test plan  ***/
		Testplan.accessTestplan().copyTestPlanUsingAPI("ALLFORMATTESTPLAN_NEW", "POS_GUI_J398");
		Testplan.accessTestplan().openTestplan("POS_GUI_J398");
		/*** opening Testplan Settings ***/
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		WebElement expand = TestplanOR.getDisplayedElement("EXPAND_ALL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Expand All icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(expand), 1);
		
		/** Enable "Dump Text Information (Closed Captions/Subtitles). **/
		WebElement el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Log Text Information (Closed Captions/Subtitles)");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		
		WebElement save = TestplanOR.getDisplayedElement("SAVE_CHANGES_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Changes icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(save), 1);
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+ "/Baton Regression/Oliver_Data/Data1/TestStreams/GXFStreams/Fox/afd_cc_test_30s.gxf";
		/************* Schedule a file *******************/
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_J398");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Goto Search page. **/
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Finished");
		map1.put("Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		
		path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "Captions/Subtitles Data");

		Browser.getBrowserInstance().delay(5);
		
		/** Open dumped XLS file. **/
		System.out.println(path);
		int flag = 0;
		try{
			FileInputStream file = new FileInputStream(new File(path + File.separator + "ClosedCaption_afd_cc_test_30s_gxf.xls")); 
			HSSFWorkbook wb=new HSSFWorkbook(file);
			HSSFSheet sheet=wb.getSheetAt(0);  
			for(Row row: sheet) {
				for(Cell cell: row){
					if(cell.getStringCellValue().contains("CC1") || cell.getStringCellValue().contains("CC708") || cell.getStringCellValue().contains("Start Time")
//							|| cell.getStringCellValue().contains("End Time") || cell.getStringCellValue().contains("Text") || cell.getStringCellValue().contains("Streampath")
							|| cell.getStringCellValue().contains("End Time") || cell.getStringCellValue().contains("Text") || cell.getStringCellValue().contains("File Path")
							|| cell.getStringCellValue().contains("00:00:03:820") || cell.getStringCellValue().contains("00:00:06:990")  || cell.getStringCellValue().contains("You should see if you canscoop some out with your flagon.") 
							|| cell.getStringCellValue().contains("00:00:13:664") || cell.getStringCellValue().contains("00:00:14:831")  || cell.getStringCellValue().contains("Listen. Um...")){
						flag++;
					}
				}
			}
		}
		catch(Exception e)  
		{  
			e.printStackTrace();  
		} 
		System.out.println(flag);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :XLS contains complete information about closed captions present in the stream.", 1, "EQ", 23, flag);

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J398.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_J398");
	}
}
