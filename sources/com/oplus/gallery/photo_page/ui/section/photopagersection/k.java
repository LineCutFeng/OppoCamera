package com.oplus.gallery.photo_page.ui.section.photopagersection;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class k extends Lambda implements Function1<z, Boolean> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    public final Boolean invoke(z zVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(zVar, "slideEvent");
        PhotoPagerSection photoPagerSection = this.this$0;
        synchronized (photoPagerSection.l) {
            Iterator it = photoPagerSection.l.iterator();
            z = false;
            while (it.hasNext()) {
                z |= ((Boolean) ((Function1) it.next()).invoke(zVar)).booleanValue();
            }
        }
        return Boolean.valueOf(z);
    }
}
