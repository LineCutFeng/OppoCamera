package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddonWrapper.kt */
/* loaded from: classes5.dex */
public final class ru {
    public static boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "targetPackageName");
        try {
            Result.Companion companion = Result.Companion;
            return OplusZoomWindowManager.getInstance().isSupportZoomMode(str, c(), context.getPackageName(), (Bundle) null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            if (vp1.c(th) == null) {
                return false;
            }
            c0c.b("OplusZoomWindowManager", "isSupportZoomMode failed");
            return false;
        }
    }

    public static void b(Context context, Intent intent) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        try {
            Result.Companion companion = Result.Companion;
            Bundle bundle = new Bundle();
            bundle.putInt("extra_window_mode", 100);
            intent.addFlags(268435456);
            obj = Result.m99constructorimpl(Integer.valueOf(OplusZoomWindowManager.getInstance().startZoomWindow(intent, bundle, c(), context.getPackageName())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            c0c.a("OplusZoomWindowManager", "startZoomWindow failed");
            context.startActivity(intent);
        }
    }

    public static int c() {
        Object obj;
        int i = -1;
        try {
            Result.Companion companion = Result.Companion;
            i = z8n.a();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            c0c.b("OplusZoomWindowManager", "UserHandleNative.myUserId ");
        }
        return i;
    }
}
