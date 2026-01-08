package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import com.oplus.util.OplusTypeCastingHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* compiled from: ConfigurationWrapper.kt */
/* loaded from: classes6.dex */
public final class dr4 {
    @JvmStatic
    public static final int a(Configuration configuration) {
        Integer num;
        int i;
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                i = ((OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration)).getOplusExtraConfiguration().mFlipFont;
            } else if (configuration != null) {
                i = cr4.a(configuration);
            } else {
                i = -1;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            q8j.f("ConfigurationWrapper", "getFlipFont, e:", r1);
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @JvmStatic
    public static final int b(Configuration configuration) {
        try {
            Result.Companion companion = Result.Companion;
            if (gbn.f(-1, -1)) {
                return ((OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration)).getOplusExtraConfiguration().mFontVariationSettings;
            }
            return -1;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r4 = Result.m99constructorimpl(ResultKt.createFailure(th));
            Throwable r1 = Result.m102exceptionOrNullimpl(r4);
            if (r1 != null) {
                q8j.f("ConfigurationWrapper", "getFontVariantSetting, e:", r1);
            }
            if (Result.m105isFailureimpl(r4)) {
                r4 = -1;
            }
            return ((Number) r4).intValue();
        }
    }
}
