package com.oplus.gallery.cobox.codec.frameprovider.impl;

import com.oplus.gallery.cobox.codec.frameprovider.impl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function0<String> {
    final /* synthetic */ i.a $it;
    final /* synthetic */ i this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar, i.a aVar) {
        super(0);
        this.this$0 = iVar;
        this.$it = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int size = this.this$0.y.size();
        long timestamp = this.$it.f13771a.getTimestamp();
        return "[handleImageAvailable], pendingImages size:" + size + ", pts:" + timestamp;
    }
}
