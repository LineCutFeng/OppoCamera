package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationPropertiesProvider.kt */
/* loaded from: classes10.dex */
public final class dy0 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile oz9 f3471a;

    public static cy0 a(Size size, Size size2) {
        m67 m67 = new m67();
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(size2, "displaySize");
        Intrinsics.checkNotNullParameter(m67, "animationControl");
        return new cy0(size, size2, m67);
    }
}
