package com.oplus.gallery.photo_page.widget.seekbar;

import android.graphics.Bitmap;
import android.util.Size;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function1<Float, Bitmap> {
    final /* synthetic */ long $loadingId;
    final /* synthetic */ Size $realSliceSize;
    final /* synthetic */ b $sliceRetriever;
    final /* synthetic */ ThumbnailSeekBarLoader this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(ThumbnailSeekBarLoader thumbnailSeekBarLoader, long j, b bVar, Size size) {
        super(1);
        this.this$0 = thumbnailSeekBarLoader;
        this.$loadingId = j;
        this.$sliceRetriever = bVar;
        this.$realSliceSize = size;
    }

    public final Bitmap invoke(float f) {
        if (this.this$0.f.get() != this.$loadingId) {
            return null;
        }
        return this.$sliceRetriever.a(f, this.$realSliceSize);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Bitmap invoke(Float f) {
        return invoke(f.floatValue());
    }
}
