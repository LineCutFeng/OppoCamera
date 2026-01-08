package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuestionnaireDM.kt */
/* loaded from: classes10.dex */
public final class fci extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fci(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Context context = this.$context;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(!(Math.abs(System.currentTimeMillis() - pmh.b(context, "ignoreTimestamp")) < 604800000));
    }
}
