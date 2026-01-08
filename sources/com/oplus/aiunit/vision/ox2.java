package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.ocs.camera.ipusdk.IPUFeatures;

/* compiled from: CameraConfigClient.java */
/* loaded from: classes11.dex */
public final class ox2 {
    public static String a(Context context, String str) {
        try {
            Class.forName("com.oplus.ocs.camera.ipusdk.IPUFeatures").getMethod("getValidConfigData", Context.class, String.class);
            return IPUFeatures.getValidConfigData(context, str);
        } catch (ClassNotFoundException unused) {
            Log.e("CameraConfigClient", "getConfigValue fail, cannot find class IPUFeatures");
            return null;
        } catch (NoSuchMethodException unused2) {
            Log.e("CameraConfigClient", "getConfigValue fail, cannot find method getValidConfigData");
            return null;
        }
    }
}
