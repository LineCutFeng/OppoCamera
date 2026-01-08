package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackHorizontalScrollView;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pl2 implements COUIDynamicAnimation.OnAnimationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8548a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ pl2(ViewGroup viewGroup, int i) {
        this.f8548a = i;
        this.b = viewGroup;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.f8548a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                ((COUISegmentButtonLayout) viewGroup).lambda$ensureSpringAnimation$2(cOUIDynamicAnimation, f, f2);
                return;
            default:
                TrackHorizontalScrollView trackHorizontalScrollView = (TrackHorizontalScrollView) viewGroup;
                int i2 = TrackHorizontalScrollView.m;
                trackHorizontalScrollView.getClass();
                trackHorizontalScrollView.i = ScrollMode.SMOOTH;
                return;
        }
    }
}
