package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorVideoBrightenManager.kt */
/* loaded from: classes11.dex */
public final class pw6 {

    /* renamed from: a  reason: collision with root package name */
    public final SurfaceView f8718a;
    public nw6 b;

    public pw6(SurfaceView surfaceView, int i) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.f8718a = surfaceView;
        nw6 nw6 = new nw6(surfaceView, i);
        this.b = nw6;
        nw6.b();
    }
}
