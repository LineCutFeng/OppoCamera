package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class yrh extends Lambda implements Function0<Unit> {
    final /* synthetic */ tii $previewArea;
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ nrh this$0;

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[redrawPreviewIfNeeded] redraw, renderTarget.cachedRenderingBuffer texture isValid=false";
        }
    }

    /* compiled from: PresentationSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[redrawPreviewIfNeeded] redraw, snapshotRenderTarget.renderingBuffer texture isValid=false";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yrh(zri zri, nrh nrh, tii tii) {
        super(0);
        this.$renderTarget = zri;
        this.this$0 = nrh;
        this.$previewArea = tii;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        vyl h;
        asi asi = this.$renderTarget.j;
        boolean z = false;
        if (asi != null) {
            nrh nrh = this.this$0;
            tii tii = this.$previewArea;
            vyl h2 = asi.h();
            if (h2 != null && h2.isValid()) {
                nrh.v.i = asi;
            } else {
                cj.g("PresentationSystem", null, a.INSTANCE);
            }
            zri zri = nrh.v;
            zri.getClass();
            Intrinsics.checkNotNullParameter(tii, "<set-?>");
            zri.g = tii;
        }
        asi asi2 = this.this$0.v.i;
        if (!(asi2 == null || (h = asi2.h()) == null || !h.isValid())) {
            z = true;
        }
        if (z) {
            nrh nrh2 = this.this$0;
            zri zri2 = nrh2.v;
            s34 b2 = nrh2.l().b();
            asi asi3 = zri2.i;
            if (asi3 != null) {
                b2.f(zri2.g);
                b2.g(new k38(zri2.g.m2(), zri2.g.L1()));
                b2.h(new k38((float) asi3.getWidth(), (float) asi3.getHeight()));
                b2.b(true);
            }
            nrh nrh3 = this.this$0;
            zri zri3 = nrh3.v;
            nrh3.l().F0(zri3, new urh(nrh3, zri3));
            return;
        }
        cj.g("PresentationSystem", null, b.INSTANCE);
    }
}
