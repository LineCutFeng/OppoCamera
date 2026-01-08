package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import org.apache.commons.codec.CharEncoding;

/* compiled from: XMPMetaFactory.java */
/* loaded from: classes.dex */
public final class k6o {

    /* renamed from: a  reason: collision with root package name */
    public static final v6o f6181a = new v6o();
    public static j6o b = null;

    /* JADX WARNING: Removed duplicated region for block: B:116:0x02fb A[Catch: XMPException -> 0x0315, TRY_LEAVE, TryCatch #3 {XMPException -> 0x0315, blocks: (B:96:0x0264, B:99:0x0274, B:102:0x027b, B:104:0x0281, B:105:0x028f, B:107:0x029b, B:109:0x02a1, B:110:0x02b6, B:112:0x02c2, B:113:0x02d9, B:114:0x02e8, B:116:0x02fb), top: B:230:0x0264 }] */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0315 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x043c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x0437 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.m6o a(byte[] r15) {
        /*
        // Method dump skipped, instructions count: 1295
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k6o.a(byte[]):com.oplus.aiunit.vision.m6o");
    }

    public static byte[] b(i6o i6o, pyj pyj) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        if (i6o instanceof m6o) {
            m6o m6o = (m6o) i6o;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
            if (pyj.c(8192)) {
                m6o.f7066a.w();
            }
            w6o w6o = new w6o();
            try {
                w6o.b = new jw4(byteArrayOutputStream);
                jw4 jw4 = w6o.b;
                int i = pyj.f11278a & 3;
                boolean z4 = true;
                if (i == 2) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = "UTF-16LE";
                if (z) {
                    str = CharEncoding.UTF_16BE;
                } else {
                    if (i == 3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str = str2;
                    } else {
                        str = "UTF-8";
                    }
                }
                w6o.c = new OutputStreamWriter(jw4, str);
                w6o.f11586a = m6o;
                w6o.d = pyj;
                w6o.f = pyj.b;
                jw4 jw42 = w6o.b;
                int i2 = pyj.f11278a & 3;
                if (i2 == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str2 = CharEncoding.UTF_16BE;
                } else {
                    if (i2 != 3) {
                        z4 = false;
                    }
                    if (!z4) {
                        str2 = "UTF-8";
                    }
                }
                w6o.c = new OutputStreamWriter(jw42, str2);
                w6o.d();
                String h = w6o.h();
                w6o.c.flush();
                w6o.a(h.length());
                w6o.m(h);
                w6o.c.flush();
                w6o.b.close();
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new XMPException("Error writing to the OutputStream", 0);
            }
        } else {
            throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
        }
    }
}
