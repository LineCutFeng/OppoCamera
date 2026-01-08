package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: VersionUtils.java */
/* loaded from: classes7.dex */
public final class kbn {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f6254a = 0;

    static {
        a();
        a();
    }

    public static boolean a() {
        try {
            if (OplusBuild.getOplusOSVERSION() >= 22) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.d("VersionUtils", "Get OsVersion Exception : " + th.toString());
            return false;
        }
    }
}
