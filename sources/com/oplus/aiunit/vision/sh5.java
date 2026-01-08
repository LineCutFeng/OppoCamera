package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.oplus.aiunit.vision.wh5;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeviceInfo.kt */
/* loaded from: classes6.dex */
public final class sh5 implements l8a {
    public static final String h;

    /* renamed from: a  reason: collision with root package name */
    public final Object f9927a = new Object();
    public Function0<String> b;
    public final Context c;
    public final j0c d;
    public volatile String e;
    public final boolean f;
    public final SharedPreferences g;

    static {
        String simpleName = sh5.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "DeviceInfo::class.java.simpleName");
        h = simpleName;
    }

    public sh5(Context context, j0c j0c, String str, boolean z, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        Intrinsics.checkNotNullParameter(str, "adgValid");
        this.c = context;
        this.d = j0c;
        this.e = str;
        this.f = z;
        this.g = sharedPreferences;
    }

    @Override // com.oplus.aiunit.vision.l8a
    public final String a() {
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "Build.MODEL");
        return str;
    }

    @Override // com.oplus.aiunit.vision.l8a
    public final String b() {
        String str = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str, "android.os.Build.BRAND");
        return str;
    }

    @Override // com.oplus.aiunit.vision.l8a
    @SuppressLint({"MissingPermission"})
    public final boolean c() {
        Object systemService;
        try {
            systemService = this.c.getSystemService("connectivity");
        } catch (Exception e) {
            j0c.d(this.d, h, "isConnectNet", e, 8);
        }
        if (systemService != null) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && (activeNetworkInfo.isAvailable() || activeNetworkInfo.isConnected())) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
    }

    @Override // com.oplus.aiunit.vision.l8a
    public final String d() {
        boolean z;
        String valueOf;
        if (this.e.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j0c j0c = this.d;
            String str = h;
            j0c.b(j0c, str, "adgSource is " + this.e, null, 12);
            return String.valueOf(Math.abs(this.e.hashCode()) % 100000);
        }
        synchronized (this.f9927a) {
            String str2 = zce.f12936a;
            String a2 = zce.a(this.g, this.d);
            if (a2 == null) {
                a2 = "";
            }
            j0c.b(this.d, h, "adgSource is ".concat(a2), null, 12);
            valueOf = String.valueOf(Math.abs(a2.hashCode()) % 100000);
        }
        return valueOf;
    }

    @Override // com.oplus.aiunit.vision.l8a
    public final void e(wh5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "tapGlsb");
        this.b = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0062 A[Catch: all -> 0x006e, TRY_ENTER, TryCatch #1 {all -> 0x00b1, blocks: (B:3:0x000a, B:5:0x0012, B:7:0x001a, B:41:0x0084, B:43:0x008c, B:45:0x0094, B:50:0x00a0, B:51:0x00a7, B:53:0x00a9, B:54:0x00b0, B:10:0x0022, B:15:0x002d, B:22:0x003b, B:32:0x0062, B:34:0x0066, B:36:0x0072), top: B:58:0x000a }] */
    @Override // com.oplus.aiunit.vision.l8a
    @android.annotation.SuppressLint({"MissingPermission"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String f() {
        /*
            r9 = this;
            java.lang.String r0 = com.oplus.aiunit.vision.sh5.h
            com.oplus.aiunit.vision.j0c r1 = r9.d
            java.lang.String r2 = "unknown"
            android.content.Context r3 = r9.c
            r4 = 8
            java.lang.String r5 = "connectivity"
            java.lang.Object r5 = r3.getSystemService(r5)     // Catch: all -> 0x00b1
            if (r5 == 0) goto L_0x00a9
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5     // Catch: all -> 0x00b1
            android.net.NetworkInfo r5 = r5.getActiveNetworkInfo()     // Catch: all -> 0x00b1
            if (r5 == 0) goto L_0x00a8
            int r5 = r5.getType()     // Catch: all -> 0x00b1
            r6 = 0
            r7 = 1
            if (r5 != r7) goto L_0x0084
            boolean r3 = r9.f     // Catch: all -> 0x006e
            r5 = 0
            if (r3 != 0) goto L_0x002a
            java.lang.String r3 = ""
            goto L_0x002b
        L_0x002a:
            r3 = r5
        L_0x002b:
            if (r3 == 0) goto L_0x0036
            int r8 = r3.length()     // Catch: all -> 0x006e
            if (r8 != 0) goto L_0x0034
            goto L_0x0036
        L_0x0034:
            r8 = r6
            goto L_0x0037
        L_0x0036:
            r8 = r7
        L_0x0037:
            if (r8 != 0) goto L_0x0062
            if (r3 == 0) goto L_0x0043
            int r9 = r3.length()     // Catch: all -> 0x006e
            if (r9 != 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r7 = r6
        L_0x0043:
            if (r7 == 0) goto L_0x0046
            goto L_0x0083
        L_0x0046:
            java.nio.charset.Charset r9 = kotlin.text.Charsets.UTF_8     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x0058
            byte[] r9 = r3.getBytes(r9)     // Catch: all -> 0x0060
            java.lang.String r0 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: all -> 0x0060
            java.lang.String r5 = android.util.Base64.encodeToString(r9, r6)     // Catch: all -> 0x0060
            goto L_0x0083
        L_0x0058:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: all -> 0x0060
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r9.<init>(r0)     // Catch: all -> 0x0060
            throw r9     // Catch: all -> 0x0060
        L_0x0060:
            r5 = r3
            goto L_0x0083
        L_0x0062:
            kotlin.jvm.functions.Function0<java.lang.String> r9 = r9.b     // Catch: all -> 0x006e
            if (r9 == 0) goto L_0x0070
            java.lang.Object r9 = r9.invoke()     // Catch: all -> 0x006e
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x006e
            goto L_0x0070
        L_0x006e:
            r9 = move-exception
            goto L_0x007c
        L_0x0070:
            if (r5 == 0) goto L_0x0078
            int r9 = r5.length()     // Catch: all -> 0x006e
            if (r9 != 0) goto L_0x0079
        L_0x0078:
            r6 = r7
        L_0x0079:
            if (r6 == 0) goto L_0x0083
            goto L_0x0081
        L_0x007c:
            java.lang.String r3 = "get ssid error"
            com.oplus.aiunit.vision.j0c.b(r1, r0, r3, r9, r4)     // Catch: all -> 0x00b1
        L_0x0081:
            java.lang.String r5 = "wifi"
        L_0x0083:
            return r5
        L_0x0084:
            java.lang.String r9 = "phone"
            java.lang.Object r9 = r3.getSystemService(r9)     // Catch: all -> 0x00b1
            if (r9 == 0) goto L_0x00a0
            android.telephony.TelephonyManager r9 = (android.telephony.TelephonyManager) r9     // Catch: all -> 0x00b1
            java.lang.String r9 = r9.getSimOperatorName()     // Catch: all -> 0x00b1
            if (r9 == 0) goto L_0x009a
            int r3 = r9.length()     // Catch: all -> 0x00b1
            if (r3 != 0) goto L_0x009b
        L_0x009a:
            r6 = r7
        L_0x009b:
            if (r6 == 0) goto L_0x009f
            java.lang.String r9 = "mobile"
        L_0x009f:
            return r9
        L_0x00a0:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: all -> 0x00b1
            java.lang.String r3 = "null cannot be cast to non-null type android.telephony.TelephonyManager"
            r9.<init>(r3)     // Catch: all -> 0x00b1
            throw r9     // Catch: all -> 0x00b1
        L_0x00a8:
            return r2
        L_0x00a9:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: all -> 0x00b1
            java.lang.String r3 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            r9.<init>(r3)     // Catch: all -> 0x00b1
            throw r9     // Catch: all -> 0x00b1
        L_0x00b1:
            r9 = move-exception
            java.lang.String r3 = "getCarrierName--Exception"
            com.oplus.aiunit.vision.j0c.d(r1, r0, r3, r9, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sh5.f():java.lang.String");
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public final String g() {
        Object obj;
        Context context = this.c;
        NetworkInfo networkInfo = null;
        if (context != null) {
            obj = context.getSystemService("connectivity");
        } else {
            obj = null;
        }
        if (obj != null) {
            networkInfo = ((ConnectivityManager) obj).getActiveNetworkInfo();
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return "UNKNOWN";
        }
        int type = networkInfo.getType();
        if (type == 0) {
            switch (networkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    break;
                case 13:
                case 18:
                    return EventRuleEntity.ACCEPT_NET_4G;
                case 19:
                default:
                    String subtypeName = networkInfo.getSubtypeName();
                    if (!Intrinsics.areEqual(subtypeName, "TD-SCDMA") && !Intrinsics.areEqual(subtypeName, "WCDMA") && !Intrinsics.areEqual(subtypeName, "CDMA2000")) {
                        return "UNKNOWN";
                    }
                    break;
                case 20:
                    return EventRuleEntity.ACCEPT_NET_5G;
            }
            return "3G";
        } else if (type != 1) {
            return "UNKNOWN";
        } else {
            return EventRuleEntity.ACCEPT_NET_WIFI;
        }
    }
}
