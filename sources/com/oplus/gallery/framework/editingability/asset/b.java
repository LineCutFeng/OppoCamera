package com.oplus.gallery.framework.editingability.asset;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameProvider.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ FrameProvider this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(FrameProvider frameProvider) {
        super(0);
        this.this$0 = frameProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getVideoFrame, no matched decoder found for asset of data source " + this.this$0.b.b;
    }
}
