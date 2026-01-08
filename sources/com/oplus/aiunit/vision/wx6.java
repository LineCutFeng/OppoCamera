package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import com.oplus.view.OplusEdrUtils;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdrUtilsWrapper.kt */
/* loaded from: classes6.dex */
public final class wx6 {
    public static final SurfaceControl a(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 18)) {
                return OplusEdrUtils.getBlastSurfaceControl(surfaceView);
            }
            q8j.f("EdrUtilsWrapper", "getBlastSurfaceControl failed, apiVersion should be greater 27.18", null);
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                q8j.f("EdrUtilsWrapper", "getBlastSurfaceControl failed with exception " + c.getMessage(), null);
            }
            return null;
        }
    }

    public static final SurfaceControl b(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof SurfaceView) {
            return a((SurfaceView) view);
        }
        return c(view);
    }

    public static final SurfaceControl c(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 18)) {
                return OplusEdrUtils.getSurfaceControl(view);
            }
            q8j.f("EdrUtilsWrapper", "getSurfaceControl failed, apiVersion should be greater 27.18", null);
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                q8j.f("EdrUtilsWrapper", "getSurfaceControl failed with exception " + c.getMessage(), null);
            }
            return null;
        }
    }
}
