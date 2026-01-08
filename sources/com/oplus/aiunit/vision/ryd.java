package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class ryd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ryd(zxd zxd, qlc qlc) {
        super(0);
        this.this$0 = zxd;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(zxd.g(this.this$0) && ((Boolean) this.this$0.j.getValue()).booleanValue() && vlc.q(this.$mediaItem));
    }
}
