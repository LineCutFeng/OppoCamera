package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.oplus.aiunit.vision.yvh;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JpegXmpParser.kt */
/* loaded from: classes9.dex */
public final class ddb {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3209a = Logger.getLogger("JpegXmpParser");

    static {
        try {
            v6o v6o = k6o.f6181a;
            v6o.d("http://ns.google.com/photos/1.0/camera/", "GCamera");
            v6o.d("http://ns.oplus.com/photos/1.0/camera/", "OpCamera");
            v6o.d("http://ns.google.com/photos/1.0/container/", "Container");
            v6o.d("http://ns.google.com/photos/1.0/container/item/", "Item");
            v6o.d("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
        } catch (XMPException unused) {
            f3209a.warning("JpegXmpParser, [init] failed xmp registerNamespace");
        }
    }

    public static yvh.a a(m6o m6o, int i) {
        String str;
        int i2;
        String a2;
        String a3;
        String a4;
        int i3 = 0;
        yvh.a aVar = new yvh.a(0, 15, null, null);
        l6o b = m6o.b(q8j.i(i), "Item:Mime");
        String str2 = "";
        if (b == null || (str = b.a()) == null) {
            str = str2;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        aVar.f12734a = str;
        l6o b2 = m6o.b(q8j.i(i), "Item:Semantic");
        if (!(b2 == null || (a4 = b2.a()) == null)) {
            str2 = a4;
        }
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        aVar.b = str2;
        l6o b3 = m6o.b(q8j.i(i), "Item:Length");
        if (b3 == null || (a3 = b3.a()) == null) {
            i2 = 0;
        } else {
            i2 = Integer.parseInt(a3);
        }
        aVar.c = i2;
        l6o b4 = m6o.b(q8j.i(i), "Item:Padding");
        if (!(b4 == null || (a2 = b4.a()) == null)) {
            i3 = Integer.parseInt(a2);
        }
        aVar.d = i3;
        return aVar;
    }

    public static boolean b(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        if (bArr.length < 29) {
            return false;
        }
        try {
            byte[] bArr2 = new byte[29];
            System.arraycopy(bArr, 0, bArr2, 0, 29);
            Charset forName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(forName, "forName(\"UTF-8\")");
            if (Intrinsics.areEqual(new String(bArr2, forName), "http://ns.adobe.com/xap/1.0/\u0000")) {
                return true;
            }
            return false;
        } catch (UnsupportedEncodingException e) {
            f3209a.warning(Intrinsics.stringPlus("isXmpSection error, ", e));
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0061 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Pair c(com.oplus.aiunit.vision.adb r9) {
        /*
        // Method dump skipped, instructions count: 549
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ddb.c(com.oplus.aiunit.vision.adb):kotlin.Pair");
    }
}
