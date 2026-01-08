package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class uhf implements d.AbstractC0976d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f10815a;

    public uhf(PhotoContainerSection photoContainerSection) {
        this.f10815a = photoContainerSection;
    }

    @Override // com.oplus.gallery.photopager.d.AbstractC0976d
    public final void r(int i, Object obj, d.c cVar, d.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "oldRenderingStatus");
        Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
        this.f10815a.Q0(false);
    }
}
