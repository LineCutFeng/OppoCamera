package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HierarchyBroker.kt */
/* loaded from: classes8.dex */
public final class xy9 extends Lambda implements Function2<String, x44, Unit> {
    final /* synthetic */ vy9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xy9(vy9 vy9) {
        super(2);
        this.this$0 = vy9;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, x44 x44) {
        invoke(str, x44);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, x44 x44) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(x44, Downloads.Impl.COLUMN_APP_DATA);
        this.this$0.f(x44);
    }
}
