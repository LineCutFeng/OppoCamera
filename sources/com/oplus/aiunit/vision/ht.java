package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ActivityInstanceManager.kt */
/* loaded from: classes9.dex */
public final class ht extends Lambda implements Function0<String> {
    final /* synthetic */ Activity $it;
    final /* synthetic */ mt<Activity> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ht(mt<Activity> mtVar, Activity activity) {
        super(0);
        this.this$0 = mtVar;
        this.$it = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[findExistingInstances] Found " + this.this$0.f7318a.getSimpleName() + ": " + this.$it;
    }
}
