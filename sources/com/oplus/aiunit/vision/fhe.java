package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.addon.content.OplusFeatureConfigManager;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusFeatureConfigManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class fhe {

    /* renamed from: a  reason: collision with root package name */
    public static String f4138a = "https://static-cn-feedback.heytapmobi.com";
    public static String b = "https://rest-cn-feedback.heytapmobi.com";

    @JvmStatic
    public static final boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "featureR");
        try {
            Result.Companion companion = Result.Companion;
            return OplusFeatureConfigManager.getInstance(context).hasFeature(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return false;
            }
            q8j.f("OplusFeatureConfigManagerWrapper", "hasFeature, featureR is " + str + ", exception: ", c);
            return false;
        }
    }
}
