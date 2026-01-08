package com.oplus.aiunit.vision;

import android.app.Activity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseActivity.kt */
/* loaded from: classes8.dex */
public final class vk1 extends Lambda implements Function0<String> {
    final /* synthetic */ Activity $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vk1(Activity activity) {
        super(0);
        this.$it = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<" + this.$it.getLocalClassName() + " close when touch out side of FlexibleActivity";
    }
}
