package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsAnimator.kt */
/* loaded from: classes4.dex */
public final class sk implements wia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zha<?> f9961a;

    public sk(zha<?> zha) {
        this.f9961a = zha;
    }

    @Override // com.oplus.aiunit.vision.wia
    public final Object a(v93 v93, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        zha<?> zha = this.f9961a;
        if (zha instanceof dse) {
            return ((dse) zha).c;
        }
        if (zha instanceof ise) {
            return ((ise) zha).c;
        }
        return new Object();
    }
}
