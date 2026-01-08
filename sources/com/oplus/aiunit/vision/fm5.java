package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.OplusosDisplayManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.wrapper.hardware.display.WifiDisplayStatus;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisplayManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class fm5 {
    @JvmStatic
    @TargetApi(30)
    public static final Integer a(Context context) {
        Object obj;
        Integer num;
        DisplayManager displayManager;
        WifiDisplayStatus wifiDisplayStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 11)) {
                Object systemService = context.getSystemService(IndexProtocol.CONFIG_DISPLAY);
                if (systemService instanceof DisplayManager) {
                    displayManager = (DisplayManager) systemService;
                } else {
                    displayManager = null;
                }
                if (displayManager == null || (wifiDisplayStatus = new com.oplus.wrapper.hardware.display.DisplayManager(displayManager).getWifiDisplayStatus()) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(wifiDisplayStatus.getActiveDisplayState());
                }
            } else {
                num = Integer.valueOf(em5.a());
            }
            obj = Result.m99constructorimpl(num);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("DisplayManagerWrapper", "getActiveDisplayStatus, e:", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            num2 = obj;
        }
        return num2;
    }

    @JvmStatic
    public static final void b(float f) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.e()) {
                new OplusosDisplayManager().setTemporaryAutoBrightnessAdjustment(f);
            } else if (gbn.f(-1, -1)) {
                dm5.b(f);
            } else {
                em5.b(f);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("DisplayManagerWrapper", "setTemporaryAutoBrightnessAdjustment, e:", r2);
        }
    }
}
