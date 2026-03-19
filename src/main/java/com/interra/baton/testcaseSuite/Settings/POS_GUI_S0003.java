package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.sustainableLib.Browser;


public class POS_GUI_S0003 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that SMTP Server Settings link is working fine...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0003,POS_GUI_S0004,POS_GUI_S0005");
		attributeMap.put("SVN_REVISION",">");	
	}
	
	public POS_GUI_S0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
	
	
	
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S0003.",1);
		TreeMap<String, String> Defaultvalue2 =  new TreeMap<String, String>();
		Defaultvalue2 = NetworkServices.accessNetworkSer().GetSMTPServerSettings(1);
		
		if(Defaultvalue2.containsKey("Baton Email Id") && Defaultvalue2.containsKey("SMTP Server") && Defaultvalue2.containsKey("Port") 
				&& Defaultvalue2.containsKey("SMTP Account") && Defaultvalue2.containsKey("Security") && Defaultvalue2.containsKey("Password")){
			TLM.accessTLM().addReport("[ STEP | executeTestcase ] : Verify that SMTP Server Settings link is working fine.", 1, "EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[ STEP | executeTestcase ] : Verify that SMTP Server Settings link is working fine.", 1, "EQ",0, 1);
		}		
		
		/*************************
		 	POS_GUI_S04 ,POS_GUI_O5
		 *************************/
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
		SMTP_ServerMAP.put("Baton Email Id *","btnreg1@nda.interraSystems.com");
		SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
		SMTP_ServerMAP.put("Port *","25");
//		SMTP_ServerMAP.put("SMTP Account","ACCOUNT");
		NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
		TreeMap<String, String> ChangedValues = NetworkServices.accessNetworkSer().GetSMTPServerSettings(0);
		int flag = 0;
		if(SMTP_ServerMAP.get("Baton Email Id *").equals(ChangedValues.get("Baton Email Id"))){
			if(SMTP_ServerMAP.get("Port *").equals(ChangedValues.get("Port"))){
//				if(SMTP_ServerMAP.get("SMTP Account").equals(ChangedValues.get("SMTP Account"))){
					if(SMTP_ServerMAP.get("SMTP Server *").equals(ChangedValues.get("SMTP Server"))){
						flag = 1;
					}
				}
			}
		TLM.accessTLM().addReport("[ STEP | executeTestcase ] : Verify that user is able to edit SMTP Server Settings.", 1, "EQ",
				flag, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S03 ..... ",1); 
		TreeMap<String,String> SMTP_ServerMAP = new TreeMap<String, String>();
		SMTP_ServerMAP.put("Baton Email Id *","btnreg4@nda.interraSystems.com");
		SMTP_ServerMAP.put("SMTP Server *","192.168.4.181");
		SMTP_ServerMAP.put("Port *","25");
		SMTP_ServerMAP.put("SMTP Account","");
		NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
     }
}