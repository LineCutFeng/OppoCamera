package com.baidu.mshield.x0.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.b.a.b;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AppDetect.java */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: a  reason: collision with root package name */
    public static String f988a = "";

    /* compiled from: AppDetect.java */
    /* renamed from: com.baidu.mshield.x0.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0040a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ JSONObject f989a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ com.baidu.mshield.x0.l.a c;

        public C0040a(JSONObject jSONObject, Context context, com.baidu.mshield.x0.l.a aVar) {
            this.f989a = jSONObject;
            this.b = context;
            this.c = aVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i;
            JSONObject jSONObject;
            String str;
            int i2;
            String str2;
            String str3;
            String str4;
            String[] strArr;
            String str5;
            JSONObject jSONObject2;
            String str6 = "4";
            String str7 = "7";
            String str8 = "1";
            try {
                int optInt = this.f989a.optInt(str8, 0);
                String optString = this.f989a.optString(str6, "");
                String optString2 = this.f989a.optString(TrackHelper.VALUE_SOURCE_QQ_0, "");
                String optString3 = this.f989a.optString(TrackHelper.VALUE_SOURCE_QQ_1, "");
                if (this.f989a.has(str7)) {
                    i = this.f989a.optJSONObject(str7).optInt(str8, 1);
                } else {
                    i = 0;
                }
                String valueOf = String.valueOf(System.currentTimeMillis());
                com.baidu.mshield.b.c.a.b("detect app encryptStr====" + a.f988a);
                String b = com.baidu.xclient.gdid.a.b(a.f988a);
                com.baidu.mshield.b.c.a.b("detect app decryptStr====" + b);
                if (!TextUtils.isEmpty(b)) {
                    jSONObject = new JSONObject(b);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject3 = new JSONObject();
                String str9 = "8";
                String str10 = "0";
                if (jSONObject.length() > 0) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject optJSONObject = jSONObject.optJSONObject(next);
                        String optString4 = optJSONObject.optString("p");
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("f");
                        JSONObject jSONObject4 = new JSONObject();
                        PackageInfo b2 = b.b(this.b, optString4);
                        if (b2 != null) {
                            str2 = next;
                            if (optInt == 1) {
                                i2 = optInt;
                                jSONObject4.put(str10, e.a(new File(b2.applicationInfo.sourceDir)));
                            } else {
                                i2 = optInt;
                            }
                            jSONObject4.put(str8, str8);
                            if (b.c(this.b, optString4)) {
                                jSONObject4.put(str6, str8);
                            } else {
                                jSONObject4.put(str6, str10);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject5 = new JSONObject();
                            str = str6;
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    String next2 = keys2.next();
                                    String optString5 = optJSONObject2.optString(next2);
                                    if (TextUtils.isEmpty(optString5)) {
                                        i = i;
                                        str8 = str8;
                                        str10 = str10;
                                    } else {
                                        if (new File(optString5).exists()) {
                                            String[] a2 = b.a(optString5);
                                            jSONObject2 = optJSONObject2;
                                            stringBuffer.append(a2[0]);
                                            stringBuffer.append("#");
                                            str5 = str7;
                                            stringBuffer.append(a2[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(a2[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(a2[3]);
                                        } else {
                                            str5 = str7;
                                            jSONObject2 = optJSONObject2;
                                        }
                                        arrayList.add(optString5);
                                        jSONObject5.put(next2, stringBuffer.toString());
                                        i = i;
                                        str8 = str8;
                                        str10 = str10;
                                        str9 = str9;
                                        optJSONObject2 = jSONObject2;
                                        str7 = str5;
                                    }
                                }
                            }
                            jSONObject4.put("3", String.valueOf(b.a(this.b, optString4, arrayList)));
                            jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_0, jSONObject5.toString());
                            jSONObject4.put(TrackHelper.VALUE_SOURCE_QQ_1, b2.firstInstallTime);
                            str7 = str7;
                            jSONObject4.put(str7, b2.lastUpdateTime);
                            if (optJSONObject2 == null || optJSONObject2.length() <= 0) {
                                str8 = str8;
                                str4 = str9;
                                str3 = str10;
                                jSONObject4.put(str4, str3);
                            } else {
                                str8 = str8;
                                str4 = str9;
                                jSONObject4.put(str4, str8);
                                str3 = str10;
                            }
                            jSONObject4.put(TrackHelper.VALUE_SOURCE_DD, b2.versionName);
                            i = i;
                            if (i == 1) {
                                String[] a3 = b.a(this.b, optString4);
                                int i3 = 0;
                                while (i3 < a3.length) {
                                    String str11 = a3[i3];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str11)) {
                                        String[] a4 = b.a(str11);
                                        strArr = a3;
                                        stringBuffer2.append(a4[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[3]);
                                    } else {
                                        strArr = a3;
                                    }
                                    jSONObject4.put(String.valueOf(i3 + 10), stringBuffer2.toString());
                                    i3++;
                                    a3 = strArr;
                                }
                            }
                        } else {
                            str = str6;
                            str2 = next;
                            i2 = optInt;
                            str3 = str10;
                            str4 = str9;
                            jSONObject4.put(str8, str3);
                        }
                        jSONObject3.put(str2, jSONObject4);
                        jSONObject3 = jSONObject3;
                        str9 = str4;
                        str10 = str3;
                        optString = optString;
                        keys = keys;
                        jSONObject = jSONObject;
                        valueOf = valueOf;
                        optInt = i2;
                        str6 = str;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("3", jSONObject3);
                jSONObject6.put(str10, valueOf);
                jSONObject6.put(TrackHelper.VALUE_SOURCE_QQ_0, optString);
                jSONObject6.put(TrackHelper.VALUE_SOURCE_QQ_1, optString2);
                jSONObject6.put(str7, optString3);
                jSONObject6.put(str9, EngineImpl.getInstance(this.b).getPropertyByType("mod"));
                jSONArray.put(jSONObject6);
                com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
                d.b(this.b, jSONArray, "1001159");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(optString);
                stringBuffer3.append("_");
                stringBuffer3.append(optString2);
                stringBuffer3.append("_");
                stringBuffer3.append(optString3);
                this.c.f(stringBuffer3.toString());
                a.f988a = "";
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }

    public static void a(Context context) {
        JSONObject optJSONObject;
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String c = aVar.c("plc114");
            com.baidu.mshield.b.c.a.b("handleNativeCollect: policy=" + c);
            if (!TextUtils.isEmpty(c)) {
                JSONObject jSONObject = new JSONObject(c);
                boolean z = false;
                if (jSONObject.optInt("1", 0) == 1) {
                    z = true;
                }
                com.baidu.mshield.b.c.a.b("handleNativeCollect: sw=" + z);
                if (z && (optJSONObject = jSONObject.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optJSONObject("uv6")) != null) {
                    com.baidu.mshield.b.c.a.b("detect app encrypt===" + f988a);
                    int optInt = optJSONObject.optInt("3", 10);
                    if (!TextUtils.isEmpty(f988a)) {
                        new Timer().schedule(new C0040a(optJSONObject, context, aVar), (long) (optInt * 1000));
                    }
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
