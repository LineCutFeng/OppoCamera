package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: OplusVersionUtils.java */
/* loaded from: classes11.dex */
public final class kie {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f6334a = a();

    public static boolean a() {
        try {
            if (OplusBuild.getOplusOSVERSION() >= ((Integer) Class.forName("com.oplus.os.OplusBuild").getField("OplusOS_11_3").get(null)).intValue()) {
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.w("OplusVersionUtils", "isOsVersion_11_3: " + e.toString());
            return false;
        }
    }
}
