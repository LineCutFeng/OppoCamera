package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.JvmStatic;

/* compiled from: Assert.java */
@Deprecated
/* loaded from: classes4.dex */
public final class a71 {
    public static String a(String str, String str2, String str3) {
        String str4;
        if (str3 == null || str3.length() <= 0) {
            str4 = "";
        } else {
            str4 = str3.concat(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        return str4 + "expected:<" + ((Object) str) + "> but was:<" + ((Object) str2) + ">";
    }

    @JvmStatic
    public static final boolean b(Context context) {
        boolean z;
        if (new wsb(context).b != null) {
            z = true;
        } else {
            z = false;
        }
        boolean l = ShareUtils.l();
        if (ShareUtils.h() || !z || l) {
            return false;
        }
        return true;
    }
}
