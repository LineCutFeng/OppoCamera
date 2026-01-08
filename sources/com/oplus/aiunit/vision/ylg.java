package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class ylg implements paa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPageTransitionManager f12604a;

    public ylg(PhotoPageTransitionManager photoPageTransitionManager) {
        this.f12604a = photoPageTransitionManager;
    }

    @Override // com.oplus.aiunit.vision.paa
    public final void a(boolean z) {
        xlg xlg;
        if (z && (xlg = this.f12604a.g) != null) {
            xlg.run();
        }
    }
}
