package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.so2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CShotSelectionManager.kt */
/* loaded from: classes8.dex */
public final class lr2 extends Lambda implements Function1<so2.a, Unit> {
    final /* synthetic */ mr2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lr2(mr2 mr2) {
        super(1);
        this.this$0 = mr2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(so2.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(so2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "dataSource");
        qla<fue> qla = this.this$0.g;
        boolean z = false;
        if (qla != null && qla.e() == aVar.c) {
            z = true;
        }
        if (!z) {
            mr2 mr2 = this.this$0;
            if (mr2.g == null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(mr2.b, tfj.b(Dispatchers.INSTANCE), null, new kr2(mr2, aVar.c, null), 2, null);
            }
        }
    }
}
