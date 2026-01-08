package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class ei1 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ oi1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ei1(oi1 oi1) {
        super(2);
        this.this$0 = oi1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "sinkDescriptionKey");
        oi1 oi1 = this.this$0;
        oi1.getClass();
        f96.a(kg8.f6299a, "AvTrackCompositor", new ri1(oi1, i, str));
        oi1.u2(i, str);
        Iterator it = this.this$0.j.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }
}
