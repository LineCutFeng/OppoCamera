package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPreviewState.kt */
/* loaded from: classes10.dex */
public final class z39 extends Lambda implements Function0<Unit> {
    final /* synthetic */ GifSynthesisDataManager $gifSynthesisManager;
    final /* synthetic */ x39 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z39(GifSynthesisDataManager gifSynthesisDataManager, x39 x39) {
        super(0);
        this.$gifSynthesisManager = gifSynthesisDataManager;
        this.this$0 = x39;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$gifSynthesisManager.b().c0(false, true);
        q8h q8h = this.$gifSynthesisManager.f15272a;
        x39 x39 = this.this$0;
        this.this$0.l(new b29(q8h, x39.f, x39.c));
    }
}
