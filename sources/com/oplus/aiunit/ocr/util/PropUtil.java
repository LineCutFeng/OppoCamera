package com.oplus.aiunit.ocr.util;

import android.annotation.SuppressLint;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PropUtil.kt */
/* loaded from: classes7.dex */
public final class PropUtil {
    private static final String ADB_SHELL_DEBUG_MODEL = "debug.com.oplus.aiunit.ocr.debug.model";
    private static final String ADB_SHELL_REQUIRE_TEXT_ALIGNMENT = "debug.com.oplus.aiunit.ocr.value.require_text_alignment";
    private static final String ADB_SHELL_TEST_MODEL = "debug.com.oplus.aiunit.ocr.test.model";
    private static final String ADB_SHELL_TIME_OUT = "debug.com.oplus.aiunit.ocr.value.timeout";
    private static final int DEFAULT_REQUIRE_TEXT_ALIGNMENT = 1;
    private static final long DEFAULT_TIME_OUT = 6;
    public static final PropUtil INSTANCE = new PropUtil();
    private static final String TAG = "PropUtil";

    private PropUtil() {
    }

    @SuppressLint({"PrivateApi"})
    private final String getPropValue(String str, String str2) {
        Object obj;
        String str3 = null;
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class).invoke(null, str, str2);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            obj = Result.m99constructorimpl((String) invoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(obj)) {
            str3 = obj;
        }
        return str3;
    }

    public static /* synthetic */ String getPropValue$default(PropUtil propUtil, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = GalleryOpenProvider.STRING_FALSE;
        }
        return propUtil.getPropValue(str, str2);
    }

    public final int getRequireTextAlignment() {
        int i;
        int i2;
        try {
            Result.Companion companion = Result.Companion;
            String propValue = INSTANCE.getPropValue(ADB_SHELL_REQUIRE_TEXT_ALIGNMENT, "1");
            if (propValue != null) {
                i2 = Integer.parseInt(propValue);
            } else {
                i2 = 1;
            }
            i = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            i = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(i);
        if (r1 != null) {
            AILog.e(TAG, "<getRequireTextAlignment> error: " + r1.getMessage());
        }
        if (Result.m102exceptionOrNullimpl(i) != null) {
            i = 1;
        }
        Number number = (Number) i;
        AILog.d(TAG, "<getRequireTextAlignment> result: " + number.intValue());
        return number.intValue();
    }

    public final long getTimeoutPeriod() {
        long j;
        long j2;
        try {
            Result.Companion companion = Result.Companion;
            String propValue = INSTANCE.getPropValue(ADB_SHELL_TIME_OUT, TrackHelper.VALUE_SOURCE_QQ_1);
            if (propValue != null) {
                j2 = Long.parseLong(propValue);
            } else {
                j2 = 6;
            }
            j = Result.m99constructorimpl(Long.valueOf(j2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            j = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(j);
        if (r2 != null) {
            AILog.e(TAG, "<getTimeoutPeriod> error: " + r2.getMessage());
        }
        if (Result.m102exceptionOrNullimpl(j) != null) {
            j = 6L;
        }
        Number number = (Number) j;
        AILog.d(TAG, "<getTimeoutPeriod> result: " + number.longValue());
        return number.longValue();
    }

    public final boolean isDebug() {
        String propValue$default = getPropValue$default(this, ADB_SHELL_DEBUG_MODEL, null, 2, null);
        AILog.d(TAG, "<isDebug> result: " + propValue$default);
        return Intrinsics.areEqual(GalleryOpenProvider.STRING_TRUE, propValue$default);
    }

    public final boolean isTest() {
        String propValue$default = getPropValue$default(this, ADB_SHELL_TEST_MODEL, null, 2, null);
        AILog.d(TAG, "<isTest> result: " + propValue$default);
        return Intrinsics.areEqual(GalleryOpenProvider.STRING_TRUE, propValue$default);
    }
}
