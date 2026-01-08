package com.baidu.mshield.x6.f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.a.g;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.e.h;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: PolicyUtil.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public static String f1029a = null;
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = "";

    /* compiled from: PolicyUtil.java */
    /* loaded from: classes.dex */
    public static class a extends com.baidu.mshield.x6.f.m.a {
        public final /* synthetic */ int b;
        public final /* synthetic */ Context c;

        public a(int i, Context context) {
            this.b = i;
            this.c = context;
        }

        @Override // com.baidu.mshield.x6.f.m.a
        public void a() {
            try {
                com.baidu.mshield.b.c.a.a("token respone order trigger token delay : " + this.b);
                Thread.sleep((long) (this.b * 1000));
                h.a(this.c).a(7);
            } catch (Throwable th) {
                f.b(th);
            }
        }
    }

    public static int a(Context context, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        synchronized (l.class) {
            b bVar = new b(context);
            if (System.currentTimeMillis() - bVar.D() < 300000) {
                return -1;
            }
            String b2 = new com.baidu.mshield.x6.d.a(context, null).b(str);
            bVar.a(System.currentTimeMillis());
            com.baidu.mshield.b.c.a.c("ret: " + b2);
            if (TextUtils.isEmpty(b2)) {
                return -1;
            }
            JSONObject jSONObject = new JSONObject(b2);
            String optString = jSONObject.optString("status");
            String optString2 = jSONObject.optString("xid");
            String optString3 = jSONObject.optString("bs");
            if (optString != null && optString.equals("99999999")) {
                return -99;
            }
            if (!TextUtils.isEmpty(optString2)) {
                if (com.baidu.mshield.x6.c.b.b()) {
                    str5 = new b(context).Q();
                    str7 = b.b(context, "x_o_b_d");
                    str6 = b.a(context, ".x_o_b_d");
                } else {
                    str5 = new b(context).A();
                    str7 = b.b(context, "x_b_d");
                    str6 = b.a(context, ".x_b_d");
                }
                if (!optString2.equals(str7) || !optString2.equals(str6) || !optString2.equals(str5)) {
                    b.d(context, optString2);
                }
            }
            if (!TextUtils.isEmpty(optString3)) {
                if (com.baidu.mshield.x6.c.b.b()) {
                    str2 = new b(context).P();
                    str4 = b.b(context, "g_m_o_bs");
                    str3 = b.a(context, ".g_m_o_bs");
                } else {
                    str2 = new b(context).u();
                    str4 = b.b(context, "g_m_b_s");
                    str3 = b.a(context, ".g_m_b_s");
                }
                if (!optString3.equals(str4) || !optString3.equals(str3) || !optString3.equals(str2)) {
                    b.c(context, optString3);
                }
            }
            String optString4 = jSONObject.optString("ver");
            if (!TextUtils.isEmpty(optString4)) {
                b.e(context, optString4);
            }
            if (!TextUtils.isEmpty(optString4)) {
                b.e(context, optString4);
            }
            return 0;
        }
    }

    public static boolean b(Context context) {
        try {
            b bVar = new b(context);
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - bVar.I() > TextUtil.ONE_DAY) {
                bVar.e(1);
                bVar.b(currentTimeMillis);
                com.baidu.mshield.b.c.a.a("time limit , reset last time and count");
            }
            int H = bVar.H();
            if (H < bVar.k()) {
                int i = H + 1;
                bVar.e(i);
                com.baidu.mshield.b.c.a.a("count not limit return true , count : " + i);
                return true;
            }
            com.baidu.mshield.b.c.a.a("count limit return false ");
            return false;
        } catch (Throwable th) {
            f.b(th);
            return false;
        }
    }

    public static void b(Context context, String str) {
        JSONObject jSONObject;
        int i;
        try {
            if (!TextUtils.isEmpty(str)) {
                b bVar = new b(context);
                JSONObject jSONObject2 = new JSONObject(str);
                com.baidu.mshield.b.c.a.a("sdata:" + str);
                JSONObject optJSONObject = jSONObject2.optJSONObject("1");
                if (optJSONObject != null) {
                    bVar.a(b.f1015a, optJSONObject.toString());
                }
                JSONObject optJSONObject2 = jSONObject2.optJSONObject("2");
                if (optJSONObject2 != null) {
                    bVar.a(b.b, optJSONObject2.toString());
                }
                JSONObject optJSONObject3 = jSONObject2.optJSONObject("3");
                if (optJSONObject3 != null) {
                    bVar.a(b.c, optJSONObject3.toString());
                }
                JSONObject optJSONObject4 = jSONObject2.optJSONObject("4");
                if (optJSONObject4 != null) {
                    bVar.a(b.d, optJSONObject4.toString());
                }
                JSONObject optJSONObject5 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                if (optJSONObject5 != null) {
                    bVar.a(b.e, optJSONObject5.toString());
                }
                JSONObject optJSONObject6 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_1);
                if (optJSONObject6 != null) {
                    bVar.a(b.f, optJSONObject6.toString());
                }
                JSONObject optJSONObject7 = jSONObject2.optJSONObject("7");
                if (optJSONObject7 != null) {
                    bVar.a(b.g, optJSONObject7.toString());
                }
                JSONObject optJSONObject8 = jSONObject2.optJSONObject("8");
                if (optJSONObject8 != null) {
                    bVar.a(b.h, optJSONObject8.toString());
                }
                JSONObject optJSONObject9 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_DD);
                if (optJSONObject9 != null) {
                    bVar.a(b.i, optJSONObject9.toString());
                }
                JSONObject optJSONObject10 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_WHATSAPP);
                if (optJSONObject10 != null) {
                    bVar.a(b.j, optJSONObject10.toString());
                }
                JSONObject optJSONObject11 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_MESSENGER_0);
                if (optJSONObject11 != null) {
                    bVar.a(b.k, optJSONObject11.toString());
                }
                JSONObject optJSONObject12 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_MESSENGER_1);
                if (optJSONObject12 != null) {
                    bVar.a(b.l, optJSONObject12.toString());
                }
                JSONObject optJSONObject13 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_MESSENGER_2);
                if (optJSONObject13 != null) {
                    bVar.a(b.m, optJSONObject13.toString());
                }
                JSONObject optJSONObject14 = jSONObject2.optJSONObject("14");
                if (optJSONObject14 != null) {
                    JSONObject optJSONObject15 = optJSONObject14.optJSONObject("2");
                    if (optJSONObject15 != null && optJSONObject15.has("1")) {
                        String optString = optJSONObject15.optString("1");
                        com.baidu.mshield.b.c.a.a("14 prv 1 origin : " + optString);
                        optJSONObject15.put("1", Base64.encodeToString(c.a(optString.getBytes()), 0));
                        optJSONObject14.put("2", optJSONObject15);
                    }
                    bVar.a(b.n, optJSONObject14.toString());
                }
                JSONObject optJSONObject16 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_IS_IM);
                if (!(optJSONObject16 == null || (jSONObject = optJSONObject16.getJSONObject("2")) == null || (i = jSONObject.getInt("1")) == bVar.o() || i <= 0)) {
                    bVar.l(i);
                }
                JSONObject optJSONObject17 = jSONObject2.optJSONObject("19");
                if (optJSONObject17 != null) {
                    com.baidu.mshield.b.c.a.a("emulator retry policy:" + optJSONObject17.toString());
                    JSONObject optJSONObject18 = optJSONObject17.optJSONObject("2");
                    StringBuilder sb = new StringBuilder("emulator 2 json:");
                    sb.append(optJSONObject18);
                    com.baidu.mshield.b.c.a.a(sb.toString() == null ? "null" : optJSONObject18.toString());
                    if (optJSONObject18 != null) {
                        int optInt = optJSONObject18.optInt("1", 0);
                        com.baidu.mshield.b.c.a.a("emulator set totalCount:" + optInt);
                        bVar.c(optInt);
                    }
                }
                JSONObject optJSONObject19 = jSONObject2.optJSONObject("20");
                if (optJSONObject19 != null) {
                    bVar.a(b.o, optJSONObject19.toString());
                }
                JSONObject optJSONObject20 = jSONObject2.optJSONObject("22");
                if (optJSONObject20 != null) {
                    JSONObject optJSONObject21 = optJSONObject20.optJSONObject("2");
                    com.baidu.mshield.b.c.a.b("intervalJson=" + optJSONObject21);
                    if (optJSONObject21 != null) {
                        bVar.f(optJSONObject21.optInt("1", 180));
                        bVar.h(optJSONObject21.optInt("2", 360));
                        bVar.g(optJSONObject21.optInt("3", 360));
                        bVar.b(optJSONObject21.optInt(TrackHelper.VALUE_SOURCE_QQ_1, 10));
                        bVar.j(optJSONObject21.optInt("7", 10));
                    }
                }
                JSONObject optJSONObject22 = jSONObject2.optJSONObject("23");
                if (optJSONObject22 != null) {
                    bVar.a(b.p, optJSONObject22.toString());
                }
                JSONObject optJSONObject23 = jSONObject2.optJSONObject("24");
                if (optJSONObject23 != null) {
                    bVar.a(b.q, optJSONObject23.toString());
                }
                JSONObject optJSONObject24 = jSONObject2.optJSONObject("25");
                if (optJSONObject24 != null) {
                    bVar.a(b.r, optJSONObject24.toString());
                }
                JSONObject optJSONObject25 = jSONObject2.optJSONObject("26");
                if (optJSONObject25 != null) {
                    bVar.a(b.s, optJSONObject25.toString());
                }
                JSONObject optJSONObject26 = jSONObject2.optJSONObject("27");
                if (optJSONObject26 != null) {
                    bVar.a(b.t, optJSONObject26.toString());
                }
                JSONObject optJSONObject27 = jSONObject2.optJSONObject("28");
                if (optJSONObject27 != null) {
                    bVar.a(b.u, optJSONObject27.toString());
                }
                bVar.r(f.c());
                com.baidu.mshield.b.c.a.a("pull static Policy for load success");
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fe A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ff A[Catch: all -> 0x0114, TRY_ENTER, TryCatch #4 {all -> 0x0153, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x0018, B:9:0x0028, B:11:0x002e, B:13:0x0033, B:22:0x008e, B:24:0x0095, B:33:0x00e1, B:36:0x00e9, B:38:0x00ef, B:42:0x00f8, B:45:0x00ff, B:47:0x0105, B:49:0x010b, B:21:0x0082, B:25:0x0098, B:27:0x00a1, B:29:0x00a7, B:30:0x00b1, B:31:0x00ba, B:32:0x00da, B:50:0x0118, B:52:0x0134, B:54:0x013a, B:15:0x0041, B:18:0x0050, B:19:0x005f, B:20:0x007a), top: B:64:0x0008 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int a(android.content.Context r9, java.lang.String r10, int r11) {
        /*
        // Method dump skipped, instructions count: 364
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.f.l.a(android.content.Context, java.lang.String, int):int");
    }

    public static String a(Context context) {
        try {
            com.baidu.mshield.x6.d.a aVar = new com.baidu.mshield.x6.d.a(context, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("4", com.baidu.mshield.b.b.a.a(context));
            JSONObject jSONObject2 = new JSONObject();
            b bVar = new b(context);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1", bVar.x());
            String L = bVar.L();
            if (TextUtils.isEmpty(L)) {
                String a2 = g.a(context);
                com.baidu.mshield.b.c.a.a(" manufacturer: " + a2.toLowerCase());
                if (!TextUtils.isEmpty(a2)) {
                    L = e.a(a2.toLowerCase());
                    bVar.l(L);
                }
            }
            jSONObject3.put("2", L);
            String M = bVar.M();
            if (TextUtils.isEmpty(M)) {
                String propertyByType = EngineImpl.getInstance(context).getPropertyByType("mod");
                com.baidu.mshield.b.c.a.a(" model: " + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    M = e.a(propertyByType.toLowerCase());
                    bVar.m(M);
                }
            }
            jSONObject3.put("3", M);
            String s = bVar.s();
            if (TextUtils.isEmpty(s)) {
                String lowerCase = Build.ID.toLowerCase();
                com.baidu.mshield.b.c.a.a(" buildId: " + lowerCase);
                s = e.a(lowerCase);
                bVar.d(s);
            }
            jSONObject3.put("4", s);
            String d2 = bVar.d();
            if (TextUtils.isEmpty(d2)) {
                String b2 = g.b(context);
                com.baidu.mshield.b.c.a.a(" romName: " + b2.toLowerCase());
                if (!TextUtils.isEmpty(b2)) {
                    d2 = e.a(b2.toLowerCase());
                    bVar.t(d2);
                }
            }
            jSONObject3.put(TrackHelper.VALUE_SOURCE_QQ_0, d2);
            String e2 = bVar.e();
            if (TextUtils.isEmpty(e2)) {
                String c2 = g.c(context);
                com.baidu.mshield.b.c.a.a(" romVersion: " + c2.toLowerCase());
                if (!TextUtils.isEmpty(c2)) {
                    e2 = e.a(c2.toLowerCase());
                    bVar.u(e2);
                }
            }
            jSONObject3.put(TrackHelper.VALUE_SOURCE_QQ_1, e2);
            String t = bVar.t();
            if (TextUtils.isEmpty(t)) {
                String propertyByType2 = EngineImpl.getInstance(context).getPropertyByType("arv");
                com.baidu.mshield.b.c.a.a(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    t = e.a(propertyByType2.toLowerCase());
                    bVar.e(t);
                }
            }
            jSONObject3.put("7", t);
            String d3 = f.d(context);
            if (TextUtils.isEmpty(d3)) {
                jSONObject3.put(TrackHelper.VALUE_SOURCE_DD, "");
            } else {
                jSONObject3.put(TrackHelper.VALUE_SOURCE_DD, new JSONObject(d3).optString("2", ""));
            }
            jSONObject2.put("f", jSONObject3);
            jSONObject.put("module_section", new JSONArray().put(jSONObject2));
            com.baidu.mshield.b.c.a.a("f/2/sig post body : " + jSONObject.toString());
            return aVar.c(jSONObject.toString());
        } catch (Throwable unused) {
            return "";
        }
    }
}
