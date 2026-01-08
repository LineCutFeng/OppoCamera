package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView;

/* compiled from: MeicamVideoThumbnail.java */
/* loaded from: classes11.dex */
public final class orc implements MeicamThumbnailView.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ prc f8183a;

    public orc(prc prc) {
        this.f8183a = prc;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView.e
    public final void a(int i) {
        int i2 = i / 2;
        prc prc = this.f8183a;
        prc.g.setStartPadding(i2);
        prc.g.setEndPadding(i2);
        kg8.e("MeicamVideoThumbnail", "checkVideoOliveThumbnailView width = " + i, null);
    }
}
