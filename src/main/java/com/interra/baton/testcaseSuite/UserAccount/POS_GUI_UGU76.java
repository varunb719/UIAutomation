package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU76 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the new owner of virtual smart folder which was created by delted user by putting more files in the folder");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU76");
		attributeMap.put("SVN_REVISION","BTN-30234");
	}
	
	public POS_GUI_UGU76(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU76.",	1);
		
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2", "admin_rights");	
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_55"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		SmartFolder.accessSmartFolder().openVirtualSmartFolder("Virtual_SF_55");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);		
		String [] account = {"user1"};
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		//Navigator.navigateTo("Users");	
		Navigator.navigateTo("Resource Ownership");
		Browser.getBrowserInstance().delay(8);
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Virtual Smart Folders");	
		//String xpath =  "//div[@data-dojo-attach-point='VirtualFolderBtn']//span[contains(text(),'Virtual Smart Folders')]";
		
		//String xpath = "//nav[@data-dojo-attach-point='leftBar']//tr[@data-dojo-attach-point='VSfRow']//div[@data-dojo-attach-point='VirtualFolderBtn']";
		//Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).click();
		WebElement ResourceOwnerShip_VSF = AccountsOR.getDisplayedElement("ResourceOwnerShip_VSF");
		int ret = WebUtility.accessWebUtility().clickElement(ResourceOwnerShip_VSF);
		TLM.accessTLM().addReport(
				"[UserAccount | Testcase - POS_GUI_UGU92] :  VSF Clicked.", 1, "EQ",
				ret, 1);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		String xpath1= "//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]";
		
		WebElement t1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1));
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU76] : it should get reallocated to user which deltes the owner of virtual smart folder i.e user2", 1,
				"EQ", (t1.getText().contains("user2")) ? 1:0, 1);
        
		
        
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
			
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Browser.getBrowserInstance().delay(3);
		try{
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_55");
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Delete Virtual smart Folder",1,"EQ",1,0 );
		}
		
     }

}
