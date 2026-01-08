package com.baidu.platform.comapi.bmsdk.xmlui;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes.dex */
public class BmXmlParse {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x0009 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ByteArrayInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.w3c.dom.Document a(byte[] r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L_0x004f
            int r1 = r3.length
            r2 = 10
            if (r1 >= r2) goto L_0x0009
            goto L_0x004f
        L_0x0009:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r3)
            javax.xml.parsers.DocumentBuilderFactory r3 = javax.xml.parsers.DocumentBuilderFactory.newInstance()     // Catch: IOException -> 0x0030, SAXException -> 0x0028, ParserConfigurationException -> 0x0020, all -> 0x001e
            javax.xml.parsers.DocumentBuilder r3 = r3.newDocumentBuilder()     // Catch: IOException -> 0x0030, SAXException -> 0x0028, ParserConfigurationException -> 0x0020, all -> 0x001e
            org.w3c.dom.Document r0 = r3.parse(r1)     // Catch: IOException -> 0x0030, SAXException -> 0x0028, ParserConfigurationException -> 0x0020, all -> 0x001e
            r1.close()     // Catch: IOException -> 0x0038
            goto L_0x003c
        L_0x001e:
            r3 = move-exception
            goto L_0x0046
        L_0x0020:
            r3 = move-exception
            r3.printStackTrace()     // Catch: all -> 0x001e
            r1.close()     // Catch: IOException -> 0x0038
            goto L_0x003c
        L_0x0028:
            r3 = move-exception
            r3.printStackTrace()     // Catch: all -> 0x001e
            r1.close()     // Catch: IOException -> 0x0038
            goto L_0x003c
        L_0x0030:
            r3 = move-exception
            r3.printStackTrace()     // Catch: all -> 0x001e
            r1.close()     // Catch: IOException -> 0x0038
            goto L_0x003c
        L_0x0038:
            r3 = move-exception
            r3.printStackTrace()
        L_0x003c:
            if (r0 == 0) goto L_0x0045
            org.w3c.dom.Element r3 = r0.getDocumentElement()
            a(r3)
        L_0x0045:
            return r0
        L_0x0046:
            r1.close()     // Catch: IOException -> 0x004a
            goto L_0x004e
        L_0x004a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x004e:
            throw r3
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.platform.comapi.bmsdk.xmlui.BmXmlParse.a(byte[]):org.w3c.dom.Document");
    }

    private static native String nativeConvertRichText2Xml(String str);

    private static void a(Node node) {
        while (node != null) {
            Node previousSibling = node.getPreviousSibling();
            if ("#text".equalsIgnoreCase(node.getNodeName())) {
                node.getParentNode().removeChild(node);
            } else {
                NodeList childNodes = node.getChildNodes();
                if (childNodes != null && childNodes.getLength() > 0) {
                    a(node.getLastChild());
                }
            }
            node = previousSibling;
        }
    }
}
