package com.oplus.gallery.cobox.codec.frameprovider.impl;

import com.oplus.gallery.cobox.codec.frameprovider.impl.AbsFrameProviderCtrl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        AbsFrameProviderCtrl.State state = this.this$0.r;
        return "[onFocusChanged] audio frame provider is not started, state: " + state;
    }
}
