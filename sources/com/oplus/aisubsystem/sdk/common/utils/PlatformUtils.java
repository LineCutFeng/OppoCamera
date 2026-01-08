package com.oplus.aisubsystem.sdk.common.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.oplus.aisubsystem.sdk.common.constant.AiSubSystemConstants;
import com.oplus.aiunit.vision.vp1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/utils/PlatformUtils;", "", "()V", "TAG", "", "isAiSubSystemSupported", "", "context", "Landroid/content/Context;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PlatformUtils {
    public static final PlatformUtils INSTANCE = new PlatformUtils();

    @JvmStatic
    public static final boolean isAiSubSystemSupported(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName("com.oplus.aiunit", "com.oplus.aiunit.core.AIUnitService"), 128);
            Intrinsics.checkNotNullExpressionValue(serviceInfo, "getServiceInfo(...)");
            Bundle bundle = serviceInfo.metaData;
            if (bundle != null) {
                z = bundle.getBoolean(AiSubSystemConstants.BUNDLE_KEY_AISUBSYSTEM_ENABLE, false);
            } else {
                z = false;
            }
            SDKLog.i("PlatformUtils", "isAiSubSystemSupported: supported = " + z);
            return z;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                SDKLog.e("PlatformUtils", "isAiSubSystemSupported exception: " + c);
            }
            return false;
        }
    }
}
