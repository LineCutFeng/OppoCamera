package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.b;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class hqd extends Lambda implements Function0<Unit> {
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hqd(b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        b.e eVar;
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        if (bVar.c() == b.f.OPERATION && (eVar = bVar.f13542a) != null) {
            eVar.b(bVar);
        }
    }
}
