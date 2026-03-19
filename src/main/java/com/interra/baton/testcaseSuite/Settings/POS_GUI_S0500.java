
package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0500 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if the locale is changed to Spanish then whole page is not translated in English");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0500");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0500(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0500 ..... ", 1);

		//Testplan.accessTestplan().importTestplan("Video Test Plan.xml");
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { "Spanish", "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(4);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		Path = Path + File.separator+"Baton Regression"+File.separator+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+
				File.separator+"MP3"+File.separator+"Erroneous"+File.separator+"Err_Beedi.mp3";
//		String Path = SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams/WebVTT1/output7_6_4.vtt";
//		Path += Path + "TestStreams/WebVTT1/output7_6_4.vtt";
		
		
		
//		Folders.accessFolders().scheduleTask(Path,"Global Test Plan" ,"null");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		
		
		
//		Folders.accessFolders().scheduleTask(Path + "TestStreams/WebVTT1/output7_6_4.vtt","Video Test Plan" ,"null");
		
		//To open the VR.
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Beedi.mp3");

		TreeMap<String, String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("Err_Beedi.mp3");
		TreeMap<String, String> data3 = new TreeMap<String, String>();
		data3.put("Checker Server", "");
		data3.put("Comenzado en", "");
		data3.put("Completado en", "");
		data3.put("Duraci�n de la Tarea", "");
		data3.put("Estado", "");
		data3.put("Formato", "");
		data3.put("ID de la Tarea", "");
		data3.put("N�cleos Asignados", "");
		data3.put("Plan de pruebas", "");
		data3.put("Prioridad", "");
		data3.put("Programado en", "");
		data3.put("Programado por", "");
		data3.put("Progreso", "");
		data3.put("Ruta de acceso del archivo", "");
		data3.put("Tama�o de archivo", "");
		data3.put("Tarea Resultado", "");
		data3.put("Verificadores Preferidos", "");

		
		int flag = 0;
			for(String key : data3.keySet()){
				if(data2.containsKey(key)){
					flag++;
				}
			}
		
		int flag1 = 0;
		if(data2.get("Plan de pruebas").contains("Video Test Plan")){
			flag1++;
		}
		
		//VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Verification Report Summary data successfully changed into spanish but not whole", 1, "EQ", ((data2.size()>13 && flag>13) && flag1 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0500 ..... ",
				1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { "English", "DropDownMenuForm"});
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}
