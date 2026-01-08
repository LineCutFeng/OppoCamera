package com.oplus.aiunit.vision;

import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.oplus.vfxsdk.naive.COESurfaceView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COESurfaceView.kt */
/* loaded from: classes4.dex */
public final class cj2 implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COESurfaceView f2812a;

    public cj2(COESurfaceView cOESurfaceView) {
        this.f2812a = cOESurfaceView;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        si2 engine = this.f2812a.getEngine();
        Surface surface = surfaceHolder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        engine.h(surface, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        si2 engine = this.f2812a.getEngine();
        Surface surface = surfaceHolder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        engine.g(surface, surfaceHolder.getSurfaceFrame().width(), surfaceHolder.getSurfaceFrame().height());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        si2 engine = this.f2812a.getEngine();
        surfaceHolder.getSurface();
        engine.getClass();
        Log.d("VFX:COEEngine", "onSurfaceTextureDestroyed");
        engine.e().setSurface(null);
    }
}
