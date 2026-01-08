package com.oplus.aiunit.vision;

import android.content.pm.ActivityInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIWidgetsHelper.kt */
/* loaded from: classes10.dex */
public final class si extends Lambda implements Function0<String> {
    final /* synthetic */ ActivityInfo $destActivityInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public si(ActivityInfo activityInfo) {
        super(0);
        this.$destActivityInfo = activityInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "contain: pkg=" + this.$destActivityInfo.packageName + " name=" + this.$destActivityInfo.name;
    }
}
