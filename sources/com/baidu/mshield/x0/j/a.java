package com.baidu.mshield.x0.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.a.c;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x6.f.f;
import com.baidu.mshield.x6.f.l;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import org.json.JSONObject;

/* compiled from: PolicyManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f1009a;
    public final Context b;

    /* compiled from: PolicyManager.java */
    /* renamed from: com.baidu.mshield.x0.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0043a extends com.baidu.mshield.x0.d.h.b {
        public final /* synthetic */ b b;

        public C0043a(b bVar) {
            this.b = bVar;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            a.this.a(this.b);
        }
    }

    /* compiled from: PolicyManager.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i);
    }

    public a(Context context) {
        this.b = context;
    }

    public final void b(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                l.e = "";
                return;
            }
            boolean a2 = f.a(this.b, false);
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.b);
            if (a2) {
                bVar.v(jSONObject.toString());
                l.e = "";
            } else {
                l.e = jSONObject.toString();
                bVar.p();
            }
            com.baidu.mshield.b.c.a.b("handleRmfPolicy ungz:".concat(new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), UCHeaderHelperV2.UTF_8)));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static synchronized a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (f1009a == null) {
                f1009a = new a(context);
            }
            aVar = f1009a;
        }
        return aVar;
    }

    public final int a(b bVar) {
        boolean z;
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            long j = aVar.j();
            long m = ((long) aVar.m()) * 60000;
            long currentTimeMillis = System.currentTimeMillis();
            if (m <= 0) {
                if (bVar != null) {
                    bVar.a(1);
                }
                return 1;
            }
            if (currentTimeMillis - j >= m) {
                z = d.n(this.b) ? a() : false;
                aVar.c(currentTimeMillis);
            } else {
                z = false;
            }
            if (z) {
                if (bVar != null) {
                    bVar.a(0);
                }
                return 0;
            }
            if (bVar != null) {
                bVar.a(1);
            }
            return 1;
        } catch (Throwable th) {
            d.a(th);
            if (bVar != null) {
                bVar.a(2);
            }
            return 2;
        }
    }

    public final void b(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleFgPolicy:" + str);
            l.b(this.b, str);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public int a(b bVar, boolean z) {
        if (!z) {
            return a(bVar);
        }
        com.baidu.mshield.x0.d.h.d.b().a(new C0043a(bVar));
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x016e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x016e, blocks: (B:6:0x0011, B:22:0x0050, B:23:0x0055, B:27:0x0064, B:41:0x00e3, B:43:0x00ec, B:44:0x010a, B:32:0x0090, B:34:0x0098, B:35:0x009c, B:49:0x012e, B:51:0x0137, B:52:0x013b, B:53:0x0149, B:45:0x0115, B:47:0x011d, B:48:0x0121, B:36:0x00a6, B:38:0x00af, B:39:0x00b3, B:28:0x0078, B:30:0x0081, B:31:0x0085, B:40:0x00be), top: B:67:0x0011 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean a() {
        /*
        // Method dump skipped, instructions count: 375
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.j.a.a():boolean");
    }

    public final void a(JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("handleDrfPolicy:" + jSONObject);
            com.baidu.mshield.x6.b.b bVar = new com.baidu.mshield.x6.b.b(this.b);
            if (jSONObject == null) {
                l.d = "";
                return;
            }
            l.d = jSONObject.toString();
            com.baidu.mshield.b.c.a.b("handleDrfPolicy ungz:".concat(new String(c.b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), UCHeaderHelperV2.UTF_8)));
            bVar.g(jSONObject.optString("2"));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(com.baidu.mshield.x0.l.a aVar, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
        if (optJSONObject != null) {
            int optInt = optJSONObject.optInt("1", 0);
            if (optInt == 0 && aVar.d()) {
                EngineImpl.getInstance(this.b).unload();
            }
            aVar.b(optInt);
            aVar.f(optJSONObject.optInt(TrackHelper.VALUE_SOURCE_DD, 0));
            aVar.g(optJSONObject.optInt(TrackHelper.VALUE_SOURCE_IS_IM, 3));
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        int i;
        try {
            com.baidu.mshield.b.c.a.b("handleSecPolicy:" + jSONObject.toString());
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(this.b);
            JSONObject optJSONObject = jSONObject.optJSONObject("3");
            if (optJSONObject != null) {
                str4 = "95";
                aVar.b("plc03", optJSONObject.toString());
                com.baidu.mshield.b.c.a.b("3" + optJSONObject);
            } else {
                str4 = "95";
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(TrackHelper.VALUE_SOURCE_IS_IM);
            if (optJSONObject2 != null) {
                aVar.b("plc15", optJSONObject2.toString());
                com.baidu.mshield.b.c.a.b(TrackHelper.VALUE_SOURCE_IS_IM + optJSONObject2);
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("16");
            if (optJSONObject3 != null) {
                aVar.b("plc16", optJSONObject3.toString());
                com.baidu.mshield.b.c.a.b("16" + optJSONObject3);
            }
            JSONObject optJSONObject4 = jSONObject.optJSONObject("18");
            if (optJSONObject4 != null) {
                aVar.b("plc18", optJSONObject4.toString());
                com.baidu.mshield.b.c.a.b("18" + optJSONObject4);
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject("20");
            if (optJSONObject5 != null) {
                aVar.b("plc20", optJSONObject5.toString());
                com.baidu.mshield.b.c.a.b("20" + optJSONObject5);
            }
            JSONObject optJSONObject6 = jSONObject.optJSONObject("36");
            if (optJSONObject6 != null) {
                aVar.b("plc36", optJSONObject6.toString());
                com.baidu.mshield.b.c.a.b("36" + optJSONObject6);
            }
            JSONObject optJSONObject7 = jSONObject.optJSONObject("62");
            if (optJSONObject7 != null) {
                aVar.b("plc62", optJSONObject7.toString());
                com.baidu.mshield.b.c.a.b("62" + optJSONObject7.toString());
            }
            JSONObject optJSONObject8 = jSONObject.optJSONObject("71");
            if (optJSONObject8 != null) {
                aVar.b("plc71", optJSONObject8.toString());
                com.baidu.mshield.b.c.a.b("71" + optJSONObject8);
            }
            JSONObject optJSONObject9 = jSONObject.optJSONObject("83");
            if (optJSONObject9 != null) {
                aVar.b("plc83", optJSONObject9.toString());
                com.baidu.mshield.b.c.a.b("83" + optJSONObject9);
            }
            JSONObject optJSONObject10 = jSONObject.optJSONObject("84");
            if (optJSONObject10 != null) {
                aVar.b("plc84", optJSONObject10.toString());
                com.baidu.mshield.b.c.a.b("84" + optJSONObject10);
            }
            JSONObject optJSONObject11 = jSONObject.optJSONObject("94");
            if (optJSONObject11 != null) {
                aVar.b("plc94", optJSONObject11.toString());
                com.baidu.mshield.b.c.a.b("94" + optJSONObject11);
            }
            JSONObject optJSONObject12 = jSONObject.optJSONObject(str4);
            if (optJSONObject12 != null) {
                aVar.b("plc95", optJSONObject12.toString());
                com.baidu.mshield.b.c.a.b(str4 + optJSONObject12.toString());
            }
            JSONObject optJSONObject13 = jSONObject.optJSONObject("107");
            if (optJSONObject13 != null) {
                aVar.b("plc107", optJSONObject13.toString());
                com.baidu.mshield.b.c.a.b("107" + optJSONObject13.toString());
                if (optJSONObject13.has(TrackHelper.VALUE_SOURCE_QQ_0)) {
                    JSONObject optJSONObject14 = optJSONObject13.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                    if (optJSONObject14.has("t")) {
                        aVar.d(optJSONObject14.optInt("t", 180));
                    }
                }
            }
            JSONObject optJSONObject15 = jSONObject.optJSONObject("51");
            if (optJSONObject15 != null) {
                aVar.b("plc51", optJSONObject15.toString());
                a(aVar, optJSONObject15);
                com.baidu.mshield.b.c.a.b("51" + optJSONObject15.toString());
            }
            JSONObject optJSONObject16 = jSONObject.optJSONObject("102");
            if (optJSONObject16 != null) {
                aVar.b("plc102", optJSONObject16.toString());
                int optInt = optJSONObject16.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optInt("1", 60);
                aVar.c(optInt);
                com.baidu.mshield.x0.g.a.d = (long) optInt;
                com.baidu.mshield.b.c.a.b("102" + optJSONObject16.toString());
            }
            JSONObject optJSONObject17 = jSONObject.optJSONObject("104");
            if (optJSONObject17 != null) {
                aVar.b("plc104", optJSONObject17.toString());
                com.baidu.mshield.b.c.a.b("104" + optJSONObject17.toString());
            }
            JSONObject optJSONObject18 = jSONObject.optJSONObject("114");
            if (optJSONObject18 != null) {
                com.baidu.mshield.b.c.a.b("114" + optJSONObject18.toString());
                JSONObject optJSONObject19 = optJSONObject18.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                if (!optJSONObject19.has("uv6") || !optJSONObject19.optJSONObject("uv6").has("2")) {
                    aVar.b("plc114", optJSONObject18.toString());
                } else {
                    com.baidu.mshield.x0.c.a.f988a = optJSONObject19.optJSONObject("uv6").optString("2");
                    com.baidu.mshield.b.c.a.b("policy detect app encrypt===" + com.baidu.mshield.x0.c.a.f988a);
                    optJSONObject19.optJSONObject("uv6").remove("2");
                    com.baidu.mshield.b.c.a.b("policy detect encryptStr====" + com.baidu.mshield.x0.c.a.f988a);
                    aVar.b("plc114", optJSONObject18.toString());
                }
            }
            JSONObject optJSONObject20 = jSONObject.optJSONObject("115");
            if (optJSONObject20 != null) {
                String c = aVar.c("plc115");
                String str7 = "";
                if (!TextUtils.isEmpty(c)) {
                    JSONObject jSONObject2 = new JSONObject(c);
                    aVar.a(jSONObject2.optInt("3"));
                    JSONObject optJSONObject21 = jSONObject2.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                    str5 = (!optJSONObject21.has("uv4") || !optJSONObject21.optJSONObject("uv4").has("2")) ? str7 : optJSONObject21.optJSONObject("uv4").optString("2");
                    str6 = (!optJSONObject21.has("uv4") || !optJSONObject21.optJSONObject("uv4").has("4")) ? str7 : optJSONObject21.optJSONObject("uv4").optString("4");
                } else {
                    str6 = str7;
                    str5 = str6;
                }
                com.baidu.mshield.b.c.a.b("115" + optJSONObject20.toString());
                JSONObject optJSONObject22 = optJSONObject20.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                if (optJSONObject22.has("uv4")) {
                    JSONObject optJSONObject23 = optJSONObject22.optJSONObject("uv4");
                    if (optJSONObject23.has("4")) {
                        str7 = optJSONObject23.optString("4");
                        aVar.e(str7);
                    }
                    int i2 = 0;
                    if (optJSONObject23.has("7")) {
                        int optInt2 = optJSONObject23.optJSONObject("7").optInt("2", 0);
                        i = optJSONObject23.optJSONObject("7").optInt("3", 0);
                        i2 = optInt2;
                    } else {
                        i = 0;
                    }
                    if (optJSONObject23.has("2")) {
                        String optString = optJSONObject23.optString("2");
                        if (i2 != 0 && !TextUtils.isEmpty(str7)) {
                            if (TextUtils.isEmpty(optString) && !TextUtils.isEmpty(str7) && str7.equals(str6)) {
                                optJSONObject23.put("2", str5);
                            }
                        }
                        com.baidu.mshield.x0.c.c.f990a = optString;
                        optJSONObject23.remove("2");
                    }
                    if (!TextUtils.isEmpty(str7) && !str7.equals(str6) && i == 1) {
                        aVar.a(0L);
                    }
                    aVar.b("plc115", optJSONObject20.toString());
                } else {
                    aVar.b("plc115", optJSONObject20.toString());
                }
            }
            aVar.a(true);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public final void a(String str) {
        try {
            com.baidu.mshield.b.c.a.b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String a2 = e.a(str);
                l.c = a2;
                new com.baidu.mshield.x6.b.b(this.b).h(a2);
                String str2 = new String(c.b(Base64.decode(str.getBytes(), 0)), UCHeaderHelperV2.UTF_8);
                com.baidu.mshield.b.c.a.b("handleEmulatorSig ungz:".concat(str2));
                l.f1029a = str2;
                return;
            }
            f.c(this.b);
        } catch (Throwable th) {
            while (true) {
                d.a(th);
                return;
            }
        }
    }
}
