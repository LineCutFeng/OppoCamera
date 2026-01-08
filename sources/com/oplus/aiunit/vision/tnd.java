package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.core.content.pm.PackageInfoCompat;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OCarUtils.kt */
/* loaded from: classes4.dex */
public final class tnd {
    public static EliminateState a(int i) {
        if (i == 337) {
            return EliminateState.REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON;
        }
        switch (i) {
            case Constant.CODE_EXECUTE_CANCELED:
                return EliminateState.CANCELED;
            case Constant.CODE_EXECUTE_TIMEOUT:
                return EliminateState.TIMEOUT;
            case Constant.CODE_PROCESS_ERROR:
                return EliminateState.ERROR_PROCESS;
            case Constant.CODE_SERVICE_BUSY:
                return EliminateState.ERROR_SERVICE_BUSY;
            case Constant.CODE_NETWORK_UNAVAILABLE:
                return EliminateState.ERROR_NETWORK_UNAVAILABLE;
            case Constant.CODE_LOW_MEMORY_ERROR:
                return EliminateState.ERROR_LOW_MEMORY;
            case Constant.CODE_HIGH_TEMPERATURE_ERROR:
                return EliminateState.ERROR_HIGH_TEMPERATURE;
            case Constant.CODE_OVERLOAD_ERROR:
                return EliminateState.ERROR_OVERLOAD;
            case Constant.CODE_POWER_SAVE_MODEL_ERROR:
                return EliminateState.ERROR_POWER_SAVE_MODEL;
            case 330:
                return EliminateState.ERROR_LOW_POWER;
            case Constant.CODE_REACH_DAY_LIMIT_ERROR:
                return EliminateState.ERROR_REACH_DAY_LIMIT;
            case Constant.CODE_CONTENT_NOT_SUPPORT:
                return EliminateState.ERROR_CONTENT_NOT_SUPPORT;
            default:
                return EliminateState.ERROR_PROCESS;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0070, code lost:
        if (r6 != false) goto L_0x0072;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b(android.content.Context r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.net.Uri r1 = com.oplus.aiunit.vision.rnd.f9549a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.content.ContentResolver r1 = r6.getContentResolver()
            int r1 = com.oplus.aiunit.vision.a51.b.a(r1)
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x002a
            java.lang.Integer r1 = com.oplus.aiunit.vision.rnd.a(r6)
            if (r1 != 0) goto L_0x0020
            goto L_0x002a
        L_0x0020:
            int r1 = r1.intValue()
            r4 = 1001(0x3e9, float:1.403E-42)
            if (r1 != r4) goto L_0x002a
            r1 = r3
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "isInCarCast "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OCarState"
            com.oplus.aiunit.vision.d0c.a(r5, r4)
            if (r1 != 0) goto L_0x0072
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.content.ContentResolver r0 = r6.getContentResolver()
            int r0 = com.oplus.aiunit.vision.a51.b.a(r0)
            if (r0 != r3) goto L_0x005e
            java.lang.Integer r6 = com.oplus.aiunit.vision.rnd.a(r6)
            if (r6 != 0) goto L_0x0054
            goto L_0x005e
        L_0x0054:
            int r6 = r6.intValue()
            r0 = 1003(0x3eb, float:1.406E-42)
            if (r6 != r0) goto L_0x005e
            r6 = r3
            goto L_0x005f
        L_0x005e:
            r6 = r2
        L_0x005f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isInFusionMode "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.d0c.a(r5, r0)
            if (r6 == 0) goto L_0x0073
        L_0x0072:
            r2 = r3
        L_0x0073:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "isCarConnected "
            r6.<init>(r0)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.d0c.a(r5, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tnd.b(android.content.Context):boolean");
    }

    public static boolean c(Context context) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo a2 = i51.a(context, "com.oplus.ocar");
        if (a2 == null) {
            return false;
        }
        long longVersionCode = PackageInfoCompat.getLongVersionCode(a2);
        if (longVersionCode > 13004003) {
            d0c.a("OCarUtils", "ocar version: " + longVersionCode + ", call OCarNavigationControl.isSupport");
            if (!b(context)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                bool = null;
                Bundle call = context.getContentResolver().call(rnd.f9549a, "isSupportNaviHandoff", (String) null, (Bundle) null);
                if (call != null) {
                    bool = Boolean.valueOf(call.getBoolean("supportNaviHandoff"));
                }
            } catch (Throwable th) {
                d0c.b("OCarState", "isSupportNavi error : " + th.getMessage());
                bool = Boolean.FALSE;
            }
            d0c.a("OCarState", "isSupport " + bool);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        d0c.a("OCarUtils", "ocar version: " + longVersionCode + ", call OCarState.isCarConnected");
        return b(context);
    }
}
