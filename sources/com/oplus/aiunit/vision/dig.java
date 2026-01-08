package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
/* loaded from: classes7.dex */
public final class dig extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $canPlay;
    final /* synthetic */ aig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dig(aig aig, boolean z) {
        super(0);
        this.this$0 = aig;
        this.$canPlay = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyWindowFocusChanged]: shouldPlay=" + this.this$0.e + " canPlay=" + this.$canPlay;
    }
}
