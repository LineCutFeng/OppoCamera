package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelectorTab;

/* compiled from: PipSelectorTab.java */
/* loaded from: classes11.dex */
public final class rah implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PipSelectorTab f9350a;

    public rah(PipSelectorTab pipSelectorTab) {
        this.f9350a = pipSelectorTab;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PipSelectorTab pipSelectorTab = this.f9350a;
        if (pipSelectorTab.b.getWidth() > pipSelectorTab.getWidth()) {
            ViewGroup.LayoutParams layoutParams = pipSelectorTab.b.getLayoutParams();
            layoutParams.width = pipSelectorTab.getWidth();
            pipSelectorTab.b.setLayoutParams(layoutParams);
        }
    }
}
