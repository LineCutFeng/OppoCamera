package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageDetailsMenuViewModel.kt */
/* loaded from: classes8.dex */
public final class i84 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f5381a;
    public final MutableStateFlow<Integer> b = StateFlowKt.MutableStateFlow(0);

    public i84(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f5381a = collageViewModel;
    }
}
