package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.http.detector.DetectListener;
import com.heytap.nearx.http.detector.NetworkDetector;
import com.heytap.nearx.http.detector.NetworkDetectorManager;
import com.heytap.okhttp.extension.hubble.HubbleEntity;
import com.oplus.aiunit.vision.glm;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttp;
import org.apache.commons.codec.language.Soundex;
import org.json.JSONObject;

/* compiled from: HttpStatHelper.kt */
/* loaded from: classes6.dex */
public final class l1a {

    /* renamed from: a  reason: collision with root package name */
    public final a8l f6581a;
    public final j0c b;
    public final Context c;
    public final h7l g;
    public final qx9 i;
    public final sh5 j;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public final Lazy h = LazyKt.lazy(new a(this));

    /* compiled from: HttpStatHelper.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<k01> {
        final /* synthetic */ l1a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l1a l1a) {
            super(0);
            this.this$0 = l1a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final k01 invoke() {
            l1a l1a = this.this$0;
            return new k01(l1a.c, l1a.b);
        }
    }

    /* compiled from: HttpStatHelper.kt */
    /* loaded from: classes6.dex */
    public static final class b implements DetectListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ig5 f6582a;

        public b(ig5 ig5) {
            this.f6582a = ig5;
        }
    }

    public l1a(qx9 qx9, k1a k1a, SharedPreferences sharedPreferences, sh5 sh5) {
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        Intrinsics.checkNotNullParameter(k1a, "heyConfig");
        Intrinsics.checkNotNullParameter(sh5, "deviceInfo");
        this.i = qx9;
        this.j = sh5;
        this.f6581a = k1a.b;
        this.b = qx9.h;
        this.c = qx9.g;
        this.g = new h7l(qx9, k1a, sharedPreferences);
    }

    public final void a(uw2 uw2, boolean z) {
        String str;
        LinkedHashMap linkedHashMap;
        if (!uw2.f11001a || uw2.b) {
            long uptimeMillis = SystemClock.uptimeMillis();
            j1a j1a = uw2.d;
            j1a.n = uptimeMillis;
            j1a.c = z;
            boolean c = this.j.c();
            qm4 qm4 = uw2.c;
            qm4.h = c;
            uw2.f11001a = true;
            boolean z2 = uw2.b;
            if (z2) {
                str = "10007";
            } else {
                str = "10001";
            }
            if (z2) {
                linkedHashMap = new LinkedHashMap();
                uw2.a(linkedHashMap);
                uw2.b(linkedHashMap);
                linkedHashMap.put("body_time", String.valueOf(j1a.o));
            } else {
                linkedHashMap = new LinkedHashMap();
                uw2.a(linkedHashMap);
                uw2.b(linkedHashMap);
                linkedHashMap.put("conn_count", String.valueOf(j1a.d));
                linkedHashMap.put("dns_info", CollectionsKt___CollectionsKt.joinToString$default(j1a.e, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null));
                linkedHashMap.put("dns_time", j1a.g.toString());
                linkedHashMap.put("connect_time", j1a.h.toString());
                linkedHashMap.put("tls_time", j1a.i.toString());
                linkedHashMap.put("request_time", j1a.j.toString());
                linkedHashMap.put("response_header_time", j1a.k.toString());
                linkedHashMap.put("cost_time", String.valueOf(j1a.n - j1a.m));
                linkedHashMap.put("protocols", qm4.j.toString());
                linkedHashMap.put(HubbleEntity.COLUMN_NETWORK_TYPE, qm4.e.toString());
                linkedHashMap.put("network_info", CollectionsKt___CollectionsKt.joinToString$default(qm4.f, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null));
                linkedHashMap.put("extra_time", CollectionsKt___CollectionsKt.joinToString$default(j1a.l, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null));
            }
            e(str, linkedHashMap);
        }
    }

    public final void b(uw2 uw2, Exception exc) {
        String str;
        Intrinsics.checkNotNullParameter(exc, "exception");
        StringBuilder b2 = uw2.e().b();
        StringBuilder sb = new StringBuilder();
        sb.append(exc.getClass().getName());
        sb.append("[(");
        sb.append(exc.getMessage());
        sb.append(")cause by:(");
        Throwable cause = exc.getCause();
        String str2 = null;
        if (cause != null) {
            str = cause.getClass().getName();
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",");
        Throwable cause2 = exc.getCause();
        if (cause2 != null) {
            str2 = cause2.getMessage();
        }
        sb.append(str2);
        sb.append(")]");
        b2.append(sb.toString());
        try {
            NetworkDetectorManager networkDetectorManager = (NetworkDetectorManager) this.i.b(NetworkDetectorManager.class);
            if (networkDetectorManager != null) {
                List<String> a2 = uw2.d().a();
                Map detect = networkDetectorManager.detect(uw2.e().a(), CollectionsKt.listOf((Object[]) new String[]{"NET_TYPE", "NET_CARRIER", "WLAN_RSSI", "MOBILE_RSSI", "MOBILE_ROAMING", "NET_PROXY", "NET_LOCAL_DNS", "NET_PING"}));
                ArrayList arrayList = new ArrayList(detect.size());
                for (Map.Entry entry : detect.entrySet()) {
                    arrayList.add(((String) entry.getKey()) + Soundex.SILENT_MARKER + ((String) entry.getValue()));
                }
                a2.addAll(arrayList);
                ig5 ig5 = (ig5) this.i.b(ig5.class);
                if (ig5 != null) {
                    networkDetectorManager.detectAsync(uw2.e().a(), NetworkDetector.Companion.getAllInfo(), new b(ig5));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void c(uw2 uw2, boolean z) {
        mci mci = uw2.e;
        mci.c = z;
        uw2.c.h = this.j.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uw2.a(linkedHashMap);
        uw2.c(linkedHashMap);
        linkedHashMap.put("body_time", String.valueOf(mci.i));
        e("10009", linkedHashMap);
    }

    public final void d(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "host");
        if (this.g.a()) {
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(str2, "host");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("isSuccess", String.valueOf(z));
            linkedHashMap.put("path", str);
            linkedHashMap.put("host", str2);
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("region", str3);
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put(DomainUnitEntity.COLUMN_ADG, str4);
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put(DomainUnitEntity.COLUMN_AUG, str5);
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("error_message", str6);
            linkedHashMap.put("package_name", ((k01) this.h.getValue()).c());
            linkedHashMap.put("client_version", OkHttp.VERSION);
            e(Const.EVENT_STAT, linkedHashMap);
        }
    }

    public final void e(String str, LinkedHashMap linkedHashMap) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putInt;
        String str2;
        j0c j0c = this.b;
        a8l a8l = this.f6581a;
        if (a8l != null) {
            a8l.a();
            j0c.i("Statistics-Helper", "app code is 20214 http request:" + this, null, new Object[0]);
        } else if (this.d || this.e || this.f) {
            if (this.f) {
                Intrinsics.checkNotNullParameter(j0c, "logger");
                Intrinsics.checkNotNullParameter("10000", "eventGroup");
                Intrinsics.checkNotNullParameter(linkedHashMap, "map");
                Intrinsics.checkNotNullParameter(str, "eventId");
                boolean z = true;
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (entry.getValue() == null) {
                            str2 = "";
                        } else {
                            str2 = (String) entry.getValue();
                        }
                        jSONObject.put((String) entry.getKey(), str2);
                    }
                    glm.v.getClass();
                    glm.b.a(20214).n(jSONObject, "10000", str);
                    j0c.i("Statistics-Helper", "统计数据已通过3.0上报", null, new Object[0]);
                } catch (Exception unused) {
                } catch (Throwable th) {
                    z = true ^ (th instanceof NoClassDefFoundError);
                }
                this.f = z;
            }
            if (!this.f && this.e) {
                this.e = d8l.a(j0c, linkedHashMap, str);
            }
            if (!this.f && !this.e && this.d) {
                this.d = c8l.a(this.c, j0c, linkedHashMap, str);
            }
        }
        h7l h7l = this.g;
        SharedPreferences sharedPreferences = h7l.g;
        if (!(sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putInt = edit.putInt((String) h7l.d.getValue(), h7l.e)) == null)) {
            putInt.apply();
        }
    }
}
