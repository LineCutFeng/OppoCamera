package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class ogk implements o8i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedAlbumTimelineFragment f8044a;

    public ogk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        this.f8044a = sharedAlbumTimelineFragment;
    }

    @Override // com.oplus.aiunit.vision.o8i
    public final void a() {
        kg8.e("SharedAlbumTimelineFragment", "startLoadingMore", null);
        int i = SharedAlbumTimelineFragment.y1;
        this.f8044a.Q4().P();
    }

    @Override // com.oplus.aiunit.vision.o8i
    public final void b() {
        kg8.e("SharedAlbumTimelineFragment", "startRefresh", null);
        int i = SharedAlbumTimelineFragment.y1;
        this.f8044a.Q4().S();
    }
}
