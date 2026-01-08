package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: BitmapResource.java */
/* loaded from: classes5.dex */
public final class h52 implements zwi<Bitmap>, o1b {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f4920a;
    public final u42 b;

    public h52(@NonNull Bitmap bitmap, @NonNull u42 u42) {
        if (bitmap != null) {
            this.f4920a = bitmap;
            if (u42 != null) {
                this.b = u42;
                return;
            }
            throw new NullPointerException("BitmapPool must not be null");
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @Nullable
    public static h52 b(@Nullable Bitmap bitmap, @NonNull u42 u42) {
        if (bitmap == null) {
            return null;
        }
        return new h52(bitmap, u42);
    }

    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<Bitmap> a() {
        return Bitmap.class;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Bitmap get() {
        return this.f4920a;
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        return l9n.c(this.f4920a);
    }

    @Override // com.oplus.aiunit.vision.o1b
    public final void initialize() {
        this.f4920a.prepareToDraw();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final void recycle() {
        this.b.a(this.f4920a);
    }
}
