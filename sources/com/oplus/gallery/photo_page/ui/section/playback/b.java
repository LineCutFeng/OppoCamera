package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.gallery.foundation.ui.widget.GalleryHorizontalScrollView;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class b extends GalleryHorizontalScrollView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlterPlaybackThumbProgressController f14464a;

    public b(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        this.f14464a = alterPlaybackThumbProgressController;
    }

    @Override // com.oplus.gallery.foundation.ui.widget.GalleryHorizontalScrollView.a
    public final void a(GalleryHorizontalScrollView galleryHorizontalScrollView, int i) {
        Intrinsics.checkNotNullParameter(galleryHorizontalScrollView, "horizontalScrollView");
        AlterPlaybackThumbProgressController alterPlaybackThumbProgressController = this.f14464a;
        alterPlaybackThumbProgressController.j = i;
        if (i == 0) {
            alterPlaybackThumbProgressController.d.c(PhotoPlaybackSection.e.a.f14458a);
            alterPlaybackThumbProgressController.h = false;
        } else if (i == 1) {
            alterPlaybackThumbProgressController.h = true;
            alterPlaybackThumbProgressController.d.c(PhotoPlaybackSection.e.c.f14460a);
        }
    }
}
