package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: GestureStateMachine.kt */
/* loaded from: classes10.dex */
public final class d09 extends Lambda implements Function2<gy8, gy8, Unit> {
    final /* synthetic */ sz8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d09(sz8 sz8) {
        super(2);
        this.this$0 = sz8;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(gy8 gy8, gy8 gy82) {
        invoke(gy8, gy82);
        return Unit.INSTANCE;
    }

    public final void invoke(gy8 gy8, gy8 gy82) {
        Intrinsics.checkNotNullParameter(gy8, "oldValue");
        Intrinsics.checkNotNullParameter(gy82, "newValue");
        sz8 sz8 = this.this$0;
        sz8.p = gy8;
        sz8.n.offer(gy82);
        this.this$0.d(gy82.c);
        sz8 sz82 = this.this$0;
        sz82.getClass();
        KProperty<?>[] kPropertyArr = sz8.r;
        sz82.k.setValue(sz82, kPropertyArr[6], Boolean.valueOf(gy82.g));
        sz8 sz83 = this.this$0;
        sz83.getClass();
        sz83.i.setValue(sz83, kPropertyArr[4], Boolean.valueOf(gy82.e));
        sz8 sz84 = this.this$0;
        sz84.getClass();
        sz84.j.setValue(sz84, kPropertyArr[5], Boolean.valueOf(gy82.f));
        sz8 sz85 = this.this$0;
        sz85.getClass();
        sz85.e.setValue(sz85, kPropertyArr[0], Boolean.valueOf(gy82.f4841a));
        sz8 sz86 = this.this$0;
        sz86.getClass();
        sz86.f.setValue(sz86, kPropertyArr[1], Boolean.valueOf(gy82.b));
        this.this$0.e(gy82.d);
    }
}
