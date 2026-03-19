package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_O054 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Copy button Pop-up on Report Templates page gets closed on pressing Esc key"
				+ "Verify that Import->Browse Pop-up on Report Templates page gets closed on pressing Esc key"
				+ "Verify that Delete Pop-up on Report Templates page gets closed on pressing Esc key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O054, POS_GUI_O055, POS_GUI_O056");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O054 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O054, POS_GUI_O055, POS_GUI_O056",	1);

		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		Table objTable=null;
		
		/**  POS_GUI_O054. **/
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int coumn = objTable1.getColIdxOfHeader("Name");
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			objTable = new Table(tableElem);
			if(objTable.getCellInstance(0,coumn)!=null &&objTable.getCellInstance(0,coumn).getText().trim().equals("Detailed Report")){
				WebUtility.accessWebUtility().editFormElementForLabel(tableElem,"Detailed Report","CheckBox","ON","Backward");
				break;
			}
		}
		WebUtility.accessWebUtility().selectFormButton(null, "Copy");
		Browser.getBrowserInstance().delay(5);
		
		/**  Check for Copy Report Template Pop-Up. **/
		int rpt_template_pop_flag = 0;
		WebElement rpt_tmplte_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(rpt_tmplte_pop != null)
		{
			rpt_template_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Copy Report Template pop-up has been opened successfully!!.",1,"EQ", rpt_template_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Report Template Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Copy Report Template pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == rpt_tmplte_pop ? 1:0), 0);
		
		/** ************************************************************************************************************************** **/
		
		/**  POS_GUI_O055. **/
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Import");
		
		
		/**  Check for Copy Report Template Pop-Up. **/
		rpt_template_pop_flag = 0;
		rpt_tmplte_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(rpt_tmplte_pop != null)
		{
			rpt_template_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Import Report Template create pop-up has been opened successfully!!.",1,"EQ", rpt_template_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Report Template Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Import Report Template pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == rpt_tmplte_pop ? 1:0), 0);
		
		
		/** ************************************************************************************************************************** **/
		
		/**  POS_GUI_O056. **/
		
		tableElement.clear();
		tableElement = wb.findElements(By.tagName("table"));
		objTable1 = new Table(tableElement.get(0));
		coumn = objTable1.getColIdxOfHeader("Name");
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
			objTable = new Table(tableElem);
			if(objTable.getCellInstance(0,coumn)!=null &&objTable.getCellInstance(0,coumn).getText().trim().equals("Detailed Report")){
				WebUtility.accessWebUtility().editFormElementForLabel(tableElem,"Detailed Report","CheckBox","ON","Backward");
				break;
			}
		}
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		
		
		/**  Check for Copy Report Template Pop-Up. **/
		rpt_template_pop_flag = 0;
		rpt_tmplte_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(rpt_tmplte_pop != null)
		{
			rpt_template_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Delete Report Template pop-up has been opened successfully!!.",1,"EQ", rpt_template_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Report Template Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Delete Report Template pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == rpt_tmplte_pop ? 1:0), 0);
	
		
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O054",1); 
     }
}

