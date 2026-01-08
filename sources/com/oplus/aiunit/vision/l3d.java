package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a3a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class l3d implements d3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m3d f6602a;

    public l3d(m3d m3d) {
        this.f6602a = m3d;
    }

    @Override // com.oplus.aiunit.vision.d3a
    public final void a(y2a y2a) {
        Intrinsics.checkNotNullParameter((ai5) y2a, "alert");
        m3d m3d = this.f6602a;
        a3a.a<D> aVar = m3d.f10877a;
        if (aVar != 0) {
            aVar.a(m3d.b, m3d.d);
        }
    }
}
