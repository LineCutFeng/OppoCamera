package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIFuncPermissionObserver.kt */
/* loaded from: classes10.dex */
public final class fc extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ gc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fc(gc gcVar) {
        super(1);
        this.this$0 = gcVar;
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
        kg8.e("IAIFuncPermissionObserver", "[onSuccessCallback] check permission error", null);
        Function0<Unit> function0 = this.this$0.e;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
