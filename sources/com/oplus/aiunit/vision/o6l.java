package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j6l;
import com.oplus.aiunit.vision.n6l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: StagingScheduler.kt */
/* loaded from: classes8.dex */
public final class o6l extends Lambda implements Function1<Long, Boolean> {
    final /* synthetic */ n6l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o6l(n6l n6l) {
        super(1);
        this.this$0 = n6l;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
        return invoke(l.longValue());
    }

    public final Boolean invoke(long j) {
        n6l n6l = this.this$0;
        n6l.a aVar = n6l.g;
        if (aVar.b) {
            return Boolean.TRUE;
        }
        if (!aVar.f7464a) {
            return Boolean.FALSE;
        }
        n6l.h.a(j);
        j6l j6l = this.this$0.f;
        synchronized (j6l.c) {
            j6l.c.removeIf(new h6l(m6l.INSTANCE, 0));
        }
        j6l.a.C0267a aVar2 = new j6l.a.C0267a(j);
        synchronized (j6l.c) {
            j6l.c.offer(aVar2);
        }
        j6l.a();
        return Boolean.TRUE;
    }
}
