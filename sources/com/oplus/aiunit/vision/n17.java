package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateModelDownloadDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class n17 implements b3a<l6i> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q17 f7406a;

    public n17(q17 q17) {
        this.f7406a = q17;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        l6i l6i = (l6i) y2a;
        Intrinsics.checkNotNullParameter(l6i, "alert");
        StringBuilder sb = new StringBuilder("[onNegative]: AlertType->");
        int i = l6i.c;
        d3c.a(sb, i, "EliminateModelDownloadDialogInterceptor", null);
        q17 q17 = this.f7406a;
        q17.d();
        z2a z2a = q17.b;
        if (z2a != null) {
            z2a.a(i);
        }
    }
}
