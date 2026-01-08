package com.oplus.gallery.photo_page.ui.section.photopagersection;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class l extends Lambda implements Function1<a0, Boolean> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    public final Boolean invoke(a0 a0Var) {
        boolean z;
        Intrinsics.checkNotNullParameter(a0Var, "slideEvent");
        PhotoPagerSection photoPagerSection = this.this$0;
        synchronized (photoPagerSection.m) {
            Iterator it = photoPagerSection.m.iterator();
            z = false;
            while (it.hasNext()) {
                z |= ((Boolean) ((Function1) it.next()).invoke(a0Var)).booleanValue();
            }
        }
        return Boolean.valueOf(z);
    }
}
