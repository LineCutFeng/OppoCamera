package com.oplus.gallery.photo_page.widget.seekbar;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ ThumbnailSeekBarLoader this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(ThumbnailSeekBarLoader thumbnailSeekBarLoader) {
        super(1);
        this.this$0 = thumbnailSeekBarLoader;
    }

    public final Float invoke(float f) {
        return Float.valueOf(RangesKt.coerceIn(this.this$0.f14670a.getInterpolation(f), 0.0f, 1.0f));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Float f) {
        return invoke(f.floatValue());
    }
}
