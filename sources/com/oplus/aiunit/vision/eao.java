package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PresentationSwitchProcessor.kt */
/* loaded from: classes8.dex */
public final class eao {
    public Interpolator b;
    public rna c;

    /* renamed from: a  reason: collision with root package name */
    public boolean f3607a = true;
    public final ArrayList d = new ArrayList();

    public final void a(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = this.d;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public final String toString() {
        return "ZoomConfig(isFollowFingers=" + this.f3607a + ", zoomTypeList=" + this.d + ')';
    }
}
