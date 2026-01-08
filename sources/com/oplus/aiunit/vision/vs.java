package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ActionReceiver.kt */
/* loaded from: classes9.dex */
public final class vs extends Lambda implements Function0<Intent> {
    final /* synthetic */ ActionReceiver this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vs(ActionReceiver actionReceiver) {
        super(0);
        this.this$0 = actionReceiver;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Intent invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ActionReceiver actionReceiver = this.this$0;
        int i = ActionReceiver.g;
        actionReceiver.getClass();
        IntentFilter intentFilter = new IntentFilter(actionReceiver.f14049a.f12243a);
        for (String str : actionReceiver.f) {
            intentFilter.addCategory(str);
        }
        ActionReceiver actionReceiver2 = this.this$0;
        xs xsVar = actionReceiver2.f14049a;
        return context.registerReceiver(actionReceiver, intentFilter, xsVar.b, actionReceiver2.b, xsVar.c);
    }
}
