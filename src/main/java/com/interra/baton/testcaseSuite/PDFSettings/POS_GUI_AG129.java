package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG129 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that \"PDF Report\" dumps properly when downloaded.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG129, POS_GUI_AG130, POS_GUI_AG131, POS_GUI_AG132");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_AG129(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG129.",	1);
		/**** Go to LDAP Server Page and Register ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP Server");
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");
		String message = RestApiCaller.accessRestApiCaller().addLDAPServer(data);
		System.out.println(message);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  resistered successfully... ", 1, "EQ", message.equals("LDAP Server registered successfully") ? 1: 0, 1);
		
		String activate_message = RestApiCaller.accessRestApiCaller().activateLDAPServer();
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  activated successfully... ", 1, "EQ", activate_message.equals("LDAP activated.") ? 1: 0, 1);
		String []roleArr = {"baton.Admin","baton.Planner","baton.User","baton.Viewer"};
		String messageUpdate = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("auto.u1", roleArr);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  [auto.u1] is  update with new role successfully... ", 1, "EQ", messageUpdate.equals("updated successfully") ? 1: 0, 1);
		
		String []roleArr1 = {"baton.Planner","baton.User","baton.Viewer"};
		String messageUpdate1 = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("auto.u2", roleArr1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :   [auto.u2] is  update with new role successfully.. ", 1, "EQ", messageUpdate1.equals("updated successfully") ? 1: 0, 1);
		
		
		check_Data("viewer","viewer");
		check_Data("user","user");
		check_Data("planner","planner");
		check_Data("auto.u1", "xp2#$kal1");
		
	}
	
	
	public void check_Data(String user, String pwd) {
		/** Schedule a file. **/
		String Path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf";
		if(user.equals("viewer")) {
			Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "none");
		}
		/* 1. Login in Baton with Admin/Planner/User/Viewer */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, pwd, 1);
		Navigator.navigateTo("TASKS");
				
		if(!user.equals("viewer")) {
			/** Schedule a file. **/
			Folders.accessFolders().scheduleTask(Path, "Material eXchange Format (MXF) Test Plan", "none");
		}
			
		File rml_File = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, List<String>> expected = new LinkedHashMap<>();

		expected.put("1. Verification Summary", Collections.emptyList());
		expected.put("2. Content Summary", Arrays.asList("Container", "Video", "Audio"));
		expected.put("3. Content Hierarchy", Collections.emptyList());
		expected.put("4. Compact Report", Collections.emptyList());
		expected.put("5. Error Timeline", Collections.emptyList());
		expected.put("6. Report Statistics", Collections.emptyList());
		expected.put("7. MXF", Arrays.asList("Information", "Container Errors"));
		expected.put("8. MPEG2 Video (ID=2,Parent=2)",
		        Arrays.asList("Information", "Conformance Errors",
		                "Video Description Errors", "MPEG2 Video Errors", "Video Preview"));
		expected.put("9. BWF Audio (ID=3,Parent=2)",
		        Arrays.asList("Information", "Audio Description Errors"));
		expected.put("10. BWF Audio (ID=4,Parent=2)",
		        Arrays.asList("Information", "Audio Description Errors"));
		expected.put("11. SCTE", Collections.emptyList());

		Map<String, List<String>> tableOfContent = RMLParser.accessRMLParser().getTableOfContents(rml_File);
		System.out.println("For ["+user+"]......"+ tableOfContent);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_AG123 ] : tableOfContent is shoing in PDF for ["+user+"] ...",
				1, "EQ", tableOfContent.equals(expected)? 1: 0 , 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG129.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
		RestApiCaller.accessRestApiCaller().deleteLDAPServer();
     }


}
