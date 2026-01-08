package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class tng implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection.b f10435a;
    public final /* synthetic */ int b;

    public /* synthetic */ tng(PhotoPagerSection.b bVar, int i) {
        this.f10435a = bVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoPagerSection.b bVar = this.f10435a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.k.invoke(Integer.valueOf(this.b), bVar.f6394a.getCurrentSlotVisibleRect());
    }
}
