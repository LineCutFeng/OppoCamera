package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ActivityLifecycle.kt */
/* loaded from: classes9.dex */
public final class ot extends Lambda implements Function0<String> {
    final /* synthetic */ Activity $activity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ot(Activity activity) {
        super(0);
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addActivityToList, activity = " + this.$activity;
    }
}
