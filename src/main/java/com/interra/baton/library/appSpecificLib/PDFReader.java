package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class PDFReader {

	// Local Variables Declaration
	private static PDFReader objPDFReader = null;

	// Class constructor declared here
	private PDFReader() {
	}

	public static PDFReader accessPDFReader() {
		if (objPDFReader == null) {
			synchronized (PDFReader.class) {
				if (objPDFReader == null) {
					objPDFReader = new PDFReader();
				}
			}
		}
		return objPDFReader;
	}
	
	/* ---------- Loaders ---------- */

    public Document load(File file) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();
            return doc;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load XML from file: " + file, e);
        }
    }

    public Document load(InputStream in) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(in);
            doc.getDocumentElement().normalize();
            return doc;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load XML from InputStream", e);
        }
    }

    public Document loadFromString(String xml) {
        try (InputStream in = new java.io.ByteArrayInputStream(xml.getBytes(java.nio.charset.StandardCharsets.UTF_8))) {
            return load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load XML from String", e);
        }
    }

    /* ---------- Element / Node helpers ---------- */

    /** First child element with given tag under parent, or null. */
    public Element firstChild(Element parent, String tag) {
        NodeList list = parent.getElementsByTagName(tag);
        return list.getLength() == 0 ? null : (Element) list.item(0);
    }

    /** Text content of first child tag under parent, or null. */
    public String childText(Element parent, String tag) {
        Element el = firstChild(parent, tag);
        return el == null ? null : el.getTextContent().trim();
    }

    /** Attribute value from element, or null if missing. */
    public String attr(Element el, String name) {
        return el.hasAttribute(name) ? el.getAttribute(name) : null;
    }

    /** List of direct children elements with tag (not deep). */
    public List<Element> children(Element parent, String tag) {
        List<Element> result = new ArrayList<>();
        NodeList all = parent.getChildNodes();
        for (int i = 0; i < all.getLength(); i++) {
            Node n = all.item(i);
            if (n.getNodeType() == Node.ELEMENT_NODE) {
                Element e = (Element) n;
                if (e.getTagName().equals(tag)) {
                    result.add(e);
                }
            }
        }
        return result;
    }

    /** All elements in document by tag name (deep). */
    public List<Element> findAll(Document doc, String tag) {
        List<Element> result = new ArrayList<>();
        NodeList list = doc.getElementsByTagName(tag);
        for (int i = 0; i < list.getLength(); i++) {
            result.add((Element) list.item(i));
        }
        return result;
    }

    /** Simple XPath‑like: first element by tag under doc root. */
    public Element rootChild(Document doc, String tag) {
        return firstChild(doc.getDocumentElement(), tag);
    }

 

}

