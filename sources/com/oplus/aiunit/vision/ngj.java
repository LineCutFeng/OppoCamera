package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.view.OplusWindowManager;
import android.view.SurfaceControl;
import com.oplus.app.OplusScreenShotOptions;
import com.oplus.app.OplusScreenShotResult;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenShotWrapper.kt */
/* loaded from: classes6.dex */
public final class ngj {

    /* renamed from: a  reason: collision with root package name */
    public static final ngj f7591a = new ngj();

    public static mgj a(SurfaceControl surfaceControl, Rect rect) {
        Object obj;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(rect, "cropRect");
        Lazy lazy = gbn.f4514a;
        mgj mgj = null;
        if (!gbn.b()) {
            q8j.e("ScreenShotWrapper", "[getScreenShot] this api is only supported from Android T, so return null");
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            OplusWindowManager oplusWindowManager = new OplusWindowManager();
            OplusScreenShotOptions oplusScreenShotOptions = new OplusScreenShotOptions();
            oplusScreenShotOptions.mLayer = surfaceControl;
            oplusScreenShotOptions.mFullDisplay = false;
            oplusScreenShotOptions.mSourceCrop = rect;
            OplusScreenShotResult screenshot = oplusWindowManager.getScreenshot(oplusScreenShotOptions);
            HardwareBuffer hardwareBuffer = screenshot.mHardwareBuffer;
            Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "mHardwareBuffer");
            obj = Result.m99constructorimpl(new mgj(hardwareBuffer, ColorSpace.getFromDataSpace(screenshot.mColorSpaceNamed)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            q8j.f("ScreenShotWrapper", "[getScreenShot] error", r5);
        }
        if (!Result.m105isFailureimpl(obj)) {
            mgj = obj;
        }
        return mgj;
    }
}
