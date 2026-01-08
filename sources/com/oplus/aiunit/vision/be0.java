package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCoverBinding.kt */
/* loaded from: classes8.dex */
public final class be0 extends Lambda implements Function0<Context> {
    final /* synthetic */ de0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public be0(de0 de0) {
        super(0);
        this.this$0 = de0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Context invoke() {
        return this.this$0.b.getContext();
    }
}
