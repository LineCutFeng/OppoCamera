package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class uvf extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
    final /* synthetic */ Bundle $bundle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uvf(Bundle bundle) {
        super(1);
        this.$bundle = bundle;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        boolean z = this.$bundle.getBoolean("key_from_self_split", false);
        if (!this.$bundle.getBoolean("from-external") && !z) {
            function0.invoke();
        }
    }
}
