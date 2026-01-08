package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class qqh extends Lambda implements Function1<rch, Unit> {
    final /* synthetic */ kqh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qqh(kqh kqh) {
        super(1);
        this.this$0 = kqh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(rch rch) {
        invoke(rch);
        return Unit.INSTANCE;
    }

    public final void invoke(rch rch) {
        rch value;
        kqh kqh = this.this$0;
        long j = kqh.i;
        if (j >= 0 && (value = kqh.f.getValue()) != null) {
            long j2 = value.e;
            if (j2 > 0) {
                kqh.i = -1;
                if (!(0 <= j && j <= j2)) {
                    kg8.u("PresentationPlaybackViewModel", null, new oqh(j, value), 2);
                } else {
                    kqh.m.b.a(j, null);
                }
            }
        }
    }
}
