package com.oplus.gallery.plugins.portraitblur.processor;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cj0;
import com.oplus.gallery.plugins.portraitblur.file.ArcSoftFrontConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: FrontPortraitBlurEngine.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H J!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H J\u0011\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\bH J\t\u0010\u0012\u001a\u00020\u0006H J\u0011\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H J\t\u0010\u0016\u001a\u00020\u0010H ¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/plugins/portraitblur/processor/FrontPortraitBlurEngine;", "", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontConfig;", "frontConfig", "Landroid/graphics/Bitmap;", "input", "", "nativeLibPath", "", "init", "handle", "", "blurStrength", "output", "", "processImage", "", "release", "getVersion", "", "logLevel", "setLogLevel", "emptyCall", "<init>", "()V", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class FrontPortraitBlurEngine {
    static {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("portraitblurjni");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            cj0.f("FrontPortraitBlurEngine", "loadLibrary portraitblurjni failed: " + r0, null);
        }
    }

    public final native void emptyCall();

    public final native String getVersion();

    public final native long init(ArcSoftFrontConfig arcSoftFrontConfig, Bitmap bitmap, String str);

    public final native boolean processImage(long j, double d, Bitmap bitmap);

    public final native void release(long j);

    public final native void setLogLevel(int i);
}
