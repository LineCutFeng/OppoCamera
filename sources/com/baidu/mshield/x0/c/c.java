package com.baidu.mshield.x0.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.b.a.b;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.d.d;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AppDetectRoutine.java */
/* loaded from: classes.dex */
public class c extends b {

    /* renamed from: a  reason: collision with root package name */
    public static String f990a;
    public static String b;

    /* compiled from: AppDetectRoutine.java */
    /* loaded from: classes.dex */
    public static class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ JSONObject f991a;
        public final /* synthetic */ Context b;

        public a(JSONObject jSONObject, Context context) {
            this.f991a = jSONObject;
            this.b = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i;
            JSONObject jSONObject;
            String str;
            String str2;
            int i2;
            JSONObject jSONObject2;
            boolean z;
            int i3;
            String str3;
            String str4;
            JSONObject jSONObject3;
            String str5;
            String str6 = "4";
            String str7 = "1";
            try {
                int optInt = this.f991a.optInt(str7, 0);
                String optString = this.f991a.optString(str6, "");
                if (this.f991a.has("7")) {
                    i = this.f991a.optJSONObject("7").optInt(str7, 1);
                } else {
                    i = 0;
                }
                String valueOf = String.valueOf(System.currentTimeMillis());
                com.baidu.mshield.b.c.a.b("detect app encryptStr====" + c.b);
                String b = com.baidu.xclient.gdid.a.b(c.b);
                com.baidu.mshield.b.c.a.b("detect app decryptStr====" + b);
                if (!TextUtils.isEmpty(b)) {
                    jSONObject = new JSONObject(b);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject4 = new JSONObject();
                String str8 = "8";
                String str9 = "0";
                if (jSONObject.length() > 0) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject optJSONObject = jSONObject.optJSONObject(next);
                        String optString2 = optJSONObject.optString("p");
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("f");
                        JSONObject jSONObject5 = new JSONObject();
                        PackageInfo b2 = b.b(this.b, optString2);
                        if (b2 != null) {
                            jSONObject2 = jSONObject4;
                            if (optInt == 1) {
                                i2 = optInt;
                                jSONObject5.put(str9, e.a(new File(b2.applicationInfo.sourceDir)));
                            } else {
                                i2 = optInt;
                            }
                            jSONObject5.put(str7, str7);
                            if (b.c(this.b, optString2)) {
                                jSONObject5.put(str6, str7);
                            } else {
                                jSONObject5.put(str6, str9);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str2 = str6;
                            if (optJSONObject2 != null) {
                                Iterator<String> keys2 = optJSONObject2.keys();
                                while (keys2.hasNext()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    String next2 = keys2.next();
                                    String optString3 = optJSONObject2.optString(next2);
                                    if (TextUtils.isEmpty(optString3)) {
                                        next = next;
                                        str9 = str9;
                                        i = i;
                                    } else {
                                        if (new File(optString3).exists()) {
                                            String[] a2 = b.a(optString3);
                                            str5 = str8;
                                            stringBuffer.append(a2[0]);
                                            stringBuffer.append("#");
                                            jSONObject3 = optJSONObject2;
                                            stringBuffer.append(a2[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(a2[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(a2[3]);
                                        } else {
                                            jSONObject3 = optJSONObject2;
                                            str5 = str8;
                                        }
                                        arrayList.add(optString3);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        next = next;
                                        str9 = str9;
                                        i = i;
                                        str7 = str7;
                                        str8 = str5;
                                        optJSONObject2 = jSONObject3;
                                    }
                                }
                            }
                            str = next;
                            jSONObject5.put("3", String.valueOf(b.a(this.b, optString2, arrayList)));
                            jSONObject5.put(TrackHelper.VALUE_SOURCE_QQ_0, jSONObject6.toString());
                            jSONObject5.put(TrackHelper.VALUE_SOURCE_QQ_1, b2.firstInstallTime);
                            jSONObject5.put("7", b2.lastUpdateTime);
                            if (optJSONObject2 == null || optJSONObject2.length() <= 0) {
                                str7 = str7;
                                str4 = str8;
                                str3 = str9;
                                jSONObject5.put(str4, str3);
                            } else {
                                str7 = str7;
                                str4 = str8;
                                jSONObject5.put(str4, str7);
                                str3 = str9;
                            }
                            jSONObject5.put(TrackHelper.VALUE_SOURCE_DD, b2.versionName);
                            i3 = i;
                            if (i3 == 1) {
                                String[] a3 = b.a(this.b, optString2);
                                for (int i4 = 0; i4 < a3.length; i4++) {
                                    String str10 = a3[i4];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str10)) {
                                        String[] a4 = b.a(str10);
                                        stringBuffer2.append(a4[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(a4[3]);
                                    }
                                    jSONObject5.put(String.valueOf(i4 + 10), stringBuffer2.toString());
                                }
                                z = true;
                            } else {
                                z = true;
                            }
                        } else {
                            str2 = str6;
                            jSONObject2 = jSONObject4;
                            i2 = optInt;
                            str3 = str9;
                            i3 = i;
                            str = next;
                            str4 = str8;
                            z = true;
                            jSONObject5.put(str7, str3);
                        }
                        jSONObject2.put(str, jSONObject5);
                        i = i3;
                        keys = keys;
                        jSONObject = jSONObject;
                        optString = optString;
                        valueOf = valueOf;
                        str8 = str4;
                        str9 = str3;
                        optInt = i2;
                        jSONObject4 = jSONObject2;
                        str6 = str2;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("3", jSONObject4);
                jSONObject7.put(str9, valueOf);
                jSONObject7.put(TrackHelper.VALUE_SOURCE_QQ_0, optString);
                jSONObject7.put(str8, EngineImpl.getInstance(this.b).getPropertyByType("mod"));
                jSONArray.put(jSONObject7);
                com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
                d.b(this.b, jSONArray, "1001159");
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String c = aVar.c("plc115");
            com.baidu.mshield.b.c.a.b("handleCollectRoutine: policy=" + c);
            if (!TextUtils.isEmpty(c)) {
                JSONObject jSONObject = new JSONObject(c);
                int i = 0;
                boolean z = true;
                if (jSONObject.optInt("1", 0) != 1) {
                    z = false;
                }
                com.baidu.mshield.b.c.a.b("handleCollectRoutine: sw=" + z);
                if (z) {
                    if (System.currentTimeMillis() - aVar.h() < ((long) jSONObject.optInt("3", 24)) * TextUtil.ONE_HOUR) {
                        com.baidu.mshield.b.c.a.b("handleCollectRoutine not time");
                        return;
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject(TrackHelper.VALUE_SOURCE_QQ_0).optJSONObject("uv4");
                    if (optJSONObject != null) {
                        int optInt = optJSONObject.optInt("3", 10);
                        if (optJSONObject.has("7")) {
                            i = optJSONObject.optJSONObject("7").optInt("2", 0);
                        }
                        if (i == 0) {
                            b = f990a;
                        } else {
                            b = optJSONObject.optString("2");
                        }
                        if (!TextUtils.isEmpty(b)) {
                            new Timer().schedule(new a(optJSONObject, context), (long) (optInt * 1000));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
