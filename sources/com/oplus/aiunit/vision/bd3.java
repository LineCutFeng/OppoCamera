package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloseCardCaseOperation.kt */
/* loaded from: classes8.dex */
public final class bd3 extends Lambda implements Function2<List<? extends fue>, String, Unit> {
    final /* synthetic */ cd3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bd3(cd3 cd3) {
        super(2);
        this.this$0 = cd3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list, String str) {
        invoke((List<fue>) list, str);
        return Unit.INSTANCE;
    }

    public final void invoke(List<fue> list, String str) {
        Intrinsics.checkNotNullParameter(str, "result");
        gxc.m(this.this$0, str, null, null, false, 14);
    }
}
