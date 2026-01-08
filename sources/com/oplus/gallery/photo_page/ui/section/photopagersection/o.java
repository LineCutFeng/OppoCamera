package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.view.animation.PathInterpolator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class o extends FunctionReferenceImpl implements Function0<Boolean> {
    public o(Object obj) {
        super(0, obj, PhotoPagerSection.class, "isSwipingPagerInterrupted", "isSwipingPagerInterrupted()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        return Boolean.valueOf(((PhotoPagerSection) this.receiver).n0());
    }
}
