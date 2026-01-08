package com.oplus.gallery.cobox.codec.frameprovider.impl;

import com.oplus.aiunit.vision.aw;
import com.oplus.gallery.cobox.codec.frameprovider.impl.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class m extends Lambda implements Function0<String> {
    final /* synthetic */ g.b $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(g.b bVar) {
        super(0);
        this.$it = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return aw.a("[onDrainOutputBuffer] releaseOutputBufferSilently, pts:", this.$it.c.presentationTimeUs);
    }
}
