package com.oplus.aiunit.vision;

import android.view.DragEvent;
import android.view.SurfaceControl;
import androidx.core.app.NotificationCompat;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DragEventWrapper.kt */
/* loaded from: classes6.dex */
public final class xu5 {
    @JvmStatic
    public static final SurfaceControl a(DragEvent dragEvent) {
        Object obj;
        SurfaceControl surfaceControl;
        Intrinsics.checkNotNullParameter(dragEvent, NotificationCompat.CATEGORY_EVENT);
        SurfaceControl surfaceControl2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 20)) {
                surfaceControl = new com.oplus.wrapper.view.DragEvent(dragEvent).getDragSurface();
            } else {
                q8j.f("DragEventWrapper", "<getDragSurface>, this api version can not use O-SDK, return null!", null);
                surfaceControl = null;
            }
            obj = Result.m99constructorimpl(surfaceControl);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("DragEventWrapper", "<getDragSurface>, e:", r2);
        }
        if (!Result.m105isFailureimpl(obj)) {
            surfaceControl2 = obj;
        }
        return surfaceControl2;
    }
}
