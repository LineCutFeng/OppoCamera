package com.oplus.ocs.camera.ipuapi;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.vision.a10;
import com.oplus.aiunit.vision.jj1;
import com.oplus.aiunit.vision.kc8;
import com.oplus.aiunit.vision.kyn;
import com.oplus.aiunit.vision.lyn;
import com.oplus.aiunit.vision.xz7;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipusdk.IPUFeatures;

/* loaded from: classes11.dex */
public final class IPUClient {

    /* loaded from: classes11.dex */
    public enum IPUFeature {
        BACK_BLUR,
        FRONT_BLUR,
        WATERMARK,
        FILTER,
        AI_MASTER_WATERMARK,
        FACE_BEAUTY,
        AI_DEHAZE
    }

    public static a a(Context context, Class cls) {
        if (cls == jj1.class && b(context, IPUFeature.BACK_BLUR)) {
            return new jj1(context);
        }
        if (cls == kc8.class && b(context, IPUFeature.FRONT_BLUR)) {
            return new kc8(context);
        }
        if (cls == kyn.class && b(context, IPUFeature.WATERMARK)) {
            return new kyn(context);
        }
        if (cls == xz7.class && b(context, IPUFeature.FILTER)) {
            return new xz7(context);
        }
        if (cls == com.oplus.ocs.camera.ipuapi.process.face.a.class && b(context, IPUFeature.FACE_BEAUTY)) {
            return new com.oplus.ocs.camera.ipuapi.process.face.a(context);
        }
        if (cls == lyn.class && b(context, IPUFeature.AI_MASTER_WATERMARK)) {
            return new lyn(context);
        }
        if (cls == a10.class && b(context, IPUFeature.AI_DEHAZE)) {
            return new a10(context);
        }
        throw new RuntimeException("feature not support, tClass: " + cls + ", call isFeatureSupport() before createFeature to check.");
    }

    public static boolean b(Context context, IPUFeature iPUFeature) {
        try {
            if (iPUFeature.name().equals(IPUFeature.AI_MASTER_WATERMARK.name())) {
                return true;
            }
            Class.forName("com.oplus.ocs.camera.ipusdk.IPUFeatures");
            return IPUFeatures.isFeatureSupport(context, iPUFeature.name());
        } catch (ClassNotFoundException unused) {
            Log.e("IPUClientApi", "isFeatureSupport, feature not support, feature:" + iPUFeature);
            return false;
        }
    }
}
