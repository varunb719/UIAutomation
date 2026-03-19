package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class TemplateREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public TemplateREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	public HashMap<String, String> getReportTemplate(String token) {
		HashMap<String, String> returnMap = new HashMap<>();
		TLM.accessTLM().addReport("[TemplateREST] Calling getReportTemplate api....", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates";
		Response resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object obj = resp.getBody().as(Object.class);
		Map<Object, Object> dataMap = new HashMap<Object, Object>();
		ParseObject.getJSONMap(obj, "template_name", "id", dataMap);
		for (Object x : dataMap.keySet()) {
			returnMap.put((String) x, (String) dataMap.get(x));
		}
		return returnMap;
	}

	/** UnExposed API **/
	public HashMap<String, String> getEmailTemplate(String token) {
		HashMap<String, String> returnMap = new HashMap<>();
		TLM.accessTLM().addReport("[TemplateREST] Calling getEmailTemplate api....", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates";
		Response resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object obj = resp.getBody().as(Object.class);
		Map<Object, Object> dataMap = new HashMap<Object, Object>();
		ParseObject.getJSONMap(obj, "name", "id", dataMap);
		for (Object x : dataMap.keySet()) {
			returnMap.put((String) x, (String) dataMap.get(x));
		}
		return returnMap;
	}

	public String getGivenReportTemplateId(String name, String token) {
		HashMap<String, String> returnMap = this.getReportTemplate(token);
		return returnMap.get(name);
	}

	public String getGivenEmailTemplateId(String name, String token) {
		HashMap<String, String> returnMap = this.getEmailTemplate(token);
		return returnMap.get(name);
	}

	/**
	 * @return Add a user in user account
	 */
	public String addEmailTemplate(HashMap<Object, Object> emailTemplate, String token) {
		TLM.accessTLM().addReport("[TemplateREST] Calling addEmailTemplate api....", 1);
		JSONObject outerJson = new JSONObject();
		JSONObject innerJson = new JSONObject(emailTemplate);
		outerJson.put("template_data", innerJson);
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, outerJson, token);
		Object asc = resp.getBody().as(Object.class);
		System.out.println(asc);
		if (resp.getStatusCode() == 201) {
			returnMsg = "Email Template created successfully.";
		}
		return returnMsg;
	}

	public String deleteListOfEmailTemplate(ArrayList<String> nameList, String token) {
		TLM.accessTLM().addReport("[TemplateREST] Calling deleteReportTemplate api...", 1);
		ArrayList<String> idList = new ArrayList<>();
		for (String name : nameList) {
			idList.add(this.getGivenEmailTemplateId(name, token));
		}
		String returnMsg = null;
		Response resp = null;
		JSONObject templateJson = new JSONObject();
		templateJson.put("template_ids", idList);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates";
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, templateJson, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Report Template deleted successfully.";
		}
		return returnMsg;
	}

	public String deleteGivenReportTemplate(String name, String token) {
		TLM.accessTLM().addReport("[TemplateREST] Calling deleteReportTemplate api...", 1);
		Object reportTemplateID = this.getGivenReportTemplateId(name, token);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/" + reportTemplateID;
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Report Template deleted successfully.";
		}
		return returnMsg;
	}

	public String addReportTemplate(String name, String token) {
		TLM.accessTLM().addReport("[TemplateREST] Calling addEmailTemplate api....", 1);
		JSONObject templateJson = new JSONObject();
		templateJson.put("template_name", name);
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, templateJson, token);
		Object asc = resp.getBody().as(Object.class);
		System.out.println(asc);
		if (resp.getStatusCode() == 201) {
			returnMsg = name + " Report Template created successfully.";
		}
		return returnMsg;
	}

	public String updateHiddenSetting(JSONObject obj_hidden_settings, String token) {
		// TODO Auto-generated method stub
		TLM.accessTLM().addReport("[TemplateREST] Calling updateHiddenSetting api....", 1);
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/hidden_setting";
		Response resp = RestCall.accessRestCall().doPatch(this.urlToRead, obj_hidden_settings, token);
		Object asc = resp.getBody().as(Object.class);
		System.out.println(asc);
		if (resp.getStatusCode() == 200) {
			returnMsg = "Hidden Setting Updated.";
		}
		return returnMsg;
	}
	public String actionOnReportTemplate(String ReportTemplate, String CopyReportTemplate, String action, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate api....", 1);
		String returnMsg = null;
		Object reportTemplateID = this.getGivenReportTemplateId(ReportTemplate, token);
		
		JSONObject jsonObject = new JSONObject();		
		jsonObject.put("action", action);
		jsonObject.put("existing_template_id", reportTemplateID);
		jsonObject.put("new_template_name",CopyReportTemplate);
		
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
			String responseBody = resp.getBody().asString();
			//return "TP action performed " + actionName; 
		return resp.getBody().asString();	
	}
	
	public String updateReportTemplate(String templateName, JSONObject jsonObject, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate api....", 1);
		Object reportTemplateID = this.getGivenReportTemplateId(templateName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/"+reportTemplateID;
		Response resp = null;
		resp = RestCall.accessRestCall().doPatch(this.urlToRead, jsonObject,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
			String responseBody = resp.getBody().asString();
			//return "TP action performed " + actionName; 
		return resp.getBody().asString();
		
	}
	

	
	public List<Map<String, Object>> getListOfAllEmailTemplate(String token) {

	    TLM.accessTLM().addReport("[TemplateREST] Calling getEmailTemplate api....", 1);
	    String url = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates";
	    Response resp = RestCall.accessRestCall().doGet(url, token);
	    List<Map<String, Object>> resultList = new ArrayList<>();
	    try {
	        List<Object> rawList = resp.getBody().as(List.class);
	        for (Object obj : rawList) {
	            Map<String, Object> map = (Map<String, Object>) obj;
	            resultList.add(map);
	        }
	    }
	    catch (Exception e) {
	        TLM.accessTLM().addReport("[ERROR] Parsing email templates failed: " + e.getMessage(), 1);
	        e.printStackTrace();
	    }

	    return resultList;
	}

	public String actionOnEmailTemplate(String EmailTemplate, String CopyEmailTemplate, String action, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate api....", 1);
		String returnMsg = null;
		Object reportTemplateID = this.getGivenEmailTemplateId(EmailTemplate, token);		
		JSONObject jsonObject = new JSONObject();		
		jsonObject.put("action", action);
		jsonObject.put("existing_template_id", reportTemplateID);
		jsonObject.put("new_template_name",CopyEmailTemplate);		
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
			String responseBody = resp.getBody().asString();
			//return "TP action performed " + actionName; 
		return resp.getBody().asString();	
	}
	
	
	public String actionOnEmailTemplateRestore(String EmailTemplate,  String action, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate Report api....", 1);

	    JSONObject jsonObject = new JSONObject();
	    jsonObject.put("action", action);

	    // Convert single template into a JSON array
	    JSONArray templateArray = new JSONArray();
	    templateArray.put(EmailTemplate);
	    jsonObject.put("template_names", templateArray);

	    String urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/emailtemplates/actions";
	    Response resp = RestCall.accessRestCall().doPost(urlToRead, jsonObject, token);

		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
			String responseBody = resp.getBody().asString();
			//return "TP action performed " + actionName; 
		return resp.getBody().asString();	
	}
	
	public String importReportTemplate(String ReportTemplate, Boolean override, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate api....", 1);
		String reportTemplatePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() +File.separator+"batonDump"+File.separator+"ReportTemplate"+File.separator+ReportTemplate;
		File file = new File(reportTemplatePath);
		JSONObject jsonObject = new JSONObject();		
		jsonObject.put("action", "import");
		jsonObject.put("file_name", ReportTemplate);
		jsonObject.put("override", override);
		jsonObject.put("file", file);

		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/actions";
		resp = RestCall.accessRestCall().doPost_UsingMultipartGeneric(this.urlToRead, jsonObject,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
		return resp.getBody().asString();	
	}

	public String updateLogoImageInReportTemplate(JSONObject jsonLogo) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling actionOnReportTemplate api....", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/report_logos";
		
		String base64Image = null;
		String imagePath = jsonLogo.getString("logofilepath");
	    if (imagePath != null && !imagePath.trim().isEmpty()) {
	        // Only try reading if valid path
	        byte[] fileContent = null;
			try {
				fileContent = Files.readAllBytes(Paths.get(imagePath));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        base64Image = Base64.getEncoder().encodeToString(fileContent);
	    } else {
	        // Path is empty → put default or skip
	        base64Image = "";
	    }
	    
	 // Prepare request body
	    JSONObject outerJson = new JSONObject();

	    outerJson.put("logo_data", base64Image);
	    outerJson.put("caption", jsonLogo.get("caption"));
	    Response responseBody = RestCall.accessRestCall().doPatch(this.urlToRead, outerJson, TRM.BatonToken);
	    String res = responseBody.getBody().asString();
	    System.out.println(responseBody.getStatusCode());
	    System.out.println(res);
		return res;
		
		
	}

	public String deleteUploadedLogo(JSONObject json) {
		TLM.accessTLM().addReport("[TemplateREST] Calling deleteUploadedLogo api to uploaded Images in Report Template...", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/report_logos";
		String returnMsg = null;
		Response resp = null;
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, json, null);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Logos deleted successfully.";
		}
		return returnMsg;
	}
	
	
	
	public String updateReportTemplateBySchema(
	        String templateName,
	        List<String> sectionsToDisable
	        ) {

		String token = null;
	    // 1️⃣ Build full schema (like Postman)
	    JSONObject payload =
	            createFullReportTemplateSchema(sectionsToDisable);

	    System.out.println(payload);

	    // 2️⃣ PATCH
	    Object reportTemplateID =
	            this.getGivenReportTemplateId(templateName, token);

	    this.urlToRead = this.objBrowser.getBrowserURL()
	            + "/api/v1/reporttemplates/" + reportTemplateID;

	    Response resp = RestCall.accessRestCall()
	            .doPatch(this.urlToRead, payload, token);

	    return "Report Template update "
	            + (resp.getStatusCode() == 200 ? "successful" : "failed");
	}

	private JSONObject createFullReportTemplateSchema(
	        List<String> sectionsToDisable) {

	    JSONObject schema = new JSONObject();

	    schema.put("show_error_type", "both");
	    schema.put("show_timezone", true);
	    schema.put("report_language", "English");
	    schema.put("show_full_media_filepath", true);
	    schema.put("show_multiline_cc", false);
	    schema.put("errors_sort_ascending", false);
	    schema.put("show_cover_page", true);
	    schema.put("format_specific_report", false);
	    schema.put("errors_sort_attr", "Duration");
	    schema.put("show_error_comments", true);
	    schema.put("show_ignored_error", false);
	    schema.put("detailed_stats_data", true);
	    schema.put("show_toc", true);
	    schema.put("include_thumbnails", true);
	    schema.put("show_tp_description", false);

	    schema.put("timecode_format",
	            new JSONArray().put("SMPTE hh:mm:ss:frame"));

	    // 🔥 MUST be STRING
	    schema.put(
	            "report_template",
	            buildReportTemplateString(sectionsToDisable)
	    );

	    return schema;
	}
	private String buildReportTemplateString(
	        List<String> sectionsToDisable) {

	    JSONArray children = new JSONArray();

	    children.put(root("Summary Page", sectionsToDisable));
	    children.put(root("Compact Report Summary", sectionsToDisable));
	    children.put(root("Comments", sectionsToDisable));
	    children.put(root("Content Layout", sectionsToDisable));
	    children.put(root("Timeline", sectionsToDisable));
	    children.put(root("Statistics", sectionsToDisable));

	    children.put(section("Container", "container", new String[]{
	            "Conformance Errors",
	            "Container Errors",
	            "Format Specific Errors",
	            "Container Information"
	    }, sectionsToDisable));

	    children.put(section("Video", "video", new String[]{
	            "Video Conformance Errors",
	            "Video Description Errors",
	            "Video Format Specific Errors",
	            "Video Quality Errors",
	            "Video Information",
	            "Video Preview"
	    }, sectionsToDisable));

	    children.put(section("Audio", "audio", new String[]{
	            "Audio Conformance Errors",
	            "Audio Description Errors",
	            "Audio Format Specific Errors",
	            "Audio Quality Errors",
	            "Audio Information"
	    }, sectionsToDisable));

	    children.put(section("Data", "data", new String[]{
	            "Data Errors",
	            "Data Information"
	    }, sectionsToDisable));

	    children.put(section("Image", "image", new String[]{
	            "Image Conformance Errors",
	            "Image Description Errors",
	            "Image Format Specific Errors",
	            "Image Quality Errors",
	            "Image Information",
	            "Image Preview"
	    }, sectionsToDisable));

	    children.put(root("SCTE", sectionsToDisable));
	    children.put(root("Scene Change", sectionsToDisable));
	    children.put(root("Flashiness Report", sectionsToDisable));

	    JSONObject reportRoot = new JSONObject();
	    reportRoot.put("name", "Report");
	    reportRoot.put("type", "report");
	    reportRoot.put("children", children);

	    JSONArray wrapper = new JSONArray();
	    wrapper.put(reportRoot);

	    return wrapper.toString();
	}

	private JSONObject root(String name, List<String> disable) {
	    JSONObject o = new JSONObject();
	    o.put("name", name);
	    o.put("type", "root");

	    if (!disable.contains(name)) {
	        o.put("checked", "true");
	    }
	    // else: checked REMOVED

	    return o;
	}



	private JSONObject section(
	        String sectionName,
	        String childType,
	        String[] children,
	        List<String> disable) {

	    JSONObject section = new JSONObject();
	    section.put("name", sectionName);
	    section.put("type", "section");

	    boolean disableSection = disable.contains(sectionName);

	    // ✅ checked only if NOT disabled
	    if (!disableSection) {
	        section.put("checked", "true");
	    }

	    JSONArray arr = new JSONArray();

	    for (String c : children) {
	        JSONObject child = new JSONObject();
	        child.put("name", c);
	        child.put("type", childType);

	        // 🔥 KEY LOGIC
	        // If section disabled OR child disabled → REMOVE checked
	        if (!disableSection && !disable.contains(c)) {
	            child.put("checked", "true");
	        }
	        // else: DO NOTHING → checked REMOVED

	        arr.put(child);
	    }

	    section.put("children", arr);
	    return section;
	}

	public Object GetGivenReportTemplateData(String templateName, String token) {
		TLM.accessTLM().addReport("[ TemplateREST ] calling GetGivenReportTemplateData api....", 1);
		Object reportTemplateID = this.getGivenReportTemplateId(templateName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/"+reportTemplateID;
		Response resp = null;
		resp = RestCall.accessRestCall().doGet(this.urlToRead,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
		return resp.getBody().asString();
		
	}

	public String restoreReportTemplate(JSONArray ReportTemplates, String token) {
		TLM.accessTLM().addReport("[ TemplateREST ] calling actionOnReportTemplate api....", 1);
		JSONObject jsonObject = new JSONObject();		
		jsonObject.put("action", "restore");
		jsonObject.put("template_names",ReportTemplates);
		
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reporttemplates/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject,  token);
		
		if(resp.getStatusCode() == 200)
			System.out.println(resp.getBody().asString());
		return resp.getBody().asString();	
	}

	
}
