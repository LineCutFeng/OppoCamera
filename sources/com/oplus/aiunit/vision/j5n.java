package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: UnitBitmapDecoder.java */
/* loaded from: classes5.dex */
public final class j5n implements hxi<Bitmap, Bitmap> {
    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<Bitmap> a(@NonNull Bitmap bitmap, int i, int i2, @NonNull uie uie) {
        return new a(bitmap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final /* bridge */ /* synthetic */ boolean b(@NonNull Bitmap bitmap, @NonNull uie uie) {
        return true;
    }

    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: classes5.dex */
    public static final class a implements zwi<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f5762a;

        public a(@NonNull Bitmap bitmap) {
            this.f5762a = bitmap;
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
            return this.f5762a;
        }

        @Override // com.oplus.aiunit.vision.zwi
        public final int getSize() {
            return l9n.c(this.f5762a);
        }

        @Override // com.oplus.aiunit.vision.zwi
        public final void recycle() {
        }
    }
}
