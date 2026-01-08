package com.oplus.gallery.business.renderer.olive;

import com.oplus.aiunit.vision.c21;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function0<String> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[requestChangeOLivStateWhenPlayerStateChangedIfNeed] autoChangeToCover = ");
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        sb.append(bVar.b().b);
        sb.append(", autoChangeToVideo = ");
        return c21.b(sb, this.this$0.b().c, ". return");
    }
}
