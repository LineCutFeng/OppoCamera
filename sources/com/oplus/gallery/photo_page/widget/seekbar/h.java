package com.oplus.gallery.photo_page.widget.seekbar;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function1<Integer, Float> {
    final /* synthetic */ int $sliceCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i) {
        super(1);
        this.$sliceCount = i;
    }

    public final Float invoke(int i) {
        return Float.valueOf(((float) i) / ((float) this.$sliceCount));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Float invoke(Integer num) {
        return invoke(num.intValue());
    }
}
