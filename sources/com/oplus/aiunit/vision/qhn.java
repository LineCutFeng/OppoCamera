package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qhn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f8998a;
    public final /* synthetic */ SurfaceView b;

    public /* synthetic */ qhn(float f, SurfaceView surfaceView) {
        this.f8998a = f;
        this.b = surfaceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceView surfaceView = this.b;
        Intrinsics.checkNotNullParameter(surfaceView, "$this_apply");
        float f = this.f8998a;
        if (f > ((float) surfaceView.getWidth()) / ((float) surfaceView.getHeight())) {
            surfaceView.setScaleX((f * ((float) surfaceView.getHeight())) / ((float) surfaceView.getWidth()));
            surfaceView.setScaleY(1.0f);
            return;
        }
        surfaceView.setScaleX(1.0f);
        surfaceView.setScaleY(((((float) 1) / f) * ((float) surfaceView.getWidth())) / ((float) surfaceView.getHeight()));
    }
}
