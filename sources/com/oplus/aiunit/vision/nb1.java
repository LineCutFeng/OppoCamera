package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class nb1 extends Lambda implements Function0<String> {
    final /* synthetic */ long $targetSizeBytes;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nb1(a aVar, long j) {
        super(0);
        this.this$0 = aVar;
        this.$targetSizeBytes = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.this$0.u;
        long j2 = this.$targetSizeBytes;
        StringBuilder a2 = gq.a("[onDrainInputBuffer] current totalAudioFrameRemainSize:", j, ", targetSizeBytes:");
        a2.append(j2);
        return a2.toString();
    }
}
