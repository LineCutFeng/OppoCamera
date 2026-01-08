package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ActivityInstanceManager.kt */
/* loaded from: classes9.dex */
public final class kt extends Lambda implements Function0<String> {
    final /* synthetic */ Activity $toFinishActivity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kt(Activity activity) {
        super(0);
        this.$toFinishActivity = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[finishActivityAndWait] Activity already finishing/destroyed: " + this.$toFinishActivity;
    }
}
