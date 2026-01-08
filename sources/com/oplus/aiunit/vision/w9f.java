package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class w9f extends Lambda implements Function0<Boolean> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w9f(i9f i9f) {
        super(0);
        this.this$0 = i9f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z = false;
        if (((Boolean) this.this$0.q.getValue()).booleanValue() && bq4.e("is_support_dolby_decode", false, 6)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
