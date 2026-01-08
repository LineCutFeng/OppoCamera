package com.oplus.aiunit.vision;

import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoTransformChannel.kt */
@SourceDebugExtension({"SMAP\nVideoTransformChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTransformChannel.kt\ncom/oplus/gallery/abilities/transform/channel/video/VideoTransformChannel$performStartTransform$11$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
/* loaded from: classes6.dex */
public final class ejn implements y9a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rjn f3717a;

    public ejn(rjn rjn) {
        this.f3717a = rjn;
    }

    @Override // com.oplus.aiunit.vision.y9a
    public final void a() {
        rjn rjn = this.f3717a;
        opm opm = rjn.e;
        if (opm != null) {
            opm.onError(3);
        }
        z9a z9a = rjn.d;
        if (z9a != null) {
            rjn.f(rjn.h, new sjn(z9a));
        }
    }

    @Override // com.oplus.aiunit.vision.y9a
    public final void onComplete() {
        rjn rjn = this.f3717a;
        opm opm = rjn.e;
        if (opm != null) {
            opm.b(false);
        }
        z9a z9a = rjn.d;
        if (z9a != null) {
            rjn.f(rjn.h, new sjn(z9a));
        }
    }

    @Override // com.oplus.aiunit.vision.y9a
    public final void onProgress(int i) {
        opm opm = this.f3717a.e;
        if (opm != null) {
            opm.onProgress(i);
        }
    }
}
