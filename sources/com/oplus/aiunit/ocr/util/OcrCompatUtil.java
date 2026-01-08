package com.oplus.aiunit.ocr.util;

import android.content.Context;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.utils.AIUtil;
import com.oplus.aiunit.vision.u9n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrCompatUtil.kt */
/* loaded from: classes7.dex */
public final class OcrCompatUtil {
    public static final OcrCompatUtil INSTANCE = new OcrCompatUtil();
    private static final String TAG = "OcrCompatUtil";

    private OcrCompatUtil() {
    }

    @JvmStatic
    public static final boolean isCompatOcrSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isOfflineCompatOcrSupported(context) || (AIUtil.isInternetValidated(context) && isOnlineOcrSupported(context));
    }

    @JvmStatic
    public static final boolean isOcr1Supported(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isOfflineOcr1Supported(context) || (z && isOnlineOcrSupported(context));
    }

    @JvmStatic
    public static final boolean isOfflineCompatOcrSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOfflineOcr2Supported(context) || isOfflineOcr1Supported(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOfflineOcr1Supported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AIUnit.Companion.isDetectSupported$default(AIUnit.Companion, context, "offline_ocr", null, 4, null) || u9n.e(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOfflineOcr2Supported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AIUnit.Companion.isDetectSupported$default(AIUnit.Companion, context, "ocr_ar", null, 4, null);
    }

    @JvmStatic
    public static final boolean isOnlineOcrSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        String b = u9n.b(context);
        if (b == null) {
            return false;
        }
        return Boolean.parseBoolean(u9n.c(context, b, "supportOplusOcr"));
    }

    @JvmStatic
    public static final boolean isOcr1Supported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isOfflineOcr1Supported(context) || (AIUtil.isInternetValidated(context) && isOnlineOcrSupported(context));
    }

    @JvmStatic
    public static final boolean isCompatOcrSupported(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isOfflineCompatOcrSupported(context) || (z && isOnlineOcrSupported(context));
    }
}
