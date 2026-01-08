package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class cnm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackLayout f2915a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ cnm(TrackLayout trackLayout, boolean z) {
        this.f2915a = trackLayout;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrackLayout trackLayout = this.f2915a;
        if (trackLayout.l != null) {
            trackLayout.k.setTranslationZ(-1.0f);
            trackLayout.k.setSelected(this.b);
        }
    }
}
