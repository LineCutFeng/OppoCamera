package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.codec.frameprovider.impl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class pb1 extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pb1(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return zxh.a("[onDrainOutputBuffer] first audio frame decoded for ", this.this$0.e.f5416a);
    }
}
