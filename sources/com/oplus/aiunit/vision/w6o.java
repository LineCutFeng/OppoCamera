package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* compiled from: XMPSerializerRDF.java */
/* loaded from: classes.dex */
public final class w6o {
    public static final HashSet g = new HashSet(Arrays.asList("xml:lang", "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"));

    /* renamed from: a  reason: collision with root package name */
    public m6o f11586a;
    public jw4 b;
    public OutputStreamWriter c;
    public pyj d;
    public int e = 1;
    public int f;

    public static boolean c(o6o o6o) {
        if (o6o.r() || o6o.l().c(2) || o6o.l().i() || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(o6o.f7913a)) {
            return false;
        }
        return true;
    }

    public final void a(int i) {
        int i2;
        if (this.d.c(512)) {
            int i3 = (i * this.e) + this.b.b;
            int i4 = this.f;
            if (i3 <= i4) {
                this.f = i4 - i3;
            } else {
                throw new XMPException("Can't fit into specified packet size", 107);
            }
        }
        this.f /= this.e;
        int length = this.d.c.length();
        int i5 = this.f;
        if (i5 >= length) {
            this.f = i5 - length;
            while (true) {
                i2 = this.f;
                int i6 = length + 100;
                if (i2 >= i6) {
                    for (int i7 = 100; i7 > 0; i7--) {
                        this.c.write(32);
                    }
                    o();
                    this.f -= i6;
                }
            }
            while (i2 > 0) {
                this.c.write(32);
                i2--;
            }
            o();
            return;
        }
        while (i5 > 0) {
            this.c.write(32);
            i5--;
        }
    }

    public final void b(String str, boolean z) {
        boolean z2;
        String str2;
        if (str == null) {
            str = "";
        }
        boolean[] zArr = p9n.f8401a;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '<' || charAt == '>' || charAt == '&' || charAt == '\t' || charAt == '\n' || charAt == '\r' || (z && charAt == '\"')) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        if (z2) {
            StringBuffer stringBuffer = new StringBuffer((str.length() * 4) / 3);
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt2 = str.charAt(i2);
                if (charAt2 == '\t' || charAt2 == '\n' || charAt2 == '\r') {
                    stringBuffer.append("&#x");
                    stringBuffer.append(Integer.toHexString(charAt2).toUpperCase());
                    stringBuffer.append(';');
                } else if (charAt2 == '\"') {
                    if (z) {
                        str2 = "&quot;";
                    } else {
                        str2 = "\"";
                    }
                    stringBuffer.append(str2);
                } else if (charAt2 == '&') {
                    stringBuffer.append("&amp;");
                } else if (charAt2 == '<') {
                    stringBuffer.append("&lt;");
                } else if (charAt2 != '>') {
                    stringBuffer.append(charAt2);
                } else {
                    stringBuffer.append("&gt;");
                }
            }
            str = stringBuffer.toString();
        }
        m(str);
    }

    public final void d() {
        boolean z;
        pyj pyj = this.d;
        int i = pyj.f11278a;
        boolean z2 = true;
        if ((i & 3) == 2) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 3) != 3) {
            z2 = false;
        }
        if (z || z2) {
            this.e = 2;
        }
        if (pyj.c(512)) {
            if (!this.d.c(16) && !this.d.c(256)) {
                if (((this.e - 1) & this.d.b) != 0) {
                    throw new XMPException("Exact size must be a multiple of the Unicode element", 103);
                }
                return;
            }
            throw new XMPException("Inconsistent options for exact size serialize", 103);
        } else if (this.d.c(32)) {
            if (!this.d.c(16) && !this.d.c(256)) {
                this.f = 0;
                return;
            }
            throw new XMPException("Inconsistent options for read-only packet", 103);
        } else if (!this.d.c(16)) {
            if (this.f == 0) {
                this.f = this.e * 2048;
            }
            if (this.d.c(256) && !this.f11586a.F2("http://ns.adobe.com/xap/1.0/", "Thumbnails")) {
                this.f = (this.e * 10000) + this.f;
            }
        } else if (!this.d.c(256)) {
            this.f = 0;
        } else {
            throw new XMPException("Inconsistent options for non-packet serialize", 103);
        }
    }

    public final void e(String str, int i, String str2, HashSet hashSet) {
        if (str2 == null) {
            int indexOf = str.indexOf(58);
            boolean z = true;
            if (indexOf >= 0) {
                String substring = str.substring(0, indexOf);
                str.substring(indexOf + 1);
                str = substring;
            } else {
                str = "";
            }
            if (str == null || str.length() <= 0) {
                z = false;
            }
            if (z) {
                str2 = k6o.f6181a.b(str + EventType.EventAssociationExtra.JOINT);
                e(str, i, str2, hashSet);
            } else {
                return;
            }
        }
        if (!hashSet.contains(str)) {
            o();
            n(i);
            m("xmlns:");
            m(str);
            m("=\"");
            m(str2);
            l(34);
            hashSet.add(str);
        }
    }

    public final void f(o6o o6o, HashSet hashSet, int i) {
        if (o6o.l().c(Integer.MIN_VALUE)) {
            String str = o6o.b;
            e(str.substring(0, str.length() - 1), i, o6o.f7913a, hashSet);
        } else if (o6o.l().c(256)) {
            Iterator t = o6o.t();
            while (t.hasNext()) {
                e(((o6o) t.next()).f7913a, i, null, hashSet);
            }
        }
        Iterator t2 = o6o.t();
        while (t2.hasNext()) {
            f((o6o) t2.next(), hashSet, i);
        }
        Iterator u = o6o.u();
        while (u.hasNext()) {
            o6o o6o2 = (o6o) u.next();
            e(o6o2.f7913a, i, null, hashSet);
            f(o6o2, hashSet, i);
        }
    }

    public final void g(int i, o6o o6o, boolean z) {
        String str;
        if (z || o6o.q()) {
            n(i);
            if (z) {
                str = "<rdf:";
            } else {
                str = "</rdf:";
            }
            m(str);
            if (o6o.l().c(2048)) {
                m("Alt");
            } else if (o6o.l().c(1024)) {
                m("Seq");
            } else {
                m("Bag");
            }
            if (!z || o6o.q()) {
                m(">");
            } else {
                m("/>");
            }
            o();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008a, code lost:
        java.lang.Integer.parseInt(r7.group(1));
        java.lang.Integer.parseInt(r7.group(2));
        java.lang.Integer.parseInt(r7.group(3));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String h() {
        /*
        // Method dump skipped, instructions count: 610
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w6o.h():java.lang.String");
    }

    public final void i(o6o o6o, boolean z, boolean z2, int i) {
        HashSet hashSet;
        boolean z3;
        int i2 = i;
        String str = o6o.f7913a;
        if (z2) {
            str = "rdf:value";
        } else if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str)) {
            str = "rdf:li";
        }
        n(i2);
        l(60);
        m(str);
        Iterator u = o6o.u();
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (true) {
            boolean hasNext = u.hasNext();
            hashSet = g;
            z3 = true;
            if (!hasNext) {
                break;
            }
            o6o o6o2 = (o6o) u.next();
            if (!hashSet.contains(o6o2.f7913a)) {
                z5 = true;
            } else {
                z6 = "rdf:resource".equals(o6o2.f7913a);
                if (!z2) {
                    l(32);
                    m(o6o2.f7913a);
                    m("=\"");
                    b(o6o2.b, true);
                    l(34);
                }
            }
        }
        if (!z5 || z2) {
            if (o6o.l().i()) {
                if (o6o.l().g()) {
                    l(62);
                    o();
                    int i3 = i2 + 1;
                    g(i3, o6o, true);
                    if (o6o.l().h()) {
                        su2.i(o6o);
                    }
                    Iterator t = o6o.t();
                    while (t.hasNext()) {
                        i((o6o) t.next(), z, false, i2 + 2);
                    }
                    g(i3, o6o, false);
                } else if (z6) {
                    Iterator t2 = o6o.t();
                    while (t2.hasNext()) {
                        o6o o6o3 = (o6o) t2.next();
                        if (c(o6o3)) {
                            o();
                            n(i2 + 1);
                            l(32);
                            m(o6o3.f7913a);
                            m("=\"");
                            b(o6o3.b, true);
                            l(34);
                        } else {
                            throw new XMPException("Can't mix rdf:resource and complex fields", 202);
                        }
                    }
                    m("/>");
                    o();
                } else if (!o6o.q()) {
                    if (z) {
                        m(">");
                        o();
                        n(i2 + 1);
                        m("<rdf:Description/>");
                        z4 = true;
                    } else {
                        m(" rdf:parseType=\"Resource\"/>");
                    }
                    o();
                } else {
                    if (z) {
                        m(">");
                        o();
                        i2++;
                        n(i2);
                        m("<rdf:Description");
                        m(">");
                    } else {
                        m(" rdf:parseType=\"Resource\">");
                    }
                    o();
                    Iterator t3 = o6o.t();
                    while (t3.hasNext()) {
                        i((o6o) t3.next(), z, false, i2 + 1);
                    }
                    if (z) {
                        n(i2);
                        m("</rdf:Description>");
                        o();
                        i2--;
                    }
                }
                z4 = true;
            } else if (o6o.l().c(2)) {
                m(" rdf:resource=\"");
                b(o6o.b, true);
                m("\"/>");
                o();
            } else {
                String str2 = o6o.b;
                if (str2 == null || "".equals(str2)) {
                    m("/>");
                    o();
                } else {
                    l(62);
                    b(o6o.b, false);
                    z3 = false;
                    z4 = true;
                }
            }
        } else if (!z6) {
            if (z) {
                m(">");
                o();
                i2++;
                n(i2);
                m("<rdf:Description");
                m(">");
            } else {
                m(" rdf:parseType=\"Resource\">");
            }
            o();
            int i4 = i2 + 1;
            i(o6o, z, true, i4);
            Iterator u2 = o6o.u();
            while (u2.hasNext()) {
                o6o o6o4 = (o6o) u2.next();
                if (!hashSet.contains(o6o4.f7913a)) {
                    i(o6o4, z, false, i4);
                }
            }
            if (z) {
                n(i2);
                m("</rdf:Description>");
                o();
                i2--;
            }
            z4 = true;
        } else {
            throw new XMPException("Can't mix rdf:resource and general qualifiers", 202);
        }
        if (z4) {
            if (z3) {
                n(i2);
            }
            m("</");
            m(str);
            l(62);
            o();
        }
    }

    public final boolean j(int i, o6o o6o) {
        Iterator t = o6o.t();
        boolean z = true;
        while (t.hasNext()) {
            o6o o6o2 = (o6o) t.next();
            if (c(o6o2)) {
                o();
                n(i);
                m(o6o2.f7913a);
                m("=\"");
                b(o6o2.b, true);
                l(34);
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:73:0x01b4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0004 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r14, com.oplus.aiunit.vision.o6o r15) {
        /*
        // Method dump skipped, instructions count: 458
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w6o.k(int, com.oplus.aiunit.vision.o6o):void");
    }

    public final void l(int i) {
        this.c.write(i);
    }

    public final void m(String str) {
        this.c.write(str);
    }

    public final void n(int i) {
        for (int i2 = this.d.e + i; i2 > 0; i2--) {
            this.c.write(this.d.d);
        }
    }

    public final void o() {
        this.c.write(this.d.c);
    }

    public final void p() {
        l(34);
        String str = this.f11586a.f7066a.f7913a;
        if (str != null) {
            b(str, true);
        }
        l(34);
    }
}
