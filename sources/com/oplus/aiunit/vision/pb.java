package com.oplus.aiunit.vision;

import android.app.Application;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIEliminateInterceptors.kt */
/* loaded from: classes10.dex */
public final class pb extends ki {
    public final String c = "aigc_sdinpainting";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pb(Application application, Function1 function1) {
        super(application, function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }
}
