package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.t7h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerShareConvertHelper.kt */
/* loaded from: classes9.dex */
public final class v7h extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ t7h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v7h(t7h t7h) {
        super(1);
        this.this$0 = t7h;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        t7h.b bVar = this.this$0.c;
        if (bVar != null) {
            bVar.a(i, null);
        }
    }
}
