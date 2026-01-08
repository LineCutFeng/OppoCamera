package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class fp2 extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ xo2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fp2(xo2 xo2) {
        super(2);
        this.this$0 = xo2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "actionResultCode");
        xo2 xo2 = this.this$0;
        Job unused = BuildersKt__Builders_commonKt.launch$default(xo2.c, Dispatchers.getMain(), null, new zo2(xo2, str, map, null), 2, null);
    }
}
