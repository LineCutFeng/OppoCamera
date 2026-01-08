package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import com.oplus.travelengine.control.checker.EngineFeatureChecker;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureCheckManager.kt */
/* loaded from: classes4.dex */
public final class js7 {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedHashMap f6021a = new LinkedHashMap();

    public static void a(String str, EngineFeatureChecker engineFeatureChecker) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(engineFeatureChecker, "checker");
        f6021a.put(str, engineFeatureChecker);
    }

    public static void b(Context context, String str, is7 is7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "featureType");
        Intrinsics.checkNotNullParameter(is7, Constants.METHOD_CALLBACK);
        qnd qnd = qnd.j;
        and and = and.k;
        int i = v5b.j;
        EngineFeatureChecker engineFeatureChecker = (EngineFeatureChecker) f6021a.get(str);
        if (engineFeatureChecker == null || !engineFeatureChecker.b(context)) {
            d0c.a("FeatureCheckManager", "this feature:" + str + " config not found or preCheck not passed!");
            is7.featureAvailable(false);
            return;
        }
        engineFeatureChecker.c(context, is7);
    }
}
