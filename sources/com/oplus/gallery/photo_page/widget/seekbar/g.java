package com.oplus.gallery.photo_page.widget.seekbar;

import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBarLoader.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ ThumbnailSeekBarLoader.a $bitmapCache;
    final /* synthetic */ long $loadingId;
    final /* synthetic */ long $timeSpent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j, long j2, ThumbnailSeekBarLoader.a aVar) {
        super(0);
        this.$loadingId = j;
        this.$timeSpent = j2;
        this.$bitmapCache = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doLoadAndDrawSlices] end:   loadingId=" + this.$loadingId + ", timeSpent=" + this.$timeSpent + " ms, bitmapSpec=" + this.$bitmapCache.c.b;
    }
}
