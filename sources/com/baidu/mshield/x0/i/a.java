package com.baidu.mshield.x0.i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.utility.c;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.f.f;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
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

    public HashMap<String, String> b() {
        String str;
        HashMap<String, String> hashMap = new HashMap<>();
        try {
            byte[] d = d.d();
            String a2 = this.c.a(URLEncoder.encode(Base64.encodeToString(com.baidu.mshield.b.f.d.d(d, e.a(c.b(this.b)).getBytes()), 0)));
            if (TextUtils.isEmpty(a2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            jSONObject2.put("so", aVar.p());
            jSONObject.put("jwl", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            String c = aVar.c("plc114");
            if (!TextUtils.isEmpty(c)) {
                JSONObject jSONObject5 = new JSONObject(c);
                if (!jSONObject5.has(TrackHelper.VALUE_SOURCE_QQ_0) || !jSONObject5.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).has("uv6")) {
                    str = " model: ";
                } else {
                    String optString = jSONObject5.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optJSONObject("uv6").optString("4", "");
                    str = " model: ";
                    String optString2 = jSONObject5.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optJSONObject("uv6").optString(TrackHelper.VALUE_SOURCE_QQ_0, "");
                    String optString3 = jSONObject5.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optJSONObject("uv6").optString(TrackHelper.VALUE_SOURCE_QQ_1, "");
                    jSONObject4.put("4", optString);
                    jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_0, optString2);
                    jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_1, optString3);
                }
            } else {
                str = " model: ";
                jSONObject4.put("4", "0");
                jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_0, "0");
                jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_1, "0");
            }
            jSONObject3.put("uv6", jSONObject4);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("4", "");
            String c2 = aVar.c("plc115");
            if (!TextUtils.isEmpty(c2)) {
                JSONObject optJSONObject = new JSONObject(c2).optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                if (optJSONObject.has("uv4") && optJSONObject.optJSONObject("uv4").has("4")) {
                    jSONObject6.put("4", optJSONObject.optJSONObject("uv4").optString("4"));
                }
            }
            jSONObject3.put("uv4", jSONObject6);
            jSONObject.put("sec", jSONObject3);
            String y = new b(this.b).y();
            if (!TextUtils.isEmpty(y)) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("ver", y);
                jSONObject.put("sig", jSONObject7);
            }
            b bVar = new b(this.b);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("1", bVar.x());
            String L = bVar.L();
            if (TextUtils.isEmpty(L)) {
                String a3 = g.a(this.b);
                com.baidu.mshield.b.c.a.b(" manufacturer: " + a3.toLowerCase());
                if (!TextUtils.isEmpty(a3)) {
                    L = e.a(a3.toLowerCase());
                    bVar.l(L);
                }
            }
            jSONObject8.put("2", L);
            String M = bVar.M();
            if (TextUtils.isEmpty(M)) {
                String propertyByType = EngineImpl.getInstance(this.b).getPropertyByType("mod");
                com.baidu.mshield.b.c.a.b(str + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    M = e.a(propertyByType.toLowerCase());
                    bVar.m(M);
                }
            }
            jSONObject8.put("3", M);
            String s = bVar.s();
            if (TextUtils.isEmpty(s)) {
                String lowerCase = Build.ID.toLowerCase();
                com.baidu.mshield.b.c.a.b(" buildId: " + lowerCase);
                s = e.a(lowerCase);
                bVar.d(s);
            }
            jSONObject8.put("4", s);
            String d2 = bVar.d();
            if (TextUtils.isEmpty(d2)) {
                String b = g.b(this.b);
                com.baidu.mshield.b.c.a.b(" romName: " + b.toLowerCase());
                if (!TextUtils.isEmpty(b)) {
                    d2 = e.a(b.toLowerCase());
                    bVar.t(d2);
                }
            }
            jSONObject8.put(TrackHelper.VALUE_SOURCE_QQ_0, d2);
            String e = bVar.e();
            if (TextUtils.isEmpty(e)) {
                String c3 = g.c(this.b);
                com.baidu.mshield.b.c.a.b(" romVersion: " + c3.toLowerCase());
                if (!TextUtils.isEmpty(c3)) {
                    e = e.a(c3.toLowerCase());
                    bVar.u(e);
                }
            }
            jSONObject8.put(TrackHelper.VALUE_SOURCE_QQ_1, e);
            String t = bVar.t();
            if (TextUtils.isEmpty(t)) {
                String propertyByType2 = EngineImpl.getInstance(this.b).getPropertyByType("arv");
                com.baidu.mshield.b.c.a.b(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    t = e.a(propertyByType2.toLowerCase());
                    bVar.e(t);
                }
            }
            jSONObject8.put("7", t);
            String d3 = f.d(this.b);
            if (TextUtils.isEmpty(d3)) {
                jSONObject8.put(TrackHelper.VALUE_SOURCE_DD, "");
            } else {
                try {
                    jSONObject8.put(TrackHelper.VALUE_SOURCE_DD, new JSONObject(d3).optString("2", ""));
                } catch (Throwable th) {
                    d.a(th);
                }
            }
            jSONObject.put("f", jSONObject8);
            jSONObject.put("prv", "1");
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("cu", d.i(this.b));
            jSONObject9.put("zi", c.b(this.b));
            jSONObject9.put("cuw", new com.baidu.mshield.x6.b.c(this.b).a());
            jSONObject.put("ids", jSONObject9);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            String jSONObject10 = d.a(this.b, "1044103", jSONArray).toString();
            byte[] a4 = this.c.a(d, jSONObject10);
            com.baidu.mshield.b.c.a.b("getPolicy: " + jSONObject10);
            String a5 = a(a2, a4);
            new b(this.b).a(System.currentTimeMillis(), !TextUtils.isEmpty(a5));
            com.baidu.mshield.b.c.a.b("get policy r: " + a5);
            if (TextUtils.isEmpty(a5)) {
                return null;
            }
            JSONObject jSONObject11 = new JSONObject(a5);
            String optString4 = jSONObject11.optString("skey");
            String optString5 = jSONObject11.optString("data");
            String str2 = new String(com.baidu.mshield.b.a.c.b(com.baidu.mshield.b.f.d.a(Base64.decode(optString5.getBytes(), 0), com.baidu.mshield.b.f.d.c(Base64.decode(optString4.getBytes(), 0), a().getBytes()))));
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            com.baidu.mshield.b.c.a.b("policy d: " + str2);
            hashMap.put(MapBundleKey.MapObjKey.OBJ_URL, a2);
            hashMap.put("source", a5);
            hashMap.put("decrpt", str2);
            return hashMap;
        } catch (Throwable th2) {
            d.a(th2);
            return null;
        }
    }
}
