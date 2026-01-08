package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScanPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class nej extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ pej this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nej(pej pej) {
        super(1);
        this.this$0 = pej;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "it");
        this.this$0.e(false);
    }
}
