package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureControl.kt */
/* loaded from: classes4.dex */
public final class ks7 {
    @JvmStatic
    public static final void a(Context context, String str, is7 is7) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "featureType");
        Intrinsics.checkNotNullParameter(is7, Constants.METHOD_CALLBACK);
        try {
            d0c.a("FeatureControl", "travelFeatureAvailable. featureType: ".concat(str));
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("com.oplus.travelengine", "pkgName");
            if (i51.a(context, "com.oplus.travelengine") != null) {
                z = true;
            } else {
                z = false;
            }
            d0c.a("FeatureControl", "app installed: " + z);
            if (!z) {
                is7.featureAvailable(false);
            } else {
                js7.b(context, str, is7);
            }
        } catch (Throwable th) {
            d0c.d("FeatureControl", "travelFeatureAvailable", th);
            is7.featureAvailable(false);
        }
    }
}
