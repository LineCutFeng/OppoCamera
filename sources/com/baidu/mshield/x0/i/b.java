package com.baidu.mshield.x0.i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.x0.d.d;
import com.platform.usercenter.network.header.UCHeaderHelperV2;

/* compiled from: Protocol.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public Context f1008a;
    public String b = "";

    public b(Context context) {
        this.f1008a = context;
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            bVar = new b(context);
        }
        return bVar;
    }

    public String b(String str) {
        StringBuilder sb = new StringBuilder();
        String c = d.c();
        sb.append(a("p/1/r", str));
        sb.append("&msg_id=" + c);
        return sb.toString();
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String l = d.l(this.f1008a);
        if (!TextUtils.isEmpty(l)) {
            this.b = l;
        }
        return this.b;
    }

    public byte[] a(byte[] bArr, String str) {
        try {
            return com.baidu.mshield.b.f.d.b(c.a(str.getBytes(UCHeaderHelperV2.UTF_8)), bArr);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public String a(String str) {
        return a("s/5/aio", str);
    }

    public final String a(String str, String str2, String str3) {
        try {
            String c = d.c(this.f1008a);
            String d = d.d(this.f1008a);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            String a2 = d.a(c, d, currentTimeMillis);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a());
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append("/" + c);
            stringBuffer.append("/" + currentTimeMillis);
            stringBuffer.append("/" + a2);
            stringBuffer.append("?skey=" + str2);
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&page=" + str3);
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public final String a(String str, String str2) {
        return a(str, str2, "");
    }
}
