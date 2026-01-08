package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackHorizontalScrollView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ymm implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackHorizontalScrollView f12618a;

    public /* synthetic */ ymm(TrackHorizontalScrollView trackHorizontalScrollView) {
        this.f12618a = trackHorizontalScrollView;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        TrackHorizontalScrollView.a(this.f12618a, z, f, f2);
    }
}
