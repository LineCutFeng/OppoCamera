package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.util.cbor.CborException;
import org.json.JSONObject;

/* compiled from: Message.java */
/* loaded from: classes.dex */
public final class myc {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f7381a;
    public byte[] b;
    public byte[] c;
    public int d = 1;
    public int e = 1;

    public static myc a(String str) {
        myc myc = new myc();
        JSONObject jSONObject = new JSONObject(str);
        try {
            b(myc, jSONObject);
        } catch (CborException e) {
            e.printStackTrace();
        }
        try {
            c(myc, jSONObject);
        } catch (CborException e2) {
            e2.printStackTrace();
        }
        String optString = jSONObject.optString("payload");
        if (!optString.isEmpty()) {
            myc.c = Base64.decode(optString, 2);
        }
        return myc;
    }

    public static void b(myc myc, JSONObject jSONObject) {
        if (jSONObject instanceof x83) {
            x83 x83 = (x83) jSONObject;
            if (x83.b("e")) {
                myc.f7381a = ((q83) x83.c("e")).b();
                myc.d = 1;
                return;
            } else if (x83.b("e_comp")) {
                myc.f7381a = ((q83) x83.c("e_comp")).b();
                myc.d = 5;
                return;
            } else if (x83.b("e_uncomp")) {
                myc.f7381a = ((q83) x83.c("e_uncomp")).b();
                myc.d = 6;
                return;
            }
        }
        String optString = jSONObject.optString("e");
        if (!optString.isEmpty()) {
            myc.f7381a = Base64.decode(optString, 2);
            myc.d = 1;
            return;
        }
        String optString2 = jSONObject.optString("e_comp");
        if (!optString2.isEmpty()) {
            myc.f7381a = Base64.decode(optString2, 2);
            myc.d = 5;
            return;
        }
        String optString3 = jSONObject.optString("e_uncomp");
        if (!optString3.isEmpty()) {
            myc.f7381a = Base64.decode(optString3, 2);
            myc.d = 6;
        }
    }

    public static void c(myc myc, JSONObject jSONObject) {
        if (jSONObject instanceof x83) {
            x83 x83 = (x83) jSONObject;
            if (x83.b("s")) {
                myc.b = ((q83) x83.c("s")).b();
                myc.e = 1;
                return;
            } else if (x83.b("s_cert")) {
                myc.b = ((q83) x83.c("s_cert")).b();
                myc.e = 3;
                return;
            } else if (x83.b("s_comp")) {
                myc.b = ((q83) x83.c("s_comp")).b();
                myc.e = 5;
                return;
            } else if (x83.b("s_uncomp")) {
                myc.b = ((q83) x83.c("s_uncomp")).b();
                myc.e = 6;
                return;
            } else if (x83.b("s_sn")) {
                myc.b = ((q83) x83.c("s_sn")).b();
                myc.e = 4;
                return;
            } else if (x83.b("s_id")) {
                myc.b = ((q83) x83.c("s_id")).b();
                myc.e = 2;
                return;
            }
        }
        String optString = jSONObject.optString("s");
        if (!optString.isEmpty()) {
            myc.b = Base64.decode(optString, 2);
            myc.e = 1;
            return;
        }
        String optString2 = jSONObject.optString("s_cert");
        if (!optString2.isEmpty()) {
            myc.b = Base64.decode(optString2, 2);
            myc.e = 3;
            return;
        }
        String optString3 = jSONObject.optString("s_comp");
        if (!optString3.isEmpty()) {
            myc.b = Base64.decode(optString3, 2);
            myc.e = 5;
            return;
        }
        String optString4 = jSONObject.optString("s_uncomp");
        if (!optString4.isEmpty()) {
            myc.b = Base64.decode(optString4, 2);
            myc.e = 6;
            return;
        }
        String optString5 = jSONObject.optString("s_sn");
        if (!optString5.isEmpty()) {
            myc.b = Base64.decode(optString5, 2);
            myc.e = 4;
            return;
        }
        String optString6 = jSONObject.optString("s_id");
        if (!optString6.isEmpty()) {
            myc.b = Base64.decode(optString6, 2);
            myc.e = 2;
        }
    }
}
