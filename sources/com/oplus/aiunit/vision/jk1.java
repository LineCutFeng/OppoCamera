package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BalanceUploadTask.kt */
/* loaded from: classes11.dex */
public final class jk1 extends Lambda implements Function2<Long, Integer, Unit> {
    final /* synthetic */ kk1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jk1(kk1 kk1) {
        super(2);
        this.this$0 = kk1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
        invoke(l.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, int i) {
        glm.b bVar = glm.v;
        long j2 = this.this$0.c;
        bVar.getClass();
        tlm f = glm.b.a(j2).f();
        f.b = j;
        l8k.c(f.c).d(f.b, "balance_last_upload_time");
    }
}
