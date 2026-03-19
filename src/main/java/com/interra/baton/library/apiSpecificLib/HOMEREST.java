package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class HOMEREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public HOMEREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	
	public String changePassword(String oldPassword, String newPassword , String token) {
	    TLM.accessTLM().addReport("[UserAccountREST] Calling changePassword API...", 1);

	    // Prepare request body
	    JSONObject changePasswordObj = new JSONObject();
	    changePasswordObj.put("old_password", oldPassword);
	    changePasswordObj.put("new_password", newPassword);

	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users";

	    Response resp = RestCall.accessRestCall().doPatch(this.urlToRead, changePasswordObj, TRM.BatonToken);
	    
	    int responseCode = resp.getStatusCode();

	    if (responseCode == 200) {
	        return "Password changed successfully.";
	    }

	   
	    return "Failed to change password. Status Code: " + responseCode;
	}

	

}