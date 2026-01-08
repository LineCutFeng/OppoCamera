package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: classes5.dex */
public final class wlb implements zwi<BitmapDrawable>, o1b {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f11746a;
    public final zwi<Bitmap> b;

    public wlb(@NonNull Resources resources, @NonNull zwi<Bitmap> zwi) {
        im5.b(resources);
        this.f11746a = resources;
        im5.b(zwi);
        this.b = zwi;
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<BitmapDrawable> a() {
        return BitmapDrawable.class;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final BitmapDrawable get() {
        return new BitmapDrawable(this.f11746a, this.b.get());
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        return this.b.getSize();
    }

    @Override // com.oplus.aiunit.vision.o1b
    public final void initialize() {
        zwi<Bitmap> zwi = this.b;
        if (zwi instanceof o1b) {
            ((o1b) zwi).initialize();
        }
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final void recycle() {
        this.b.recycle();
    }
}
