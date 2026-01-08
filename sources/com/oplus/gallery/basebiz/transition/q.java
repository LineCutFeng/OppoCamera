package com.oplus.gallery.basebiz.transition;

import android.graphics.Rect;
import com.oplus.aiunit.vision.flg;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.t1c;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class q implements mia {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mia f13483a;
    public final /* synthetic */ PhotoPageTransitionManager b;

    public q(flg flg, PhotoPageTransitionManager photoPageTransitionManager) {
        this.f13483a = flg;
        this.b = photoPageTransitionManager;
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void a() {
        this.f13483a.a();
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void b() {
        this.f13483a.b();
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void c() {
        PhotoPageTransitionManager photoPageTransitionManager = this.b;
        t1c t1c = photoPageTransitionManager.h;
        if (t1c != null) {
            t1c.run();
        }
        photoPageTransitionManager.f(PhotoPageTransitionManager.TransitionType.AUTO_TRANSITION, PhotoPageTransitionManager.ExitTransitionFromType.TYPE_BACK_KEY, new Rect(photoPageTransitionManager.d.invoke()), null);
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void d() {
        this.f13483a.d();
    }

    @Override // com.oplus.aiunit.vision.mia
    public final void e() {
        this.f13483a.e();
    }
}
