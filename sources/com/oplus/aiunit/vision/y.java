package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class y extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y(AIAskContainer aIAskContainer) {
        super(1);
        this.this$0 = aIAskContainer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        ow owVar = this.this$0.getMViewModel().c;
        AIAskState<?, ?> aIAskState = owVar.f8247a;
        Integer valueOf = aIAskState != null ? Integer.valueOf(aIAskState.stateCode()) : null;
        boolean z = owVar.c;
        Logger.d("AIAskViewModel", "statusHandle, state: [" + valueOf + "], inRequestStage: " + z, new Object[0]);
        AIAskState<?, ?> aIAskState2 = owVar.f8247a;
        if (aIAskState2 != null) {
            AIAskManager.Companion.getInstance().statusHandle(aIAskState2.stateCode());
        }
    }
}
