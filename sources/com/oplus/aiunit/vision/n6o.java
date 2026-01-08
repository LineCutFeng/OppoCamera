package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* compiled from: XMPMetaParser.java */
/* loaded from: classes.dex */
public final class n6o {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f7467a = new Object();
    public static final DocumentBuilderFactory b;

    static {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        newInstance.setIgnoringComments(true);
        newInstance.setExpandEntityReferences(false);
        try {
            newInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            newInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            newInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl", false);
            newInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            newInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities", false);
            newInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            newInstance.setXIncludeAware(false);
            newInstance.setExpandEntityReferences(false);
        } catch (Throwable unused) {
        }
        b = newInstance;
    }

    public static Object[] a(Node node, boolean z, Object[] objArr) {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node item = childNodes.item(i);
            if (7 == item.getNodeType()) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) item;
                if ("xpacket".equals(processingInstruction.getTarget())) {
                    objArr[2] = processingInstruction.getData();
                }
            }
            if (!(3 == item.getNodeType() || 7 == item.getNodeType())) {
                String namespaceURI = item.getNamespaceURI();
                String localName = item.getLocalName();
                if (("xmpmeta".equals(localName) || "xapmeta".equals(localName)) && "adobe:ns:meta/".equals(namespaceURI)) {
                    return a(item, false, objArr);
                }
                if (z || !"RDF".equals(localName) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                    Object[] a2 = a(item, z, objArr);
                    if (a2 != null) {
                        return a2;
                    }
                } else {
                    objArr[0] = item;
                    objArr[1] = f7467a;
                    return objArr;
                }
            }
        }
        return null;
    }

    public static Document b(InputSource inputSource) {
        try {
            DocumentBuilder newDocumentBuilder = b.newDocumentBuilder();
            newDocumentBuilder.setErrorHandler(null);
            return newDocumentBuilder.parse(inputSource);
        } catch (IOException e) {
            throw new XMPException("Error reading the XML-file", EventType.SCENE_MODE_CAMERA, e);
        } catch (ParserConfigurationException e2) {
            throw new XMPException("XML Parser not correctly configured", 0, e2);
        } catch (SAXException e3) {
            throw new XMPException("XML parsing failure", 201, e3);
        }
    }

    public static Document c(rh2 rh2, jte jte) {
        try {
            InputSource inputSource = new InputSource(new ByteArrayInputStream(rh2.f9480a, 0, rh2.b));
            try {
                if (jte.c(64)) {
                    try {
                        b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                    } catch (Throwable unused) {
                    }
                }
                return b(inputSource);
            } catch (XMPException e) {
                if (!"DOCTYPE is disallowed".equals(e.getCause().getMessage())) {
                    if (!(e.getErrorCode() == 201 || e.getErrorCode() == 204)) {
                        throw e;
                    }
                    if (jte.c(16)) {
                        rh2 = lbd.b(rh2);
                    }
                    if (!jte.c(8)) {
                        return b(new InputSource(new ByteArrayInputStream(rh2.f9480a, 0, rh2.b)));
                    }
                    return b(new InputSource(new d28(new InputStreamReader(new ByteArrayInputStream(rh2.f9480a, 0, rh2.b), rh2.b()))));
                }
                throw new XMPException(e.getCause().getMessage(), 201);
            }
        } catch (UnsupportedEncodingException e2) {
            throw new XMPException("Unsupported Encoding", 9, e2);
        }
    }
}
