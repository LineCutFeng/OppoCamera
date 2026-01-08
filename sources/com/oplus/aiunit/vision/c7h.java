package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;

/* compiled from: PickedYearPresentation.kt */
/* loaded from: classes10.dex */
public final class c7h implements TimelineView.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z6h f2671a;

    public c7h(z6h z6h) {
        this.f2671a = z6h;
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
    public final void c(int i, int i2) {
        z6h z6h = this.f2671a;
        k3c.a(be8.a("onScrollStateChanged. newState=", i, " isForeground:"), z6h.h, z6h.R, null);
        if (z6h.h) {
            boolean z = true;
            if (z6h.i.b != 1) {
                z = false;
            }
            if (z && i == 0) {
                z6h.d0(-1);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
    public final void b(int i) {
    }
}
