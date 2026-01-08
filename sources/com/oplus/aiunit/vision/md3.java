package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.collection.LruCache;

/* compiled from: CloudAlbumCacheUtils.java */
/* loaded from: classes9.dex */
public final class md3 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f7127a = new a();

    /* compiled from: CloudAlbumCacheUtils.java */
    /* loaded from: classes9.dex */
    public class a extends LruCache<Integer, Bitmap> {
        public a() {
            super(52428800);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.collection.LruCache
        public final int sizeOf(@NonNull Integer num, @NonNull Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    }
}
