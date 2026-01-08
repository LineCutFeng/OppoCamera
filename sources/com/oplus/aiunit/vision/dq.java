package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractReloadTask.kt */
/* loaded from: classes8.dex */
public final class dq extends Lambda implements Function0 {
    final /* synthetic */ cq<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dq(cq<Object, Object> cqVar) {
        super(0);
        this.this$0 = cqVar;
    }

    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: com.oplus.aiunit.vision.fu1<java.lang.Object, java.lang.Object>, com.oplus.aiunit.vision.fu1<Data, ViewData> */
    @Override // kotlin.jvm.functions.Function0
    public final Void invoke() {
        Object obj;
        cq<Object, Object> cqVar = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            cqVar.p();
            cqVar.n = cqVar.q();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 == null) {
            return null;
        }
        kg8.l("AbstractReloadTask", 3, "run fail:", r3);
        return null;
    }
}
