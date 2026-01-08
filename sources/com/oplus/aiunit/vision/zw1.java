package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zw1 implements ecb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ax1 f13162a;

    public /* synthetic */ zw1(ax1 ax1) {
        this.f13162a = ax1;
    }

    @Override // com.oplus.aiunit.vision.ecb
    public final Object e(fcb fcb) {
        ax1 ax1 = this.f13162a;
        Intrinsics.checkNotNullParameter(ax1, "this$0");
        Intrinsics.checkNotNullParameter(fcb, "it");
        Bitmap g = ax1.g();
        if (g == null || !(!g.isRecycled())) {
            g = null;
        }
        ax1.f = g;
        return ax1.f(g);
    }
}
