package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F190 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that by default Baton shows three email templates.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F190,POS_GUI_F191,POS_GUI_F192,POS_GUI_F193,"
				+ "POS_GUI_F195,POS_GUI_F196,POS_GUI_F197,POS_GUI_F198,POS_GUI_F199,POS_GUI_F200");
		attributeMap.put("SVN_REVISION", "64784");
	}

	public POS_GUI_F190 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F190.", 1);
		/** Goto Email Template Page. */
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		/** Get List of present Templates. */
		List <String> GoldenList1 = new ArrayList<String>();
		GoldenList1.add("Detailed Alert E-mail");
		GoldenList1.add("Task Summary Alert E-mail");
		GoldenList1.add("Short Notification Alert E-mail");
		GoldenList1.add("Detailed Profile Alert E-mail");
		GoldenList1.add("System Alert E-mail"); // Added in 7.4 Baton.
		List<String> TemplateList = new ArrayList<String>();
		/*************************************************************/
		Browser.getBrowserInstance().delay(3);
		ElementParser GetList1 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement list1 = GetList1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list1)){
			TemplateList.add(elem.getText());
		}
		/************************ Validate All Three Templates should be present. ***********************/
		int flag = 0 ;
		for(String email : TemplateList){
			if(GoldenList1.contains(email))
				flag += 1 ;
		}
		if(flag == GoldenList1.toArray().length )
			TLM.accessTLM().addReport("[REPORT | Testcase] : All Four Build in Email alert template are present.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : All Four Build in Email alert template are present.",1,"EQ",0, 1);
		/************************ Create a new template ***********************/
		 Alerts.accessAlerts().addEmailAlertTemplate("Template1");
		/************************ Validate with toaster message.***********************/
		String msgNewTemplate = null;
		msgNewTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(msgNewTemplate);
		System.out.println("E-mail template added successfully.");
		System.out.println("Template Added successfully.");
	    if(msgNewTemplate.equals("E-mail template added successfully."))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. (Toaster) ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. "
	    			+ "(Toaster) " + msgNewTemplate,1,"EQ",0, 1);
	    List<String> List = new ArrayList<String>();
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		ElementParser GetList = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement list = GetList.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list)){
			List.add(elem.getText());
		}
		System.out.println(List);
		System.out.println("Template1");
		if(List.contains("Template1"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. ( From Page )",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. ( From Page )",1,"EQ",0, 1);
		/************************ Export new Email Template. ***********************/
	    String msgExportTemplate = null;
	    Alerts.accessAlerts().exportEmailAlertTemplates("Template1");
		/************************ Validate it with toaster message.  ***********************/

		msgExportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(msgExportTemplate);
		System.out.println("E-mail template successfully exported to");
	    
		//  E-mail template successfully exported to: C:/batonSites/VerificationManager/backup/EmailTemplatesBackup_2016-08-03_14-32-23/Template1
	    if(msgExportTemplate.contains("E-mail template successfully exported to"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get exported successfully. (Toaster)",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get exported successfully. "
	    			+ "(Toaster)" + msgExportTemplate,1,"EQ",0, 1);
		/************************ Validate it by checking file in folder. ***********************/
	    try{
	    	String path = null;
		    Pattern pattern = Pattern.compile("(.*)exported to: (.*)");
		    Matcher matcher = pattern.matcher(msgExportTemplate);
		    if(matcher.matches())
		    	path = matcher.group(2).toString();
		    File file = new File(path);
		    if(file.isFile()){
		    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get exported successfully. (Folder)",1,"EQ",1, 1);
		    }else
		    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get exported successfully. (Folder)",1,"EQ",0, 1);
	    }catch(Exception e){
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get exported successfully. (Folder)" + e.toString(),1,"EQ",0, 1);
	    	}
		/************************ Import Email Template. ***********************/
	    String msgImportTemplate = null;
	    Alerts.accessAlerts().importEmailALertTemplate("Email_Templates_For_Testing", false);
		/************************ Validate with toaster message. ***********************/
	    msgImportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    System.out.println(msgImportTemplate);
		System.out.println("e-mail template imported successfully");
		System.out.println("Email Template imported successfully");
	    
	    if(msgImportTemplate.contains("Email Template imported successfully"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get imported successfully. (Toaster)",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get imported successfully. "
	    			+ "(Toaster)" + msgImportTemplate ,1,"EQ",0, 1);
		/************************ Validate it by getting list of email template. ***********************/
	    List<String> TemplateList2 = new ArrayList<String>();
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		ElementParser GetList2 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement list2 = GetList2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list2)){
			TemplateList2.add(elem.getText());
		}
		System.out.println(TemplateList2);
		System.out.println("Email_Templates_For_Testing");
	    
		if(TemplateList2.contains("Email_Templates_For_Testing"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get imported successfully. (From Page)",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Email Alert Template get imported successfully. (From Page)",1,"EQ",0, 1);
		/************************ Again Import Email Template. ***********************/
		String msgImportTemplate2 = null;
		Alerts.accessAlerts().importEmailALertTemplate("Email_Templates_For_Testing", false);
		/************************ Validate it by toaster message. Error Message. ***********************/
		msgImportTemplate2 = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(msgImportTemplate2);
		System.out.println("E-mail template with the same name already exists");

		System.out.println("Email template with same name Email_Templates_For_Testing already exists");
	    if(msgImportTemplate2.contains("Email template with same name Email_Templates_For_Testing already exists"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Correct message displayed." + msgImportTemplate2,1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Correct message displayed." + msgImportTemplate2,1,"EQ",0, 1);
	    /** Close the popup. */
	    WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",webelementpop)){
	    	try{
	    		if(elem.getAttribute("data-dojo-attach-point").equals("closeButtonNode")){
	    			elem.click();
	    			break;
	    			}
	    	    }catch(Exception e){}
	    }
		/************************ Delete all Email Templates.  ***********************/
	    Alerts.accessAlerts().deleteAllEmailAlertTemplates("OK");
		/************************ Validate it by toaster message. ***********************/
	    String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    System.out.println(msgDeleteALLTemplate);
		System.out.println("E-mail template(s) deleted successfully");
	    
	    if(msgDeleteALLTemplate.contains("E-mail template(s) deleted successfully"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Delete all template successfuly.( Toaster )",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Delete all template successfuly. (Toaster)" + msgDeleteALLTemplate,1,"EQ",0, 1);
		/** Validate it by getting Message from Email template page. */
	    Browser.getBrowserInstance().delay(3);
		ElementParser DeleteList2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement list3 = DeleteList2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",list3)){
			if(elem.getText().equals("There are no E-mail templates added to Baton yet.")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct message is displayed." + elem.getText(),1,"EQ",1, 1);
				break;
			}
		}
		/** Restore Default Email Template. */
		List <String> GoldenList2 = new ArrayList<String>();
		GoldenList2.add("Detailed Alert E-mail");
		GoldenList2.add("Task Summary Alert E-mail");
		GoldenList2.add("Short Notification Alert E-mail");
		GoldenList2.add("Detailed Profile Alert E-mail");
		GoldenList2.add("System Alert E-mail"); // Added in 7.4 Baton.
		Alerts.accessAlerts().restoreEmailAlertTemplates(GoldenList2);
		/** Validate it by toaster message. */
	//	String msgRestoreTemplate = null;
		
		//int msgRestoreTemplate = SuiteUtility.accessSuiteUtility().verifyToastContent("Templates have been restored successfully");
		
//		System.out.println(msgRestoreTemplate);
//		System.out.println("Selected template(s) restored.");
//		System.out.println("Templates have been restored successfully");
//	    
//	    if(msgRestoreTemplate.equals("Templates have been restored successfully"))
//	    	TLM.accessTLM().addReport("[REPORT | Testcase] : All three Build in Email alert template restore successfully. (Toaster)",1,"EQ",1, 1);
//	    else
//	    	TLM.accessTLM().addReport("[REPORT | Testcase] : All three Build in Email alert template restore successfully. "
//	    			+ "(Toaster)" + msgRestoreTemplate,1,"EQ",0, 1);
		/** Validate it by getting list of present templates. */
	    Browser.getBrowserInstance().delay(3);
	    List<String> TemplateList3 = new ArrayList<String>();
		ElementParser GetList4 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement list4 = GetList4.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list4)){
			TemplateList3.add(elem.getText());
		}
		/************************ Validate All Three Templates should be present. ***********************/
		int flag1 = 0 ;
		for(String email : TemplateList3){
			if(GoldenList1.contains(email))
				flag1 += 1 ;
		}
		if(flag1 == GoldenList1.toArray().length )
			TLM.accessTLM().addReport("[REPORT | Testcase] : All three Build in Email alert template restore successfully.(From Page)",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : All three Build in Email alert template restore successfully.(From Page)",1,"EQ",0, 1);
		/** Again Restore Default Email Template. */ 
		Browser.getBrowserInstance().delay(2);
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Restore");
		/** Validate it by toaster message.*/
		String msgAgainRestoreTemplate = null;
		msgAgainRestoreTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(msgAgainRestoreTemplate);
		System.out.println("Unable to find any deleted default templates to restore.");
	    
	    if(msgAgainRestoreTemplate.equals("Unable to find any deleted default templates to restore."))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Correct message given : ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Correct message given : " + msgAgainRestoreTemplate,1,"EQ",0, 1);
		/** Copy an email Template.  */
	    Alerts.accessAlerts().copyEmailAlertTemplate("Detailed Alert E-mail", "Copy Template", "OK");
	    /** Validate it by toaster message.*/
		String msgCopyTemplate = null;
		msgCopyTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(msgCopyTemplate);
		System.out.println("copied successfully");
	    
	    if(msgCopyTemplate.contains("copied successfully"))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email alert template restore successfully.(Toaster) : ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Email alert template restore successfully.(Toaster): "+msgCopyTemplate,1,"EQ",0, 1);
	    /************************ Validate it by getting list of email template. ***********************/
	    List<String> TemplateList4 = new ArrayList<String>();
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(3);
		ElementParser GetList5 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement list5 = GetList5.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",list5)){
			TemplateList4.add(elem.getText());
		}
		System.out.println(TemplateList4);
		System.out.println("Copy Template");
	    
		if(TemplateList4.contains("Copy Template"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Email alert template restore successfully.(From Page) : ",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Email alert template restore successfully.(From Page) : ",1,"EQ",0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
	this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F190.", 1);
		Browser.getBrowserInstance().delay(3);
		List<String> list = new ArrayList<String>();
		list.add("Copy Template");
		Alerts.accessAlerts().deleteEmailAlertTemplates(list);
		/** Create new Email Template same as Base State.*/
		Alerts.accessAlerts().addEmailAlertTemplate("New Template");
		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		Attachments.add("XLS");
		Attachments.add("BVR");
		List<String> Description = new ArrayList<String>();
		Description.add("This is New Template Description.");
		List<String> Template = new ArrayList<String>();
		Template.add("Detailed Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Attachments", Attachments);
		data1.put("Description", Description);
		data1.put("Report Template", Template);
        Alerts.accessAlerts().editEmailAlertTemplate("New Template",data1);
	}

}
