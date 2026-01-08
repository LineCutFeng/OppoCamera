package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class pgk implements TimelineView.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedAlbumTimelineFragment f8500a;

    public pgk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        this.f8500a = sharedAlbumTimelineFragment;
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
    public final void b(int i) {
        int i2 = SharedAlbumTimelineFragment.y1;
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.f8500a;
        int F = sharedAlbumTimelineFragment.P3().F();
        kg8.e("SharedAlbumTimelineFragment", cfi.a("onListScrolled scrollLimitExtend = ", F, " ,scrollPosition = ", i), null);
        if (F == 0 && sharedAlbumTimelineFragment.Q4().N() && !sharedAlbumTimelineFragment.P3().w()) {
            sharedAlbumTimelineFragment.Q4().P();
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.f
    public final void c(int i, int i2) {
    }
}
