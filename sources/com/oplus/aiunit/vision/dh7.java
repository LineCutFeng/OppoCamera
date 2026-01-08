package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportCShotOperation.kt */
/* loaded from: classes8.dex */
public final class dh7 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ ch7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dh7(ch7 ch7) {
        super(1);
        this.this$0 = ch7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "resultPath");
        ch7 ch7 = this.this$0;
        ch7.getClass();
        if (Intrinsics.areEqual(str, "")) {
            kg8.u("ExportCShotOperation", null, bh7.INSTANCE, 2);
            gxc.m(ch7, "result_failed", null, null, false, 14);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("media-item-path", str);
        gxc.m(ch7, "result_success", hashMap, null, false, 12);
    }
}
