package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.oplus.gallery.cobox.preview.CoBoxView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimatableValue.kt */
/* loaded from: classes8.dex */
public final class sv0<T> {

    /* renamed from: a  reason: collision with root package name */
    public final vw0<T> f10091a;
    public final Function2<T, T, Long> b;
    public final Interpolator c;

    public sv0(ex3 ex3, CoBoxView.k kVar, PathInterpolator pathInterpolator) {
        Intrinsics.checkNotNullParameter(ex3, "animatableValue");
        Intrinsics.checkNotNullParameter(kVar, "durationCalculator");
        this.f10091a = ex3;
        this.b = kVar;
        this.c = pathInterpolator;
    }
}
