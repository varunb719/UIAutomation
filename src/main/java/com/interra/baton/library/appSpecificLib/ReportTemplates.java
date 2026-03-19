package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class ReportTemplates {
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static ReportTemplates objReportTemplates = null;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
	//Class constructor declared here
	private ReportTemplates() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();		 				
	}

	public static ReportTemplates accessReportTemplates() {
		if(objReportTemplates == null){
			synchronized (ReportTemplates.class) {
				if(objReportTemplates == null){
					objReportTemplates = new ReportTemplates();
				}
			}			
		}
		return objReportTemplates;
	}
	/*********************************
		Go to Report templates
	 *********************************/
	public void gotoReportTemplatePage(){
		/*
		 ***************************************************************************
		                Function for Go to  Report templates
     	 Usage:
     	    ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		 *****************************************************************************/
//		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Navigator.navigateTo("PLANNER");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Reports")) {
				TLM.accessTLM().addReport(" [ REPORT | gotoReportTemplatePage ] : Clicking done on the " +elem.getText().trim() + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			} }
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj(); 
		List<WebElement> list = new ArrayList<WebElement>();
		//	Rows per page is not working fine so thats why need to change to 50 
		list = ElementParser.accessParser().getListOfElements("option",wb);
		for (WebElement elem : list){
			if(elem.getText().equals("50")){
				WebUtility.accessWebUtility().clickElement(elem);
			}
		}
	}

	public boolean IsReportTemplateExists(String ReportTemplateName){
		/*----------------------------------------------------------------------------------#
		    This function is used for checking weather Testplan with same name  is exists or not
		    Usage:
         	   ReportTemplates.accessReportTemplates().IsReportTemplateExists("ABC");
		   # ----------------------------------------------------------------------------------*/
		if(master.UI_REST == "UI") {
			this.gotoReportTemplatePage();
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			boolean index = false;
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {					
				if(Elem.getText().equals(ReportTemplateName)) {									
					this.objBrowser.objTLM.addReport("MESS : "+ ReportTemplateName +"Report Template  exists ..",1);
					return true;
				}							
			}
			return index;
		}
		else if(master.UI_REST ==  "REST") {
			String result = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId(ReportTemplateName, null);
			if(result != null)
				return true;
			else
				return false;
		}
		return true;
	}
	/*********************************
	    Add new report template 
	 *********************************/
	public void addNewReportTemplate(String ReportTemplateName){
		/*
		 ***************************************************************************
			                Function for addNewReportTemplate
			ReportTemplateName : ReportTemplateName name which you want to add as new report template
         	 Usage as :
         	  ReportTemplates.accessReportTemplates().addNewReportTemplate("ABC");
		 ***************************************************************************************/
			
		this.objBrowser.objTLM.addReport(" [ API | addNewReportTemplate ] : Inside addNewReportTemplate API............ ",1);
		if(master.UI_REST == "UI") {
				
			this.gotoReportTemplatePage();
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj(); 
			WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Add");
			WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Template Name *","Edit",ReportTemplateName,"Forward");
			this.objBrowser.objTLM.addReport(" [ API | addNewReportTemplate ] : Going to Click on Ok button............. ",1);
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Add");		 
			System.out.println("");
		}
		else if (master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().addReportTemplate(ReportTemplateName, null);
		}
	}
		

	/*********************************
    Delete ReportTemplates
	 *********************************/
	public void DeleteReportTemplates(ArrayList<String> array){
		/*
		 ***************************************************************************
		                Function for deletion of  testplan
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
		 array.add("bcd");
     	OR "ALL" for deletion of all testplan : array.add("ALL")
     	 Usage as :
     	   ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | DeleteReportTemplate ] : Inside DeleteReportTemplate API............ ",1);
		if(master.UI_REST == "UI") {								
			this.gotoReportTemplatePage();
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			Table objTable=null;
			List<WebElement> tableElement = wb.findElements(By.tagName("table"));
			Table objTable1 = new Table(tableElement.get(0));
			int coumn = objTable1.getColIdxOfHeader("Name");
			for (String element : array){
				for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
					objTable = new Table(tableElem);
					if(element !="ALL"){
						if(objTable.getCellInstance(0,coumn)!=null &&objTable.getCellInstance(0,coumn).getText().trim().equals(element)){
							WebUtility.accessWebUtility().editFormElementForLabel(tableElem,element,"CheckBox","ON","Backward");
						}}
					else{
						WebUtility.accessWebUtility().editFormElementForLabel(tableElem,"Name","CheckBox","ON","Backward");
						break;
					}
				}
			}
			int out = WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Delete");
			this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Delete Button.", 1,
					"EQ", out, 1);
			WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
					WebUtility.accessWebUtility().selectFormButton(popup, "OK");
		}

		else if (master.UI_REST == "REST") {
			 if (array.contains("ALL")) {
			        HashMap<String, String> reportTemplate = RestApiCaller.accessRestApiCaller().getReportTemplate(token);

			        for (Map.Entry<String, String> entry : reportTemplate.entrySet()) {
			            String templateName = entry.getKey();
			            String templateId   = entry.getValue();
			            RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate(templateName, token);

			            this.objBrowser.objTLM.addReport(
			                "[ REST | DeleteReportTemplates ] : Deleted template '" + templateName + "' (id=" + templateId + ")", 1
			            );
			        }
			    } else {
			        for (String reportTemplate : array) {
			            RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate(reportTemplate.trim(), token);
			            this.objBrowser.objTLM.addReport(
			                "[ REST | DeleteReportTemplates ] : Deleted template '" + reportTemplate + "'", 1
			            );
			        }
			    }
		}
	}
	/*************************
CopyReportTemplate
	 **************************/
	public void CopyReportTemplate(String ReportTemplate,String CopyReportTemplate,String Action){
		/*
		 **********************************************************************************************************
		                Function for CopyReportTemplate
    	 Usage as :
    	   ReportTemplates.accessReportTemplates().CopyReportTemplate("Baton Default Report","abc","okButton");
		 **********************************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | CopyReportTemplate ] : Inside CopyReportTemplate API............ ",1);
		if(master.UI_REST == "UI") {								
				
			this.gotoReportTemplatePage();
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			Table objTable=null;
			List<WebElement> tableElement = wb.findElements(By.tagName("table"));
			Table objTable1 = new Table(tableElement.get(0));
			int coumn = objTable1.getColIdxOfHeader("Name");
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
				objTable = new Table(tableElem);
				if(objTable.getCellInstance(0,coumn)!=null &&objTable.getCellInstance(0,coumn).getText().trim().equals(ReportTemplate)){
					WebUtility.accessWebUtility().editFormElementForLabel(tableElem,ReportTemplate,"CheckBox","ON","Backward");
					break;
				}}
			// Revert 
			WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Copy");
		//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Copy");
			Browser.getBrowserInstance().delay(5);
			WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name","Edit",CopyReportTemplate,"Forward");
			this.objBrowser.objTLM.addReport(" [ API | CopyReportTemplate ] : Going to Click on "+ Action +" button............. ",1);
			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,Action);	
		}
		else if (master.UI_REST == "REST") {
			String action  = "copy";
			RestApiCaller.accessRestApiCaller().actionOnReportTemplate(ReportTemplate, CopyReportTemplate, action,token);
		}
	
	}
	/*************************
   ImportReportTemplate
	 **************************/
	public void ImportReportTemplate(String ReporttemplateName ,Boolean override){
		/*
		 **********************************************************************************************************
		                Function for ImportReportTemplate
    	 Usage as :
    	   ReportTemplates.accessReportTemplates().ImportReportTemplate("abc",true);
		 **********************************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | ImportReportTemplate ] : Inside ImportReportTemplate API............ ",1);
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/ReportTemplate/"+ReporttemplateName;
		this.gotoReportTemplatePage();
		if(!ReportTemplates.accessReportTemplates().IsReportTemplateExists(ReporttemplateName)){
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Import");
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file")){
				if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
					FilePath = FilePath.replace("/", "\\");
				}
				else{
					FilePath = FilePath.replace("\\", "/");
				}
				Elem.sendKeys(FilePath);
				Browser.getBrowserInstance().delay(1);
				break;
			}}
		if(override.equals(true)){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Override","CheckBox","ON","Forward");	}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", webelementpop)){
			if(elem.getText().equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | ImportReportTemplate ] : Clicking on Import report template button .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		}
	}
	/*************************
RestoreReportTemplates
	 **************************/
	public void RestoreBuiltinReportTemplates(ArrayList<String>  multipleVals){
		/*
		 ***************************************************************************
		                Function for deletion of  testplan
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
		 array.add("bcd");
     	OR "ALL" for deletion of all testplan : array.add("ALL")
     	 Usage as :
     	   ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | RestoreReportTemplates ] : Inside RestoreReportTemplates API............ ",1);
		this.gotoReportTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Restore");
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectMultipelValues(webelementpop, multipleVals);
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTag("restore"));
//		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Restore");
	}	

	/*********************************
	 * Open report template
	 */
	public void openReportTemplate(String Reporttemplate){
		/****************************************************************************
                Function for Open any report template
	 Usage:
	    ReportTemplates.accessReportTemplates().openReportTemplate("abc");
		 *****************************************************************************/

		this.gotoReportTemplatePage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> ReportNames = wb.findElements(By.tagName("a"));
		int flag = 0;
		for(WebElement Name : ReportNames){
			System.out.println(Name.getText());
			if(Name.getText().equals(Reporttemplate)){
				flag = 1;
				TLM.accessTLM().addReport(" [ REPORT | openReportTemplate ] : Clicking done on the "+ Name.getText().trim() + " .. "
						,1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
				break;
			}
		}
		if(flag != 1){
			TLM.accessTLM().addReport(" [ REPORT | openReportTemplate ] : Report Template not find... ",1,"EQ",0, 1);
			}
		}
	/*************************
ExportReportTemplate
	 **************************/
	public void ExportReportTemplate(String ReporttemplateName){
		/*
		 ***************************************************************************
		                Function for Export of ExportReportTemplate
     	 Usage as :
     	   ReportTemplates.accessReportTemplates().ExportReportTemplate("abc");
		 ***************************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | ExportReportTemplate ] : Inside ExportReportTemplate API............ ",1);
		this.gotoReportTemplatePage();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		Table objTable=null;
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int coumn = objTable1.getColIdxOfHeader("Name");
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			objTable = new Table(tableElem);
			if(ReporttemplateName !="ALL"){
				if(objTable.getCellInstance(0,coumn)!=null &&objTable.getCellInstance(0,coumn).getText().trim().equals(ReporttemplateName)){
					WebUtility.accessWebUtility().editFormElementForLabel(tableElem,ReporttemplateName,"CheckBox","ON","Backward");
					break;
				}
			}
		}
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Export");
//		elementparser=ElementParser.accessParser().processElementAsForm("EXPORTFILEPATH");
//		wb=elementparser.getElementObj();
//		String FilePath=null;
//		try{
//			for (WebElement elem : wb.findElements(By.tagName("div"))) {
//				FilePath=elem.getText();
//
//				break;
//
//			}}
//
//		catch(Exception e){
//
//		}
//		TLM.accessTLM().addReport(" [ API | ExportReportTemplate  ] :File path where report template is exported is"+FilePath,1,"EQ",1, 1);
//		String[] Path=FilePath.split("Report template successfully exported to:");
//		String dest1=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/ReportTemplate/";
//		SuiteUtility.accessSuiteUtility().filecopy(Path[1].trim(),dest1);
//		return FilePath;

	}
	/********************
	 * editReportTemplate
	 ********************/
	//public void editReportTemplate(String ReportTemplateName,String sectionName,TreeMap<String,ArrayList<String>> Map){
	//	
	//	/*Usage:
	//		 * ArrayList<String> list = new ArrayList<String>();
	//		 * list.add("CheckBox");
	//		 * list.add("ON");
	//		 * ArrayList<String> list1 = new ArrayList<String>();
	//		 * list1.add("Checkbox");
	//		 * list1.add("Edit");
	//		 * list1.add("15000");
	//		 * TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
	//		 * TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
	//		 * innermap.put("Always Re-Attempt Aborted Tasks", list);
	//		 * innermap.put("Restrict number of maximum files for scheduling",list1);
	//		 * map.put("Session Policy", innermap);
	//	 * 
	//	 */
	//		this.objBrowser.objTLM.addReport("[ REPORT | editReportTemplate ]: This API is used for edit ReportTemplate  in Reports Section.....", 1);
	//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	//		WebElement wb = elementparser.getElementObj();
	//		this.gotoReportTemplatePage();
	//		Browser.getBrowserInstance().delay(5);
	//		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	//		wb = elementparser.getElementObj();
	//		List<WebElement> ReportNames = wb.findElements(By.tagName("a"));
	//		for(WebElement Name : ReportNames){
	//				if(Name.getText().equals(ReportTemplateName)){
	//					TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ Name.getText().trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
	//					break;
	//				}			
	//		}
	//		Browser.getBrowserInstance().delay(2);
	//		WebUtility.accessWebUtility().selectFormButton(wb, "Edit");
	//		Browser.getBrowserInstance().delay(2);
	//		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	//		wb = elementparser.getElementObj();
	//		for(String key : Map.keySet()){
	//			if(key.equals("1")){
	//				for(String value : Map.keySet()){
	//					if(key.equals("Template Name")){
	//						WebUtility.accessWebUtility().editFormElementForLabel(wb,key,"Edit",Map.get(key).get(value).get(0),"Forward");
	//					}
	//					if(key.equals("Description")){
	//						WebUtility.accessWebUtility().editFormElementForLabel(wb,key,"Edit",Map.get(key).get(value).get(0),"Forward");
	//					}
	//				}
	//			}
	//			else{
	//				for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
	//					if(elem.getText().equals(key)){
	//						System.out.println(WebUtility.accessWebUtility().clickElement(elem));
	//						break;
	//					}
	//				if(key.equals("Report Sections")){
	//						this.editReportsectionInReportTemplate(Map.get(key));
	//					}
	//				if(key.equals("Errors")){
	//						this.editErrorsInReportTemplate(Map.get(key));
	//					}
	//			}
	//			}}
	//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
	//			if(elem.getText().equals("Save")){
	//				WebUtility.accessWebUtility().clickElement(elem);
	//				break;
	//			}
	//			}
	// }
	//
	//private void editReportsectionInReportTemplate(TreeMap<String,ArrayList<String>> innerMap){
	//	
	//}
	//private void editErrorsInReportTemplate(TreeMap<String,ArrayList<String>> innerMap){
	//	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	//	WebElement wb = elementparser.getElementObj();
	//	List<WebElement> tableElem = wb.findElements(By.tagName("table"));
	//	Table objTable = new Table(tableElem.get(0));
	//	int Rowcount=objTable.getRowCount();
	//	for(String key : innerMap.keySet()){
	//		for(int row=0;row<Rowcount;row++){
	//			if(objTable.getCellInstance(row,0).getText().equals(key)){
	//				objTable.getCellInstance(row,1).getTagName();
	//			}
	//		}
	//		
	//	}}	
	//		

	public void EditReportTemplate(String Reporttemplate, TreeMap<String, TreeMap<String, ArrayList<String>>> map) {

		this.objBrowser.objTLM.addReport("ALB [Report Template::EditReportTemplate] : "
				+ "This API is used to EDIT Report Template ..",1);		

		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = elementparser1.getElementObj();
		List<WebElement> ReportNames = wb1.findElements(By.tagName("div"));
		for(WebElement Name : ReportNames){
			if(Name.getText().equals("Edit")){
				TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ Name.getText().trim() + " button ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		if(map.keySet().contains("Errors")){
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb2 = elementparser2.getElementObj();
			this.clickonSpan("Errors",wb2);
			for(String keys : map.get("Errors").keySet()){
				if(keys.equalsIgnoreCase("Available Columns")){
//					List<WebElement> listright = new ArrayList<WebElement>();			
//					ArrayList listcolumns  = map.get("Errors").get("Available Columns");
//					List<WebElement> listelem = wb.findElements(By.tagName("div"));											
//					for(WebElement elm : listelem){
//						if(elm.getAttribute("class")!=null && elm.getAttribute("class").equals("grbar rightbar nomargin")){
//							listright= elm.findElements(By.tagName("p"));
//						}
//					}			
//					//verify with the array list
//					List<WebElement> icons = wb.findElements(By.tagName("img"));
//					for(WebElement elm : listright){		
//						System.out.println("Element  =  "  + elm.getText());
//						if(listcolumns.contains(elm.getText())){
//							elm.click();
//							for(WebElement icon : icons){					
//								if(icon.getAttribute("src")!=null && icon.getAttribute("src").contains("icon_move-left.png")){
//									icon.click();
//									break;
//								}						
//							}					
//						}								
//					}	
					
					ArrayList listcolumns  = map.get("Errors").get("Available Columns");
					Browser.getBrowserInstance().delay(10);
					String xPath = "//p[text()='Current Columns']/parent::div/following-sibling::ul/li/span/p";
					List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
					for(WebElement e : elem) {
						if(listcolumns.contains(e.getText())){
							e.click();
	//						String imgXPATH = "//img[contains(@src,'icon_move-left')]";
							String imgXPATH = "//div[@class='move_left']";
							WebElement imgClick = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(imgXPATH));
							imgClick.click();
							
						}
					}

				}
				else if(keys.equalsIgnoreCase("Current Columns")){
					List<WebElement> listleft = new ArrayList<WebElement>();			
					ArrayList listcolumns  = map.get("Errors").get("Current Columns");
					WebUtility.accessWebUtility().delayForPageLoad();
					String xPath = "//p[text()='Available Columns']/parent::div/following-sibling::ul/li/span/p";
					List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
					for(WebElement e : elem) {
						if(listcolumns.contains(e.getText())){
							e.click();
//							String imgXPATH = "//img[contains(@src,'icon_move-right')]";
							String imgXPATH = "//div[@class='move_right']";
							WebElement imgClick = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(imgXPATH));
							imgClick.click();
							
						}
					}
//					List<WebElement> listelem = wb.findElements(By.tagName("div"));											
//					for(WebElement elm : listelem){
//						System.out.println("Column name  = " +  elm.getText());
//						if(elm.getAttribute("class")!=null && elm.getAttribute("class").equals("grbar rightbar nomargin")){
//							listleft= elm.findElements(By.tagName("p"));
//						}
//					}			
//					//verify with the array list
//					List<WebElement> icons = wb.findElements(By.tagName("img"));
//					for(WebElement elm : listleft){		
//						System.out.println("Element =  " + elm.getText());
//						if(listcolumns.contains(elm.getText())){						
//							elm.click();
//							for(WebElement icon : icons){					
//								if(icon.getAttribute("src")!=null && icon.getAttribute("src").contains("icon_move-right.png")){
//									icon.click();
//									break;
//								}
//							}					
//						}										
//					}		
				}
				if(keys.equalsIgnoreCase("Description")){
					ArrayList values = map.get("Errors").get("Description");
					WebUtility.accessWebUtility().editFormElementForLabel(wb, "Description", "Edit", values.get(0).toString(), "Forward");

				}

				if(keys.equalsIgnoreCase("Time Code Format")){
					ArrayList list  = map.get("Errors").get("Time Code Format");
					Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
					//Note:  class name might be changed 
					WebElement select = Browser.getBrowserInstance().getDriverInstance().findElement(By.className("timeCodeFormatSelect"));

					List<WebElement> options = select.findElements(By.tagName("option"));
					for(WebElement elem : options){
						switch(elem.getText()){
						case "hh:mm:ss:msec": if(!elem.isSelected()){
							if(list.contains(elem.getText())){
								//elem.sendKeys(Keys.chord(Keys.CONTROL, Keys.RETURN));

								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						else if(elem.isSelected()){
							if( !list.contains(elem.getText())){
								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						break;
						case "SMPTE hh:mm:ss:frame": if(!elem.isSelected()){
							if(list.contains(elem.getText())){
								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						else if(elem.isSelected()){
							if( !list.contains(elem.getText())){
								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						break;

						case "Frame Index": if(!elem.isSelected()){
							if(list.contains(elem.getText())){
								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						else if(elem.isSelected()){
							if( !list.contains(elem.getText())){
								action.keyDown(Keys.CONTROL).click(elem).keyUp(Keys.CONTROL).perform();
							}
						}
						break;
						default :  System.out.println("New element is added.");


						}
					}
				}
				if(keys.equalsIgnoreCase("Show Review Results")){
						ArrayList values = map.get("Errors").get("Show Review Results");
						WebUtility.accessWebUtility().editFormElementForLabel(wb, "Show Review Results", "CheckBox", values.get(0).toString(), "Forward");

					}
					if(keys.equalsIgnoreCase("Show Error Comments")){
						ArrayList values = map.get("Errors").get("Show Error Comments");
						WebUtility.accessWebUtility().editFormElementForLabel(wb, "Show Error Comments", "CheckBox", values.get(0).toString(), "Forward");

					}
					if(keys.equalsIgnoreCase("Include Thumbnails")){
						ArrayList values = map.get("Errors").get("Include Thumbnails");
						WebUtility.accessWebUtility().editFormElementForLabel(wb, "Include Thumbnails", "CheckBox", values.get(0).toString(), "Forward");

					}
					if(keys.equalsIgnoreCase("Sort Errors By")){
						ArrayList values = map.get("Errors").get("Sort Errors By");
						WebUtility.accessWebUtility().editFormElementForLabel(wb, "Sort Errors By", "Combo", values.get(0).toString(), "Forward");				
					}

				

			}
		}	
		
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb2 = elementparser2.getElementObj();
		List<WebElement> ReportNames2 = wb2.findElements(By.tagName("div"));
		for(WebElement Name : ReportNames2){
			if(Name.getText().equals("Save")){
				TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ Name.getText().trim() + " button ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
				break;
			}
		}
//		List<WebElement> buttons = wb.findElements(By.tagName("div"));
//		int flag=0;
//		List<WebElement> spanlist = null;
//		for(WebElement elm : buttons){
//			if(flag==1){break;}
//			if(elm.getAttribute("data-dojo-attach-point")!=null && elm.getAttribute("data-dojo-attach-point").equals("buttons")){
//				spanlist= elm.findElements(By.tagName("span"));
//				for(WebElement elment1 : spanlist){
//					flag=1;
//					if(elment1.getText()!=null && elment1.getText().equals("Save") ){
//						elment1.click();
//						break;
//					}
//				}
//
//			}
//		}		
	}
	public void clickonSpan(String string, WebElement wb) {
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("tab")){
				if(elem.getText().trim().equals("Errors")){
					TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ elem.getText().trim() + " button ",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
				
			}
		}
	}

	public void gotoPDFReportSettings() {

		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Reports")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(3);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem")
							&& element.getAttribute("menuitem").equals("Planner/Reports/PDFSettings")) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);

						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
	}
	
	public void deleteReportTemplate(String reporttempname)
	{
		Navigator.navigateTo("Report Templates");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(reporttempname), 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
	}
	
	public void openReportTemplateUsingXpath(String ReportTemplateName){
		Navigator.navigateTo("Report Templates");
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText(ReportTemplateName);
		for (WebElement el : elem) {
			if (el.isDisplayed()) {
				int ret = WebUtility.accessWebUtility().clickElement(el);
				this.objBrowser.objTLM.addReport(" opend "+ "\'ReportTemplateName\'", 1, "EQ", ret, 1);
				break;
			}
		}
		
	}
	
	public void addReportTemplateUsingXpath(String ReportTemplateName){
		if(master.UI_REST == "UI") {
			
		Navigator.navigateTo("Report Templates");
		Browser.getBrowserInstance().delay(3);
		// SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Add");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Add");
		WebElement setTemplateName = CommonUtility.getElement("Add_Template");
		int flag = WebUtilityNew.accessWebUtilityNew().setElementText(setTemplateName, ReportTemplateName);
		TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] :Report Template name is passed.}", 1, "EQ",
				flag , 1);

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("add");
		}
		else if(master.UI_REST == "REST") {
			RestApiCaller.accessRestApiCaller().addReportTemplate(ReportTemplateName, null);
			
		}
		
	}
	
	public void deleteReportTemplateUsingxpath(String ReportTemplateName){
			if(master.UI_REST == "UI") {
				Navigator.navigateTo("Report Templates");
				SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(ReportTemplateName);
				//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Delete");
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null,"Delete");
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
			}
			else if(master.UI_REST == "REST") {
				RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate(ReportTemplateName, null);
				
			}
	}
	
	 public void AddReportTemplateUsingRestAPI(String templateName) {
		 
		 String returnMsg = RestApiCaller.accessRestApiCaller().addReportTemplate(templateName, token);
		 TLM.accessTLM().addReport(" [ REPORT | TP_D_0122 ] :Exception in creating report template", 1, "EQ",
				returnMsg.contains("Report Template created successfully.") ? 1 : 0 , 1);
	 }
	 
	 public String getReportTemplateId(String name) {
			String id = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId(name, token);
			return id;
		}
		
		

}

