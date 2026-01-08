package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.jca;
import com.oplus.aiunit.vision.zw0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimateInterpolator.kt */
/* loaded from: classes9.dex */
public final class ma5 implements wx0 {

    /* renamed from: a  reason: collision with root package name */
    public final PathInterpolator f7094a = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);

    @Override // com.oplus.aiunit.vision.wx0
    public final jca a(zw0 zw0) {
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(zw0, "operation");
        if (zw0.b(zw0.i.h) || zw0.b(zw0.a.h) || zw0.b(zw0.h.h) || zw0.b(zw0.m.h)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return jca.b.f5835a;
        }
        if (zw0.b(zw0.h.h)) {
            j = 300;
        } else if (zw0.b(zw0.m.h)) {
            j = 200;
        } else {
            j = 433;
        }
        return new jca.a(j, this.f7094a);
    }
}
