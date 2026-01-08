package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class f2d implements b3a<l6i> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i2d f3939a;

    public f2d(i2d i2d) {
        this.f3939a = i2d;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        l6i l6i = (l6i) y2a;
        Intrinsics.checkNotNullParameter(l6i, "alert");
        StringBuilder sb = new StringBuilder("[onNegative]: AlertType->");
        int i = l6i.c;
        d3c.a(sb, i, "AiFilterDialogHelper", null);
        i2d i2d = this.f3939a;
        i2d.d();
        z2a z2a = i2d.b;
        if (z2a != null) {
            z2a.a(i);
        }
    }
}
