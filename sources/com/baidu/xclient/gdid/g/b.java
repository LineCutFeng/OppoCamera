package com.baidu.xclient.gdid.g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.f.a;
import com.baidu.mshield.b.f.d;
import com.baidu.mshield.b.f.e;
import com.baidu.xclient.gdid.f;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.ogc;
import com.platform.usercenter.network.header.UCHeaderHelperV2;

/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f1239a;
    public String b = f.f1238a;

    public b(Context context) {
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            bVar = new b(context);
        }
        return bVar;
    }

    public final void b() {
        try {
            f1239a = new String(d.a(Base64.decode(this.b, 0), a.a(16)));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(f1239a)) {
            b();
        }
        return f1239a;
    }

    public String a(String str, String str2) {
        String str3 = com.baidu.xclient.gdid.d.c;
        String str4 = com.baidu.xclient.gdid.d.d;
        String str5 = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return str5;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder();
        try {
            str5 = a(str3, str4, currentTimeMillis);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
        }
        sb.append(a());
        sb.append(str);
        sb.append("250/");
        sb.append(str3);
        ogc.b(sb, "/", currentTimeMillis, "/");
        return o58.a(sb, str5, "?skey=", str2);
    }

    public String a(String str, String str2, long j) {
        try {
            return e.a(str + j + str2);
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
            return "";
        }
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArr2;
        try {
            bArr2 = c.a(str.getBytes(UCHeaderHelperV2.UTF_8));
        } catch (Throwable th) {
            com.baidu.xclient.gdid.j.d.a(th);
            bArr2 = null;
        }
        return d.b(bArr2, bArr);
    }
}
