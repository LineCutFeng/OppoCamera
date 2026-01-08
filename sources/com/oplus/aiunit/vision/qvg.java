package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qvg implements b.AbstractC0835b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vvg.h f9186a;
    public final /* synthetic */ d b;

    public /* synthetic */ qvg(d dVar, vvg.h hVar) {
        this.f9186a = hVar;
        this.b = dVar;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.AbstractC0835b
    public final void a(kxg kxg) {
        String str;
        PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) kxg;
        vvg.h hVar = this.f9186a;
        Intrinsics.checkNotNullParameter(hVar, "$slotViewData");
        d dVar = this.b;
        Intrinsics.checkNotNullParameter(dVar, "$this_setupPhotoPlaybackOverlay");
        Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "photoPlaybackOverlay");
        hVar.h = photoPlaybackOverlay;
        int i = dVar.b;
        if (i != photoPlaybackOverlay.q) {
            photoPlaybackOverlay.q = i;
        }
        PhotoItemViewData photoItemViewData = hVar.b;
        if (photoItemViewData != null) {
            str = photoItemViewData.c;
        } else {
            str = null;
        }
        photoPlaybackOverlay.r = str;
        dVar.c(photoPlaybackOverlay);
    }
}
