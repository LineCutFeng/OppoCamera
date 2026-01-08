package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class bqg implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f2470a;

    public bqg(PhotoPlaybackSection photoPlaybackSection) {
        this.f2470a = photoPlaybackSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i4 - i2 > 0) {
            int i9 = PhotoPlaybackSection.B;
            this.f2470a.m0();
            if (view != null) {
                view.removeOnLayoutChangeListener(this);
            }
        }
    }
}
