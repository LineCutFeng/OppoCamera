package com.oplus.gallery.photo_page.widget.seekbar;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function2<Integer, Bitmap, ThumbnailSeekBarLoader.g> {
    final /* synthetic */ ThumbnailSeekBarLoader.a $bitmapCache;
    final /* synthetic */ long $loadingId;

    /* compiled from: ThumbnailSeekBarLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ ThumbnailSeekBarLoader.a $bitmapCache;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, ThumbnailSeekBarLoader.a aVar) {
            super(0);
            this.$bitmap = bitmap;
            this.$bitmapCache = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doLoadAndDrawSlices] currentHashCode=" + this.$bitmap.hashCode() + ", cacheHashCode=" + this.$bitmapCache.f14671a.hashCode();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j, ThumbnailSeekBarLoader.a aVar) {
        super(2);
        this.$loadingId = j;
        this.$bitmapCache = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ ThumbnailSeekBarLoader.g invoke(Integer num, Bitmap bitmap) {
        return invoke(num.intValue(), bitmap);
    }

    public final ThumbnailSeekBarLoader.g invoke(int i, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        long j = this.$loadingId;
        ThumbnailSeekBarLoader.a aVar = this.$bitmapCache;
        if (bi8.i0() || bi8.h0()) {
            kg8.s("ThumbnailSeekBarLoader", 3, null, new a(bitmap, aVar), 4);
        }
        return new ThumbnailSeekBarLoader.g(j, i, bitmap, aVar);
    }
}
