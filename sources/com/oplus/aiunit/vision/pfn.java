package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class pfn extends Lambda implements Function0<String> {
    final /* synthetic */ long $outputCacheUs;
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pfn(long j, i iVar) {
        super(0);
        this.$outputCacheUs = j;
        this.this$0 = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$outputCacheUs;
        long j2 = this.this$0.D;
        StringBuilder a2 = gq.a("[onDrainInputBuffer] current outputCacheUs:", j, ", cacheWindowSize:");
        a2.append(j2);
        return a2.toString();
    }
}
