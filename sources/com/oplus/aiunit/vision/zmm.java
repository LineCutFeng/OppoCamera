package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackHorizontalScrollView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class zmm implements COUIDynamicAnimation.OnAnimationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackHorizontalScrollView f13062a;

    public /* synthetic */ zmm(TrackHorizontalScrollView trackHorizontalScrollView) {
        this.f13062a = trackHorizontalScrollView;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = TrackHorizontalScrollView.m;
        TrackHorizontalScrollView trackHorizontalScrollView = this.f13062a;
        trackHorizontalScrollView.getClass();
        trackHorizontalScrollView.i = ScrollMode.SMOOTH;
    }
}
