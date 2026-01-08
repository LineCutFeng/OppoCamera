package com.baidu.mshield.x6.d;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.d.c;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.h;
import org.json.JSONObject;

/* compiled from: NetworkEngine.java */
/* loaded from: classes.dex */
public class a extends com.baidu.mshield.b.d.a {
    public b c;

    public a(Context context, Handler handler) {
        super(context, handler);
        this.b = context;
        this.c = b.a(context);
    }

    public String a(String str) {
        b bVar;
        String a2;
        String c;
        try {
            bVar = new b(this.b);
            try {
                a2 = h.a(16);
                c = this.c.c(a2);
            } catch (c unused) {
                com.baidu.mshield.b.c.a.a("getCheckZipResponse:NetworkErrorWrongResponseCodeException");
                if (bVar.F() == 0) {
                    bVar.d(-3);
                }
                return "";
            } catch (InterruptedException e) {
                bVar.m(0);
                f.b(e);
                return "";
            } catch (Throwable th) {
                f.b(th);
                return "";
            }
        } catch (Throwable th2) {
            f.b(th2);
        }
        if (TextUtils.isEmpty(c)) {
            return "";
        }
        String a3 = a(c, h.b(com.baidu.mshield.b.a.c.a(str.getBytes()), a2.getBytes()));
        com.baidu.mshield.b.c.a.a("getCheckZipResponse:" + a3);
        if (TextUtils.isEmpty(a3)) {
            return "";
        }
        bVar.j("");
        bVar.a(0);
        bVar.w("");
        bVar.i(0);
        bVar.x("");
        bVar.m(1);
        JSONObject jSONObject = new JSONObject(a3);
        String string = jSONObject.getString("data");
        com.baidu.mshield.b.c.a.a("dataStr:" + string);
        String string2 = jSONObject.getString("skey");
        if (!(string == null || string2 == null)) {
            String str2 = new String(h.a(Base64.decode(string, 0), h.c(Base64.decode(string2.getBytes(), 0), e.a(com.baidu.mshield.utility.c.b(this.b)).getBytes())));
            com.baidu.mshield.b.c.a.a("dataDecrypt:".concat(str2));
            return str2;
        }
        return "";
    }

    public String b(String str) {
        try {
            String a2 = h.a(16);
            String a3 = this.c.a(a2);
            if (TextUtils.isEmpty(a3)) {
                return "";
            }
            String a4 = a(a3, h.b(com.baidu.mshield.b.a.c.a(str.getBytes()), a2.getBytes()));
            com.baidu.mshield.b.c.a.a("getBdid:" + a4);
            if (TextUtils.isEmpty(a4)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(a4);
            String string = jSONObject.getString("data");
            com.baidu.mshield.b.c.a.a("dataStr:" + string);
            String string2 = jSONObject.getString("skey");
            if (string == null || string2 == null) {
                return "";
            }
            String str2 = new String(h.a(Base64.decode(string, 0), h.c(Base64.decode(string2.getBytes(), 0), e.a(com.baidu.mshield.utility.c.b(this.b)).getBytes())));
            com.baidu.mshield.b.c.a.a("dataDecrypt:".concat(str2));
            return str2;
        }
    }

    public String c(String str) {
        try {
            String a2 = h.a(16);
            String b = this.c.b(a2);
            if (TextUtils.isEmpty(b)) {
                return "";
            }
            byte[] b2 = h.b(com.baidu.mshield.b.a.c.a(str.getBytes()), a2.getBytes());
            com.baidu.mshield.b.c.a.a("getCharacter:" + b);
            String a3 = a(b, b2);
            com.baidu.mshield.b.c.a.a("getCharacter resp:" + a3);
            if (TextUtils.isEmpty(a3)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(a3);
            String optString = jSONObject.optString("skey");
            String optString2 = jSONObject.optString("data");
            String str2 = new String(h.a(Base64.decode(optString2.getBytes(), 0), h.c(Base64.decode(optString.getBytes(), 0), e.a(com.baidu.mshield.utility.c.b(this.b)).getBytes())));
            if (TextUtils.isEmpty(str2)) {
                return "";
            }
            com.baidu.mshield.b.c.a.a("getCharacter sdata:".concat(str2));
            return str2;
        }
    }
}
