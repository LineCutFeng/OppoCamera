package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;

/* compiled from: IP6FirstStrategy.kt */
/* loaded from: classes6.dex */
public final class cha implements hha {
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.o6o b(com.oplus.aiunit.vision.m6o r7, com.oplus.aiunit.vision.o6o r8, org.w3c.dom.Node r9, java.lang.String r10, boolean r11) {
        /*
        // Method dump skipped, instructions count: 248
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cha.b(com.oplus.aiunit.vision.m6o, com.oplus.aiunit.vision.o6o, org.w3c.dom.Node, java.lang.String, boolean):com.oplus.aiunit.vision.o6o");
    }

    public static void c(o6o o6o, String str, String str2) {
        if ("xml:lang".equals(str)) {
            str2 = p9n.e(str2);
        }
        o6o.d(new o6o(str, str2, null));
    }

    public static void d(o6o o6o) {
        o6o h = o6o.h(1);
        if (h.l().f()) {
            if (!o6o.l().f()) {
                o6o n = h.n(1);
                h.v(n);
                o6o.d(n);
            } else {
                throw new XMPException("Redundant xml:lang for rdf:value element", EventType.SCENE_MODE_AUDIO_IN);
            }
        }
        for (int i = 1; i <= h.p(); i++) {
            o6o.d(h.n(i));
        }
        for (int i2 = 2; i2 <= o6o.j(); i2++) {
            o6o.d(o6o.h(i2));
        }
        o6o.j = false;
        o6o.l().j(false);
        n7i l = o6o.l();
        n7i l2 = h.l();
        if (l2 != null) {
            int i3 = l2.f11278a | l.f11278a;
            l.b(i3);
            l.f11278a = i3;
        } else {
            l.getClass();
        }
        o6o.b = h.b;
        o6o.d = null;
        Iterator t = h.t();
        while (t.hasNext()) {
            o6o.b((o6o) t.next());
        }
    }

    public static int e(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        if ("bagID".equals(localName)) {
            return 12;
        }
        return 0;
    }

    public static boolean f(Node node) {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i = 0; i < nodeValue.length(); i++) {
            if (!Character.isWhitespace(nodeValue.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static float g(PointF pointF, PointF pointF2) {
        Intrinsics.checkNotNullParameter(pointF, "p1");
        Intrinsics.checkNotNullParameter(pointF2, "p2");
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = f - pointF2.x;
        float f4 = f2 - pointF2.y;
        return (float) Math.sqrt((double) Math.abs((f4 * f4) + (f3 * f3)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void h(com.oplus.aiunit.vision.m6o r16, com.oplus.aiunit.vision.o6o r17, org.w3c.dom.Node r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 357
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cha.h(com.oplus.aiunit.vision.m6o, com.oplus.aiunit.vision.o6o, org.w3c.dom.Node, boolean):void");
    }

    public static void i(m6o m6o, o6o o6o, Node node, boolean z) {
        o6o b = b(m6o, o6o, node, null, z);
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            Node item = node.getAttributes().item(i);
            if (!"xmlns".equals(item.getPrefix()) && (item.getPrefix() != null || !"xmlns".equals(item.getNodeName()))) {
                String namespaceURI = item.getNamespaceURI();
                String localName = item.getLocalName();
                if ("xml:lang".equals(item.getNodeName())) {
                    c(b, "xml:lang", item.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new XMPException("Invalid attribute for literal property element", 202);
                }
            }
        }
        String str = "";
        for (int i2 = 0; i2 < node.getChildNodes().getLength(); i2++) {
            Node item2 = node.getChildNodes().item(i2);
            if (item2.getNodeType() == 3) {
                StringBuilder a2 = wdo.a(str);
                a2.append(item2.getNodeValue());
                str = a2.toString();
            } else {
                throw new XMPException("Invalid child of literal property element", 202);
            }
        }
        b.b = str;
    }

    public static void j(m6o m6o, o6o o6o, Node node, boolean z, jte jte) {
        int e = e(node);
        if (e != 8 && e != 0) {
            throw new XMPException("Node element must be rdf:Description or typed node", 202);
        } else if (!z || e != 0) {
            int i = 0;
            for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
                Node item = node.getAttributes().item(i2);
                if (!"xmlns".equals(item.getPrefix()) && (item.getPrefix() != null || !"xmlns".equals(item.getNodeName()))) {
                    int e2 = e(item);
                    if (e2 == 0) {
                        b(m6o, o6o, item, item.getNodeValue(), z);
                    } else if (e2 != 6 && e2 != 2 && e2 != 3) {
                        throw new XMPException("Invalid nodeElement attribute", 202);
                    } else if (i <= 0) {
                        i++;
                        if (z && e2 == 3) {
                            String str = o6o.f7913a;
                            if (str == null || str.length() <= 0) {
                                o6o.f7913a = item.getNodeValue();
                            } else if (!o6o.f7913a.equals(item.getNodeValue())) {
                                throw new XMPException("Mismatched top level rdf:about values", EventType.SCENE_MODE_AUDIO_IN);
                            }
                        }
                    } else {
                        throw new XMPException("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                }
            }
            k(m6o, o6o, node, z, jte);
        } else {
            throw new XMPException("Top level typed node not allowed", EventType.SCENE_MODE_AUDIO_IN);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:227:0x03f8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void k(com.oplus.aiunit.vision.m6o r17, com.oplus.aiunit.vision.o6o r18, org.w3c.dom.Node r19, boolean r20, com.oplus.aiunit.vision.jte r21) {
        /*
        // Method dump skipped, instructions count: 1037
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cha.k(com.oplus.aiunit.vision.m6o, com.oplus.aiunit.vision.o6o, org.w3c.dom.Node, boolean, com.oplus.aiunit.vision.jte):void");
    }

    @Override // com.oplus.aiunit.vision.hha
    public List a(CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "inetAddresses");
        return CollectionsKt.sortedWith(copyOnWriteArrayList, bha.f2367a);
    }
}
