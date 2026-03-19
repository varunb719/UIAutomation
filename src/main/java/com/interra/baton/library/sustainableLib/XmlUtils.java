package com.interra.baton.library.sustainableLib;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.*;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlUtils {

    /**
     * Parse XML file and return Document
     */
//    public static Document loadXml(String filePath) throws Exception {
//        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//        DocumentBuilder builder = factory.newDocumentBuilder();
//        Document doc = builder.parse(filePath);
//        doc.getDocumentElement().normalize();
//        return doc;
//    }
    
    public static Document loadXml(String filePath) throws Exception {

        File xml = new File(filePath);

        if (!xml.exists()) {
            throw new RuntimeException("XML file not found: " + filePath);
        }
        // Convert windows/unicode path → valid URI
        String uri = xml.toURI().toString();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(uri);
        doc.getDocumentElement().normalize();
        
        return doc;
    }

    public static boolean containsTagWithAttributes(Document doc,
            String tagName,
            HashMap<String, String> attributes) {

			NodeList nodeList = doc.getElementsByTagName(tagName);
			
			for (int i = 0; i < nodeList.getLength(); i++) {
				Element element = (Element) nodeList.item(i);
				boolean allMatch = true;
				
				for (Map.Entry<String, String> entry : attributes.entrySet()) {
					String attrName = entry.getKey();
					String expectedValue = entry.getValue();
					String actualValue = element.getAttribute(attrName);
					
					// attribute mismatch found → not this tag
					if (!expectedValue.equals(actualValue)) {
						allMatch = false;
						break;
					}
				}
			
			// if ALL attributes matched in same tag → found
				if (allMatch) {
					return true;
				}
			}
			
			return false; // no match found
			}

//    public static boolean validateTagUnderSpecificStreamnode(
//            Document doc,
//            String streamName,
//            String tagToCheck) {
//
//        NodeList streamNodes = doc.getElementsByTagName("streamnode");
//
//        for (int i = 0; i < streamNodes.getLength(); i++) {
//            Element stream = (Element) streamNodes.item(i);
//            String nameAttr = stream.getAttribute("name");
//
//            boolean isTargetStream = nameAttr.equals(streamName);
//
//            // Search for tag inside this streamnode
//            NodeList matchingTags = stream.getElementsByTagName(tagToCheck);
//
//            if (isTargetStream) {
//                // ✅ streamnode is DolbyE Audio → MUST contain DolbyEaudiochecks
//                if (matchingTags.getLength() == 0) {
//                    return false; // missing required checks
//                }
//            } else {
//                // ❌ streamnode is NOT DolbyE Audio → MUST NOT contain DolbyEaudiochecks
//                if (matchingTags.getLength() > 0) {
//                    return false; // misplaced DolbyE checks
//                }
//            }
//        }
//
//        return true; // everything valid
//    }
//
//    public static boolean validateProgramsHaveDifferentErrors(Document doc, String streamName) {
//        NodeList streamNodes = doc.getElementsByTagName("streamnode");
//
//        for (int i = 0; i < streamNodes.getLength(); i++) {
//            Element stream = (Element) streamNodes.item(i);
//
//            // Check only specified stream type (DolbyE Audio)
//            if (!streamName.equals(stream.getAttribute("name"))) {
//                continue;
//            }
//
//            NodeList programNodes = stream.getElementsByTagName("Program");
//
//            // Store signature per Program
//            HashMap<String, Set<String>> programErrorMap = new HashMap<>();
//
//            for (int j = 0; j < programNodes.getLength(); j++) {
//                Element program = (Element) programNodes.item(j);
//
//                String programId = program.getAttribute("ProgramId");
//
//                // Collect unique error identifiers
//                Set<String> errorSignatures = new HashSet<>();
//
//                NodeList errors = program.getElementsByTagName("error");
//                for (int k = 0; k < errors.getLength(); k++) {
//                    Element err = (Element) errors.item(k);
//
//                    // best identifiers — choose available
//                    String id = err.getAttribute("id");
//                    String synopsis = err.getAttribute("synopsis");
//                    String desc = err.getAttribute("description");
//
//                    // create comparable signature
//                    String signature = id + "|" + synopsis + "|" + desc;
//                    errorSignatures.add(signature);
//                }
//
//                // Add even if empty — representation matters
//                programErrorMap.put(programId, errorSignatures);
//            }
//
//            // Compare Programs against one another
//            List<Set<String>> list = new ArrayList<>(programErrorMap.values());
//
//            for (int a = 0; a < list.size(); a++) {
//                for (int b = a + 1; b < list.size(); b++) {
//                    if (list.get(a).equals(list.get(b))) {
//                        return false; // two Programs share identical errors
//                    }
//                }
//            }
//        }
//        return true; // all DolbyE Programs have unique error sets
//    }

    
    
    public static boolean validateTagUnderSpecificStreamnode(
            Document doc,
            String streamName,
            String tagToCheck) {

        NodeList streamNodes = doc.getElementsByTagName("streamnode");

        for (int i = 0; i < streamNodes.getLength(); i++) {
            Element stream = (Element) streamNodes.item(i);
            String nameAttr = stream.getAttribute("name");

            boolean isTargetStream = nameAttr.equals(streamName);

            NodeList matchingTags = stream.getElementsByTagName(tagToCheck);

            if (isTargetStream) {
                if (matchingTags.getLength() == 0) {
                    System.out.println("❌ Missing <" + tagToCheck + "> under streamnode name=\"" + streamName + "\"");
                    return false;
                }
            } else {
                if (matchingTags.getLength() > 0) {
                    System.out.println("❌ <" + tagToCheck + "> incorrectly present under streamnode name=\"" + nameAttr + "\"");
                    return false;
                }
            }
        }

        return true;
    }
    
    
    public static boolean keyExistsInXml(Document doc, String key) {
        return searchNodeRecursively(doc.getDocumentElement(), key);
    }
    
    private static boolean searchNodeRecursively(org.w3c.dom.Node node, String key) {

        // Check attribute names
        if (node.hasAttributes()) {
            var attrs = node.getAttributes();
            for (int i = 0; i < attrs.getLength(); i++) {
                var attr = attrs.item(i);
                if (attr.getNodeName().equalsIgnoreCase(key)) {
                    return true;
                }
            }
        }

        // Check tag name
        if (node.getNodeName().equalsIgnoreCase(key)) {
            return true;
        }

        // Recurse children
        var children = node.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (searchNodeRecursively(children.item(i), key)) {
                return true;
            }
        }

        return false;
    }

    public static boolean validateProgramsHaveDifferentErrors(Document doc, String streamName) {
        NodeList streamNodes = doc.getElementsByTagName("streamnode");

        for (int i = 0; i < streamNodes.getLength(); i++) {
            Element stream = (Element) streamNodes.item(i);

            if (!streamName.equals(stream.getAttribute("name"))) {
                continue;
            }

            NodeList programNodes = stream.getElementsByTagName("Program");
            HashMap<String, Set<String>> programErrorMap = new HashMap<>();

            for (int j = 0; j < programNodes.getLength(); j++) {
                Element program = (Element) programNodes.item(j);
                String programId = program.getAttribute("ProgramId");

                Set<String> errorSignatures = new HashSet<>();
                NodeList errors = program.getElementsByTagName("error");

                for (int k = 0; k < errors.getLength(); k++) {
                    Element err = (Element) errors.item(k);

                    String id = err.getAttribute("id");
                    String synopsis = err.getAttribute("synopsis");
                    String desc = err.getAttribute("description");

                    String signature = id + "|" + synopsis + "|" + desc;
                    errorSignatures.add(signature);
                }

                programErrorMap.put(programId, errorSignatures);
            }

            List<String> ids = new ArrayList<>(programErrorMap.keySet());

            for (int a = 0; a < ids.size(); a++) {
                for (int b = a + 1; b < ids.size(); b++) {
                    if (programErrorMap.get(ids.get(a)).equals(programErrorMap.get(ids.get(b)))) {
                        System.out.println("❌ Programs " + ids.get(a) + " and " + ids.get(b)
                                + " contain identical DolbyE errors/info");
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    
    public static Map<String, String> getSynopsisDescriptionMap(File xmlFile) {

        Map<String, String> synopsisDescriptionMap = new LinkedHashMap<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setIgnoringComments(true);
            factory.setIgnoringElementContentWhitespace(true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            NodeList allElements = document.getElementsByTagName("*");

            for (int i = 0; i < allElements.getLength(); i++) {
                Element element = (Element) allElements.item(i);

                if (element.hasAttribute("synopsis")
                        && element.hasAttribute("description")) {

                    String synopsis = element.getAttribute("synopsis").trim();
                    String description = element.getAttribute("description").trim();

                    if (!synopsis.isEmpty() || !description.isEmpty()) {
                        synopsisDescriptionMap.put(synopsis, description);
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to extract synopsis-description map", e);
        }

        return synopsisDescriptionMap;
    }

}
