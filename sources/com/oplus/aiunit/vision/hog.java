package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.internal.PropertyReference0Impl;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class hog extends PropertyReference0Impl {
    public hog(Object obj) {
        super(obj, PhotoPager.class, "currentSelection", "getCurrentSelection()I", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
    public Object get() {
        return Integer.valueOf(((PhotoPager) this.receiver).getCurrentSelection());
    }
}
