package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockCacheService.kt */
/* loaded from: classes8.dex */
public final class k62 extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $blockKey;
    final /* synthetic */ Bitmap $oldValue;
    final /* synthetic */ l62 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k62(l62 l62, int i, Bitmap bitmap) {
        super(0);
        this.this$0 = l62;
        this.$blockKey = i;
        this.$oldValue = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        l62 l62 = this.this$0;
        r4a r4a = l62.q;
        if (r4a != null) {
            r4a.d(l62.h().getBlock(this.$blockKey), this.$oldValue);
        }
    }
}
