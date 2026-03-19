package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;

import com.interra.baton.controller.TLM;

public class RMLParser {

	// Local Variables Declaration
	private static RMLParser objRMLParser = null;

	// Class constructor declared here
	private RMLParser() {
	}

	public static RMLParser accessRMLParser() {
		if (objRMLParser == null) {
			synchronized (RMLParser.class) {
				if (objRMLParser == null) {
					objRMLParser = new RMLParser();
				}
			}
		}
		return objRMLParser;
	}
	
	/* ---------- Loaders ---------- */

    public Document load(File rmlFile) {
    	// parse fragment as XML
    	Document doc;
        try {
            doc = Jsoup.parse(rmlFile, "UTF-8", "", org.jsoup.parser.Parser.xmlParser());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
		return doc;
    }


    public Map<String, Map<String, List<String>>> parseTemplates(File rmlFile) {
    	// parse fragment as XML
	    Document doc = this.load(rmlFile);

        Map<String, Map<String, List<String>>> result = new LinkedHashMap<>();

        for (Element pageTemplate : doc.select("pageTemplate")) {
            String id = pageTemplate.attr("id");

            List<String> imageFiles = new ArrayList<>();
            for (Element img : pageTemplate.select("image[file]")) {
                imageFiles.add(img.attr("file"));
            }

            List<String> drawStrings = new ArrayList<>();
            for (Element ds : pageTemplate.select("drawString")) {
                String text = ds.text().trim();
                if (!text.isEmpty()) {
                    drawStrings.add(text);
                }
            }

            Map<String, List<String>> inner = new LinkedHashMap<>();
            inner.put("images", imageFiles);
            inner.put("drawStrings", drawStrings);

            result.put(id, inner);
        }

        return result;
    }
    
	public Map<String, String> getCoverPageData(File rmlFile){
		// parse fragment as XML
	    Document doc = this.load(rmlFile);
	
	    Element table = doc.selectFirst("blockTable[style=coverPageInfoTable]");
	    Map<String, String> info = new LinkedHashMap<>();
	
	    if (table != null) {
	        for (Element row : table.select("tr")) {
	            Element para = row.selectFirst("para");
	            if (para == null) continue;
	
	            String text = para.text().trim();          // e.g. "File Name: 10 minutes.mxf"
	            // split on first ':' (supports both ":" and " :")
	            int idx = text.indexOf(':');
	            if (idx > 0) {
	                String key = text.substring(0, idx).trim();       // "File Name"
	                String value = text.substring(idx + 1).trim();    // "10 minutes.mxf"
	                info.put(key, value);
	            }
	        }
	    }
		return info;
	}

	public Map<String, List<String>> getTableOfContents(File rmlFile){
		// parse fragment as XML
		// parse fragment as XML
	    Document doc = this.load(rmlFile);
	
	    Element tocTable = doc.selectFirst("blockTable[style=tableOfContentsTable]");
	    Map<String, String> info = new LinkedHashMap<>();
	
	    Map<String, List<String>> result = new LinkedHashMap<>();
        if (tocTable == null) return result;

        String currentParent = null;

        for (Element row : tocTable.select("tr")) {
            Element link = row.selectFirst("Link");
            if (link == null) continue;

            String text = link.text().trim();     // visible text
            Element para = row.selectFirst("para");
            String leftIndent = para != null ? para.attr("leftIndent") : "";

            boolean isChild = false;
            if (!leftIndent.isEmpty()) {
                try {
                    isChild = Integer.parseInt(leftIndent) > 0;
                } catch (NumberFormatException ignored) { }
            }

            if (!isChild) {
                // new parent section
                currentParent = text;
                result.putIfAbsent(currentParent, new ArrayList<>());
            } else if (currentParent != null) {
                // child under current parent
                result.get(currentParent).add(text);
            }
        }
        return result;
	}
	
	public Map<Integer, Map<String, String>> parseContentHierarchy(File rmlFile) {
		// parse fragment as XML
	    Document doc = this.load(rmlFile);
        // get the content hierarchy table
        Element table = doc.selectFirst("blockTable[style=contentHierarchyTable]");
        Map<Integer, Map<String, String>> result = new LinkedHashMap<>();
        if (table == null) return result;

        Elements rows = table.select("tr");
        if (rows.isEmpty()) return result;
        // first row contains the headers: Format | ID | Errors | Warnings
        Element headerRow = rows.get(0);
        Elements headerTds = headerRow.select("td");
        String[] headers = new String[headerTds.size()];
        for (int i = 0; i < headerTds.size(); i++) {
            headers[i] = headerTds.get(i).text().trim();
        }
        int index = 1; // 1-based key as you requested
        // start from 1 to skip header row
        for (int r = 1; r < rows.size(); r++) {
            Element row = rows.get(r);
            Elements tds = row.select("td");
            // skip rows that do not match the data pattern (e.g. "Source Package ID = 2")
            if (tds.size() < headers.length) {
                continue;
            }
            Map<String, String> rowMap = new LinkedHashMap<>();
            for (int c = 0; c < headers.length; c++) {
                Element cell = tds.get(c);
                // "Format" is inside <para>, others may be direct text
                String value;
                Element para = cell.selectFirst("para");
                if (para != null) {
                    value = para.text().trim();
                } else {
                    value = cell.text().trim();
                    if (value.isEmpty()) {
                        value = null; // treat empty as null for ID
                    }
                }
                rowMap.put(headers[c], value);
            }
            result.put(index++, rowMap);
        }
        return result;
    }
	
	private static boolean matchesTitle(String headerText, String expectedTitle) {
	    headerText = headerText.trim();
	    expectedTitle = expectedTitle.trim();

	    // get section number (e.g. "4.") and last word (e.g. "MXF")
	    String[] hParts = headerText.split("\\s+");
	    String[] eParts = expectedTitle.split("\\s+");
	    if (hParts.length == 0 || eParts.length == 0) return false;

	    String hNum  = hParts[0];                          // "4."
	    String eNum  = eParts[0];                          // "4."
	    String hLast = hParts[hParts.length - 1];          // "MXF"
	    String eLast = eParts[eParts.length - 1];          // "MXF"

	    return hNum.equals(eNum) && hLast.equalsIgnoreCase(eLast);
	}

	// parse key/value rows of infoReportStyle1
	private static Map<String, String> extractInfoTable(Element infoTable) {
	    Map<String, String> map = new LinkedHashMap<>();
	    for (Element row : infoTable.select("tr")) {
	        Elements tds = row.select("> td");
	        if (tds.size() < 2) continue;

	        String key = tds.get(0).text().trim();
	        if (key.isEmpty()) continue;

	        Element nestedTable = tds.get(1).selectFirst("blockTable");
	        String value;
	        if (nestedTable == null) {
	            value = tds.get(1).text().trim();
	        } else {
	            value = nestedTable.text().trim();
	        }
	        if (!value.isEmpty()) {
	            map.put(key, value);
	        }
	    }
	    return map;
	}


	public Map<String, String> parseVerificationSummary(File rmlFile) {
		Document doc = this.load(rmlFile);
        Map<String, String> summary = new LinkedHashMap<>();
        // 1) Find the header "1. Verification Summary"
        Element headerTable = doc.select("blockTable[style=itemHeaderTable1]")
                .stream()
                .filter(bt -> bt.selectFirst("td[fontName=Segoe_Bold]") != null
                        && bt.selectFirst("td[fontName=Segoe_Bold]").text().trim()
                               .contains("Summary"))
                .findFirst()
                .orElse(null);

        if (headerTable == null) {
            return summary;
        }
        
        // Garima added for complete path show ****** 
        Element pathTable = headerTable.nextElementSibling();
        while (pathTable != null && !("blockTable".equals(pathTable.tagName()) && "reportSummaryTable".equals(pathTable.attr("style")))) {
            pathTable = pathTable.nextElementSibling();
        }
        if (pathTable != null) {
            String fullPath = pathTable.text().trim();
            if (!fullPath.isEmpty()) summary.put("Content Full Path", fullPath);
        }
        
        

        // Garima added for complete path show ****** End  
        // 2) Find the reportSummaryTable after header (for full file path if needed)
        Element cursor = headerTable.nextElementSibling();
        Element summaryDoubleTable = null;
        while (cursor != null) {
            if ("blockTable".equals(cursor.tagName())
                    && "summaryDoubleTable".equals(cursor.attr("style"))) {
                summaryDoubleTable = cursor;
                break;
            }
            cursor = cursor.nextElementSibling();
        }
        if (summaryDoubleTable == null) {
            return summary;
        }
        // 3) Extract key/value pairs from summaryDoubleTable
        for (Element row : summaryDoubleTable.select("tr")) {
            Elements tds = row.select("> td");
            if (tds.size() >= 2) {
                String key1 = tds.get(0).text().trim();
                String val1 = tds.get(1).text().trim();
                if (!key1.isEmpty() && !val1.isEmpty()) {
                    summary.put(key1, val1);
                }
            }
            if (tds.size() >= 5) {
                String key2 = tds.get(3).text().trim();
                String val2 = tds.get(4).text().trim();
                if (!key2.isEmpty() && !val2.isEmpty()) {
                    summary.put(key2, val2);
                }
            }
        }
        return summary;
    }

	
	public Map<String, List<Map<String, String>>> parseCompactReport(File rmlFile) {
		Document doc = this.load(rmlFile);
        Map<String, List<Map<String, String>>> result = new LinkedHashMap<>();

        // 1) Find "3. Compact Report" header blockTable
//        Element compactHeader = doc.select("blockTable[style=itemHeaderTable1] td[fontName=Segoe_Bold]")
//                .stream()
//                .filter(e -> e.text().trim().equals("3. Compact Report"))
//                .map(e -> e.closest("blockTable"))
//                .findFirst()
//                .orElse(null);
        
        // Garima added 3 was static- Add regex for dynamic handle
        String compactRegex = "^\\d+\\.?\\s*Compact\\s+Report$";

        Element compactHeader = doc
                .select("blockTable[style=itemHeaderTable1] td[fontName=Segoe_Bold]")
                .stream()
                .filter(e -> e.text().trim().matches(compactRegex))
                .map(e -> e.closest("blockTable"))
                .findFirst()
                .orElse(null);

        if (compactHeader == null) return result;
        // 2) From there, walk through siblings, collecting all itemHeaderTable2 + next normalTable
        Element cursor = compactHeader.nextElementSibling();
        while (cursor != null) {
            // stop if next top-level header appears (e.g. "4. Container - MXF")
            if ("blockTable".equals(cursor.tagName())
                    && "itemHeaderTable1".equals(cursor.attr("style"))) {
                break;
            }
            // found a sub-section header like "Container | MXF", "Audio", "Video | MPEG2 Video..."
            if ("blockTable".equals(cursor.tagName())
                    && "itemHeaderTable2".equals(cursor.attr("style"))) {

                Element headerCell = cursor.selectFirst("td[fontName=Segoe_Bold]");
                if (headerCell != null) {
                    String sectionName = headerCell.text().trim();
                    // find the first normalTable after this header (the check/status table)
                    Element table = cursor.nextElementSibling();
                    while (table != null &&
                           !("blockTable".equals(table.tagName())
                             && "normalTable".equals(table.attr("style")))) {
                        // break if we hit next header instead of a table
                        if ("blockTable".equals(table.tagName())
                                && ("itemHeaderTable2".equals(table.attr("style"))
                                    || "itemHeaderTable1".equals(table.attr("style")))) {
                            table = null;
                            break;
                        }
                        table = table.nextElementSibling();
                    }

                    if (table != null) {
                        List<Map<String, String>> rows = parseCompactTable(table);
                        result.put(sectionName, rows);
                    }
                }
            }
            cursor = cursor.nextElementSibling();
        }
        return result;
	    }

    private static List<Map<String, String>> parseCompactTable(Element table) {
	        List<Map<String, String>> rows = new ArrayList<>();
	        Elements trList = table.select("tr");
	        if (trList.isEmpty()) return rows;

	        // header row
	        Elements headerTds = trList.get(0).select("td");
	        List<String> headers = new ArrayList<>();
	        for (int i = 0; i < headerTds.size(); i++) {
	            String h = headerTds.get(i).text().trim();
	            if (h.isEmpty()) {
	                h = "col" + (i + 1); // fallback name
	            }
	            headers.add(h);
	        }
	        // data rows
	        for (int r = 1; r < trList.size(); r++) {
	            Elements tds = trList.get(r).select("td");
	            if (tds.isEmpty()) continue;

	            Map<String, String> row = new LinkedHashMap<>();
	            int maxCols = Math.min(tds.size(), headers.size());

	            for (int c = 0; c < maxCols; c++) {
	                Element cell = tds.get(c);
	                String header = headers.get(c);

	                // 1) nested compactInnerTable / info tables
	                Element innerTable = cell.selectFirst("blockTable");
	                String value;
	                if (innerTable != null) {
	                    value = innerTable.text().trim();
	                } else {
	                    // 2) first para text if present
	                    Element para = cell.selectFirst("para");
	                    if (para != null) {
	                        value = para.text().trim();
	                    } else {
	                        // 3) fallback to cell text
	                        value = cell.text().trim();
	                    }
	                }

	                row.put(header, value);
	            }
	            if(row.keySet().size() == headers.size())
	            	rows.add(row);
	        }
	        return rows;
	    }

    
    /**
     * For a given top header, e.g. "Content Details", returns all child data
     * until the next header of the same level.
     */
    public Map<String, Object> getHeaderChildren(File rmlFile, String headerText) {
    	// parse fragment as XML
	    Document doc = this.load(rmlFile);
        Map<String, Object> children = new LinkedHashMap<>();

        // 1) Find the main header block: style=itemHeaderTable1 with text = "Content Details"
        Element mainHeader = doc.select("blockTable[style=itemHeaderTable1] td[fontName=Segoe_Bold]")
                .stream()
                .filter(e -> e.text().trim().equalsIgnoreCase(headerText))
                .map(e -> e.closest("blockTable"))
                .findFirst()
                .orElse(null);

        if (mainHeader == null) {
            return children; // nothing found
        }

        // 2) Walk forward until next itemHeaderTable1 (same level header) or end
        Element cursor = mainHeader.nextElementSibling();
        String currentChildSection = null;
        Map<String, String> currentInfoMap = null;

        while (cursor != null) {
            // stop when hitting next top-level header
            if ("blockTable".equals(cursor.tagName()) &&
                "itemHeaderTable1".equals(cursor.attr("style"))) {
                break;
            }

            // 2.a Child section header of level 2 (e.g. "4. Container - GXF")
            if ("blockTable".equals(cursor.tagName()) &&
                "itemHeaderTable2".equals(cursor.attr("style"))) {

                Element hdrCell = cursor.selectFirst("td[fontName=Segoe_Bold]");
                if (hdrCell != null) {
                    currentChildSection = hdrCell.text().trim();
                    // create a new child object for this section
                    currentInfoMap = new LinkedHashMap<>();
//                    children.put(currentChildSection, currentInfoMap);
                }
            }

            // 2.b Level 3 subsection header under currentChildSection
            else if ("blockTable".equals(cursor.tagName()) &&
                     "itemHeaderTable3".equals(cursor.attr("style"))) {

                Element hdrCell = cursor.selectFirst("td[fontName=Segoe_Bold]");
                if (hdrCell != null && currentChildSection != null) {
                    String subSectionTitle = hdrCell.text().trim(); // e.g. "Conformance Errors" or "Information"

                    // Next relevant table depends on subsection
                    Element contentTable = cursor.nextElementSibling();

                    if ("Information".equalsIgnoreCase(subSectionTitle)) {
                        // style=infoReportStyle1 – key/value table
                        while (contentTable != null &&
                              !("blockTable".equals(contentTable.tagName()) &&
                                "infoReportStyle1".equals(contentTable.attr("style")))) {
                            if ("blockTable".equals(contentTable.tagName()) &&
                                ("itemHeaderTable3".equals(contentTable.attr("style")) ||
                                 "itemHeaderTable2".equals(contentTable.attr("style")))) {
                                contentTable = null;
                                break;
                            }
                            contentTable = contentTable.nextElementSibling();
                        }
                        if (contentTable != null) {
                            Map<String, String> info = parseInfoTable(contentTable);
                            // store as nested map under child section
                            children.put(currentChildSection + "__" + subSectionTitle, info);
                        }
                    } else {
                        // e.g. "Conformance Errors", "Video Description Errors" → normalTable with rows
                        while (contentTable != null &&
                              !("blockTable".equals(contentTable.tagName()) &&
                                "normalTable".equals(contentTable.attr("style")))) {
                            if ("blockTable".equals(contentTable.tagName()) &&
                                ("itemHeaderTable3".equals(contentTable.attr("style")) ||
                                 "itemHeaderTable2".equals(contentTable.attr("style")))) {
                                contentTable = null;
                                break;
                            }
                            contentTable = contentTable.nextElementSibling();
                        }
                        if (contentTable != null) {
                            List<Map<String, String>> rows = this.parseErrorTable(contentTable);
                            children.put(currentChildSection + "__" + subSectionTitle, rows);
                        }
                    }
                }
            }

            cursor = cursor.nextElementSibling();
        }
        return children;
    }

    // key/value rows from infoReportStyle1
    private Map<String, String> parseInfoTable(Element table) {
        Map<String, String> map = new LinkedHashMap<>();
        for (Element row : table.select("tr")) {
            Elements tds = row.select("> td");
            if (tds.size() < 2) continue;

            String key = tds.get(0).text().trim();
            if (key.isEmpty()) continue;

            Element nested = tds.get(1).selectFirst("blockTable");
            String value = (nested == null) ? tds.get(1).text().trim() : nested.text().trim();

            if (!value.isEmpty()) {
                map.put(key, value);
            }
        }
        return map;
    }

    // error rows (#, Severity, Description, Start) from normalTable
    private List<Map<String, String>> parseErrorTable(Element table) {
        List<Map<String, String>> list = new ArrayList<>();
        Elements rows = table.select("tr");
        if (rows.isEmpty()) return list;

        // header row
        Elements headerTds = rows.get(0).select("td");
        List<String> headers = new ArrayList<>();
        for (Element td : headerTds) {
            headers.add(td.text().trim());
        }

        // data rows
        for (int i = 1; i < rows.size(); i++) {
            Elements tds = rows.get(i).select("td");
            if (tds.size() != headers.size()) continue;
            Map<String, String> row = new LinkedHashMap<>();
            for (int c = 0; c < headers.size(); c++) {
                row.put(headers.get(c), tds.get(c).text().trim());
            }
            list.add(row);
        }
        return list;
    }
    
    public List<Map<String, String>> getParaTextAndColor(File rmlFile) {
    	Document doc = this.load(rmlFile);

        List<Map<String, String>> list = new ArrayList<>();

        Elements paras = doc.select("para");
        for (int i = 0; i < paras.size(); i++) {
            Element para = paras.get(i);
            String text = para.text().trim();                // full para text
            String color = para.attr("textColor").trim();    // may be empty

            Map<String, String> row = new LinkedHashMap<>();
            row.put("text", text);
            row.put("textColor", color);
            list.add(row);
        }
        return list;
    }
    
    public boolean validateKeysInSection(Map<String, Object> contentDetails,
            String sectionSuffix,
            List<String> keyNames) {

		boolean overallStatus = true;
		
		try {
			// Normalize suffix for matching (removes spaces)
			String normalizedSuffix = sectionSuffix.replaceAll("\\s+", "");
			
			for (String key : contentDetails.keySet()) {
			
			// Normalize RML key only for comparison
			String normalizedKey = key.replaceAll("\\s+", "");
			
			// Identify correct section even if spaces differ
			if (normalizedKey.endsWith(normalizedSuffix)) {
			
			Object value = contentDetails.get(key);
			
			if (value instanceof List) {
			
			@SuppressWarnings("unchecked")
			List<Map<String, String>> errorList =
			   (List<Map<String, String>>) value;
			
			int index = 1;			
			for (Map<String, String> error : errorList) {			
			for (String keyName : keyNames) {
			
			   boolean keyExists = error.containsKey(keyName);
			
			   TLM.accessTLM().addReport( "Validation: Error #" + index +
			       " in section [" + sectionSuffix +
			       "] should contain key '" + keyName + "'",
			       1, "EQ",
			       keyExists ? 1 : 0,
			       1
			   );
			
			   if (!keyExists) {
			       overallStatus = false;
			   }
			}
			
			index++;
			}
			}
			}
			}
			} catch (Exception e) {
			TLM.accessTLM().addReport(
			"Exception while validating section [" + sectionSuffix + "]: " + e.getMessage(),
			1
			);
			return false;
		}
		
		return overallStatus;
		}
		

    
    public boolean validateKeysWithFormat(Map<String, Object> contentDetails,
            String sectionSuffix,
            List<String> keysToValidate,
            String formatRegex) {

			boolean overallStatus = true;
			
			try {
			// Loop through all sections
			for (String sectionName : contentDetails.keySet()) {
			
			// Check matching section
			if (!sectionName.replaceAll("\\s+", "").endsWith(sectionSuffix.replaceAll("\\s+", "")))
			continue;
			
			Object sectionValue = contentDetails.get(sectionName);
			
			// Section must contain list of rows
			if (!(sectionValue instanceof List))
			continue;
			
			List rows = (List) sectionValue;
			
			// Loop every row
			for (Object rowObj : rows) {
			
			if (!(rowObj instanceof Map))
			continue;
			
			Map row = (Map) rowObj;
			
			// Validate all keys
			for (String key : keysToValidate) {
			
			Object val = row.get(key);
			String raw = (val == null) ? "" : val.toString().trim();
			
			// Skip if empty
			if (raw.isEmpty()) {
			TLM.accessTLM().addReport("[SKIP] " + key + " blank → skipping.", 1);
			continue;
			}
			
			// Check regex
			boolean match = raw.matches(formatRegex);
			
			TLM.accessTLM().addReport("[FORMAT] Key=" + key + " Value=" + raw, 1, "EQ", match ? 1 : 0, 1);
			
			if (!match) {
			overallStatus = false;
			}
			}
			}
			}
			
			} catch (Exception e) {
			TLM.accessTLM().addReport("[ERROR] " + e.getMessage(), 1);
			return false;
			}
			
			return overallStatus;
    }

		public boolean validateKeysWithOptionalFormat(Map<String, Object> contentDetails,
	        String sectionSuffix,
	        List<String> keysToValidate,
	        String formatRegex) {
	
			boolean overallStatus = true;
			
			try {
			// Normalize suffix for matching
			String normalizedSuffix = sectionSuffix.replaceAll("\\s+", "");
			
			for (String key : contentDetails.keySet()) {
			
			// Normalize RML key only for comparison
			String normalizedKey = key.replaceAll("\\s+", "");
			
			if (normalizedKey.endsWith(normalizedSuffix)) {
			
			Object value = contentDetails.get(key);
			
			if (value instanceof List) {
			
			@SuppressWarnings("unchecked")
			List<Map<String, String>> errors =
			(List<Map<String, String>>) value;
			
			int index = 1;
			
			for (Map<String, String> error : errors) {
			
			for (String fieldKey : keysToValidate) {
			
			String rawValue = error.get(fieldKey);
			
			boolean exists =
			rawValue != null && !rawValue.trim().isEmpty();
			
			// --------------------------------------------------
			// 1. Existence validation
			// --------------------------------------------------
			TLM.accessTLM().addReport(
			"[Existence] Section=" + sectionSuffix +
			  " Error#" + index +
			  " Key='" + fieldKey + "' Exists?",
			1, "EQ",
			exists ? 1 : 0,
			1
			);
			
			if (!exists) {
			overallStatus = false;
			continue;
			}
			
			// --------------------------------------------------
			// 2. Optional FORMAT validation
			// --------------------------------------------------
			if (formatRegex != null) {
			
			String cleaned = rawValue.replaceAll("\\s+", "");
			boolean matches = cleaned.matches(formatRegex);
			
			TLM.accessTLM().addReport(
			  "[Format] Section=" + sectionSuffix +
			          " Error#" + index +
			          " Key='" + fieldKey +
			          "' Value='" + rawValue +
			          "' Matches Regex=" + formatRegex,
			  1, "EQ",
			  matches ? 1 : 0,
			  1
			);
			
			if (!matches) {
			overallStatus = false;
			}
			}
			}
			
			index++;
			}
			}
			}
			}
			} catch (Exception e) {
			TLM.accessTLM().addReport(
			"[ERROR] validateKeysWithOptionalFormat(): " + e.getMessage(),
			1
			);
			return false;
			}
			
			return overallStatus;
			}

    
		public Map<String, List<Map<String, String>>> parseContentLayout(File rmlFile) {

		    Document doc = this.load(rmlFile);
		    Map<String, List<Map<String, String>>> result = new LinkedHashMap<>();

		    // Detect "X. Content Layout" dynamically
		    String layoutRegex = "^\\d+\\.?\\s*Content\\s+Layout$";

		    Element layoutHeader = doc
		            .select("blockTable[style=itemHeaderTable1] td[fontName=Segoe_Bold]")
		            .stream()
		            .filter(e -> e.text().trim().matches(layoutRegex))
		            .map(e -> e.closest("blockTable"))
		            .findFirst()
		            .orElse(null);

		    if (layoutHeader == null) {
		        return result;
		    }

		    Element cursor = layoutHeader.nextElementSibling();

		    while (cursor != null) {

		        // STOP when next LEVEL-1 header appears
		        if ("blockTable".equals(cursor.tagName()) &&
		            "itemHeaderTable1".equals(cursor.attr("style"))) {
		            break;
		        }

		        // LEVEL-3 Header → Section Name
		        if ("blockTable".equals(cursor.tagName()) &&
		            "itemHeaderTable3".equals(cursor.attr("style"))) {

		            Element hdrCell = cursor.selectFirst("td[fontName=Segoe_Bold]");
		            if (hdrCell == null) {
		                cursor = cursor.nextElementSibling();
		                continue;
		            }

		            String sectionName = hdrCell.text().trim();

		            // Move to next blocks until normalTable
		            Element table = cursor.nextElementSibling();

		            // Skip spacer / image / illustration blocks
		            while (table != null &&
		                   !("blockTable".equals(table.tagName()) &&
		                     "normalTable".equals(table.attr("style")))) {

		                // If next section header appears → this section has no table
		                if ("blockTable".equals(table.tagName()) &&
		                    ("itemHeaderTable3".equals(table.attr("style")) ||
		                     "itemHeaderTable1".equals(table.attr("style")))) {
		                    table = null;
		                    break;
		                }
		                table = table.nextElementSibling();
		            }

		            if (table != null) {
		                List<Map<String, String>> rows = parseCompactTable(table);
		                result.put(sectionName, rows);
		            }
		        }

		        cursor = cursor.nextElementSibling();
		    }

		    return result;
		}
		
		public Map<String, List<Map<String, String>>> getVideoPreview(File rmlFile) {

		    Document doc = this.load(rmlFile);
		    Map<String, List<Map<String, String>>> result = new LinkedHashMap<>();

		    Elements headers = doc.select(
		        "blockTable[style=itemHeaderTable3] td[fontName=Segoe_Bold]"
		    );

		    for (Element hdr : headers) {

		        if (!"Video Preview".equalsIgnoreCase(hdr.text().trim())) {
		            continue;
		        }

		        // Find parent video section
		        Element parent = hdr.closest("blockTable").previousElementSibling();
		        while (parent != null &&
		               !("blockTable".equals(parent.tagName()) &&
		                 "itemHeaderTable2".equals(parent.attr("style")))) {
		            parent = parent.previousElementSibling();
		        }

		        if (parent == null) continue;

		        String videoSection =
		            parent.selectFirst("td[fontName=Segoe_Bold]").text().trim();

		        // Find oddTable safely
		        Element cursor = hdr.closest("blockTable").nextElementSibling();
		        Element oddTable = null;

		        while (cursor != null) {
		            if ("blockTable".equals(cursor.tagName()) &&
		                "oddTable".equals(cursor.attr("style"))) {
		                oddTable = cursor;
		                break;
		            }
		            if ("blockTable".equals(cursor.tagName()) &&
		                ("itemHeaderTable3".equals(cursor.attr("style")) ||
		                 "itemHeaderTable2".equals(cursor.attr("style")))) {
		                break;
		            }
		            cursor = cursor.nextElementSibling();
		        }

		        if (oddTable == null) continue;

		        List<Map<String, String>> previews = new ArrayList<>();

		        for (Element td : oddTable.select("td")) {

		            // 🔴 FIX IS HERE
		            Element img = td.selectFirst("illustration image[file]");
		            Element para = td.selectFirst("para");

		            if (img == null || para == null) continue;

		            String imagePath = img.attr("file").trim();
		            String label = para.text().trim();

		            String frame = "";
		            String timecode = "";

		            int idx = label.indexOf("(");
		            if (idx > 0) {
		                frame = label.substring(0, idx).trim();
		                timecode = label.substring(idx + 1, label.length() - 1).trim();
		            }

		            Map<String, String> row = new LinkedHashMap<>();
		            row.put("image", imagePath);
		            row.put("frame", frame);
		            row.put("timecode", timecode);

		            previews.add(row);
		        }

		        result.put(videoSection, previews);
		    }

		    return result;
		}

		public Map<String, String> getFlashinessCoverData(File rmlFile) {

		    Document doc = this.load(rmlFile);
		    Map<String, String> info = new LinkedHashMap<>();

		    // 1️⃣ Find outline/bookmark = Flashiness
		    Element flashBookmark = doc.select("outlineAdd")
		            .stream()
		            .filter(e -> "Flashiness".equalsIgnoreCase(e.text().trim()))
		            .findFirst()
		            .orElse(null);

		    if (flashBookmark == null) return info;

		    // 2️⃣ Find next coverPageInfoTable after Flashiness bookmark
		    Element cursor = flashBookmark.nextElementSibling();
		    Element table = null;

		    while (cursor != null) {
		        if ("blockTable".equals(cursor.tagName()) &&
		            "coverPageInfoTable".equals(cursor.attr("style"))) {
		            table = cursor;
		            break;
		        }
		        cursor = cursor.nextElementSibling();
		    }

		    if (table == null) return info;

		    for (Element row : table.select("tr")) {
		        Element para = row.selectFirst("para");
		        if (para == null) continue;

		        String text = para.text().trim();

		        int idx = text.indexOf(':');
		        if (idx <= 0) continue;

		        String key = text.substring(0, idx).trim();
		        String value = text.substring(idx + 1).trim();

		        info.put(key, value);
		    }

		    return info;
		}

		public Map<Integer, Map<String, String>> parseReportStatistics(File rmlFile) {
		    Document doc = this.load(rmlFile);
		    Map<Integer, Map<String, String>> result = new LinkedHashMap<>();
		    int rowIndex = 1;
		    // 1. Locate start and end comment nodes
		    Node start = null;
		    Node end = null;
		    for (Node node : doc.childNodes()) {
		        start = findComment(node, "Report Statistics Page Started");
		        if (start != null) break;
		    }
		    for (Node node : doc.childNodes()) {
		        end = findComment(node, "End of Report Statistics Page");
		        if (end != null) break;
		    }
		    if (start == null || end == null) {
		        return result; // markers not found
		    }
		    // 2. Collect nodes ONLY between comments
		    List<Element> scopedElements = new ArrayList<>();
		    for (Node n = start.nextSibling();
		         n != null && n != end;
		         n = n.nextSibling()) {
		         if (n instanceof Element) {
		            scopedElements.add((Element) n);
		        }
		    }

		    // 3. Parse statistics (para header → content)
		    List<Element> paras = new ArrayList<>();
		    for (Element el : scopedElements) {
		        paras.addAll(el.select("para"));
		    }
		    for (int i = 0; i < paras.size() - 1; i++) {
		        Element keyEl = paras.get(i);
		        Element valEl = paras.get(i + 1);
		        if ("normalTableHeaderPara".equals(keyEl.attr("style"))
		                && "normalTableContentPara".equals(valEl.attr("style"))) {
		            String key = keyEl.text().trim();
		            String value = valEl.text().trim();
		            if (!key.isEmpty() && value.matches("\\d+")) {
		                Map<String, String> row = new LinkedHashMap<>();
		                row.put("Item", key);
		                row.put("Count", value);
		                result.put(rowIndex++, row);
		            }
		        }
		    }
		    // 4. Parse images ONLY inside Report Statistics section
		    List<Element> images = new ArrayList<>();
		    for (Element el : scopedElements) {
		        images.addAll(el.select("imageAndFlowables"));
		    }
		    if (!images.isEmpty()) {
		        Map<String, String> imageRow = new LinkedHashMap<>();
		        imageRow.put("Item", "Images");
		        imageRow.put("Count", String.valueOf(images.size()));
		        result.put(rowIndex++, imageRow);
		    }
		    return result;
		}


		private Node findComment(Node node, String commentText) {

		    if ("#comment".equals(node.nodeName())
		            && node.toString().contains(commentText)) {
		        return node;
		    }

		    for (Node child : node.childNodes()) {
		        Node found = findComment(child, commentText);
		        if (found != null) return found;
		    }

		    return null;
		}

		
		public Map<Integer, Map<String, String>> parseReportComments(File rmlFile) {

		    Document doc = this.load(rmlFile);
		    Map<Integer, Map<String, String>> result = new LinkedHashMap<>();
		    int rowIndex = 1;

		    // 1. Locate start and end nodes (Report Comments section)
		    Node start = null;
		    Node end = null;

		    for (Node node : doc.childNodes()) {
		        start = findOutline(node, "Report Comments");
		        if (start != null) break;
		    }

		    for (Node node : doc.childNodes()) {
		        end = findOutline(node, "Comments and Ratings");
		        if (end != null) break;
		    }

		    if (start == null) {
		        return result;
		    }

		    // 2. Collect nodes ONLY inside Report Comments section
		    List<Element> scopedElements = new ArrayList<>();

		    for (Node n = start.nextSibling(); n != null && n != end; n = n.nextSibling()) {
		        if (n instanceof Element) {
		            scopedElements.add((Element) n);
		        }
		    }
		    boolean tableParsed = false;
		    // 3. Locate normalTable (comments table)
		    for (Element el : scopedElements) {
		    	if (!"blockTable".equals(el.tagName())) {
		            continue;
		        }

		        if (!"normalTable".equals(el.attr("style"))) {
		            continue;
		        }

		        Elements rows = el.children().select("tr");

		        for (int i = 1; i < rows.size(); i++) { // skip header row

		            Element rowEl = rows.get(i);
		            Elements tds = rowEl.children().select("td");

		            if (tds.size() != 4) continue;

		            String id = tds.get(0).text().trim();

		            // 🔐 HARD FILTER: id must be a number
		            if (!id.matches("\\d+")) continue;

		            Map<String, String> row = new LinkedHashMap<>();
		            row.put("#", id);
		            row.put("Comment", tds.get(1).text().trim());
		            row.put("Saved At", tds.get(2).text().trim());
		            row.put("User", tds.get(3).text().trim());

		            result.put(rowIndex++, row);
		        }

		        tableParsed = true;
		        break;
		    	
		    }

		    return result;
		}
		
		private Node findOutline(Node node, String outlineText) {
		    if (node == null) return null;
		    // Check current node
		    if (node instanceof Element) {
		        Element el = (Element) node;
		        if ("outlineAdd".equals(el.tagName())
		                && outlineText.equals(el.text().trim())) {
		            return el;
		        }
		    }
		    // Recurse children
		    List<Node> children = node.childNodes();
		    for (int i = 0; i < children.size(); i++) {
		        Node found = findOutline(children.get(i), outlineText);
		        if (found != null) {
		            return found;
		        }
		    }
		    return null;
		}

		
		public Map<Integer, Map<String, String>> parseReportRatingComments(File rmlFile) {
		    Document doc = this.load(rmlFile);
		    Map<Integer, Map<String, String>> result = new LinkedHashMap<>();
		    int rowIndex = 1;
		    Node start = null;
		    Node end = null;
		    // START: "Rating" subsection
		    for (Node node : doc.childNodes()) {
		        start = findOutline(node, "Rating");
		        if (start != null) break;
		    }
		    // END: end of Comments & Ratings page
		    for (Node node : doc.childNodes()) {
		        end = findComment(node, "End of Comments and Report Rating Page");
		        if (end != null) break;
		    }
		    if (start == null) {
		        return result;
		    }
		    List<Element> scopedElements = new ArrayList<>();
		    for (Node n = start.nextSibling(); n != null && n != end; n = n.nextSibling()) {
		        if (n instanceof Element) {
		            scopedElements.add((Element) n);
		        }
		    }
		    for (Element el : scopedElements) {
		        if (!"blockTable".equals(el.tagName())) continue;
		        if (!"normalTable".equals(el.attr("style"))) continue;
		        Elements rows = el.select("tr");
		        for (int i = 1; i < rows.size(); i++) { // skip header
		            Elements tds = rows.get(i).select("> td");
		            if (tds.size() != 4) continue;
		            String id = tds.get(0).text().trim();
		            if (!id.matches("\\d+")) continue;
		            // ⭐ Count stars
		            int rating = tds.get(1)
		                    .select("imageAndFlowables")
		                    .size();
		            String comment = tds.get(2)
		                    .select("para")
		                    .text()
		                    .trim();
		            String user = tds.get(3)
		                    .text()
		                    .trim();
		            Map<String, String> row = new LinkedHashMap<>();
		            row.put("#", id);
		            row.put("Rating", String.valueOf(rating));
		            row.put("Comment", comment);
		            row.put("User", user);
		            result.put(rowIndex++, row);
		        }
		        break; // only one ratings table
		    }
		    return result;
		}

}

