package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Work.kt */
/* loaded from: classes8.dex */
public final class q5o extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ s5o<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q5o(s5o<Object> s5o) {
        super(1);
        this.this$0 = s5o;
    }

    @Override // kotlin.jvm.functions.Function1
    public final void invoke(Object obj) {
        Object obj2;
        s5o<Object> s5o = this.this$0;
        s5o.getClass();
        try {
            Result.Companion companion = Result.Companion;
            if (obj != null) {
                s5o.c.a(obj);
            }
            if (!s5o.e.get()) {
                s5o.d.a(s5o);
            }
            obj2 = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
        if (r1 != null) {
            Logger.e("Worker", hbd.a("run:", r1), new Object[0]);
        }
    }
}
