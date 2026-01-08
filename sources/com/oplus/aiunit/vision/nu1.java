package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class nu1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $expendSize;
    final /* synthetic */ BaseReloadTask<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nu1(int i, BaseReloadTask<Object, Object> baseReloadTask) {
        super(0);
        this.$expendSize = i;
        this.this$0 = baseReloadTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadCountAndClampRange: expendSize=" + this.$expendSize + ' ' + this.this$0.k;
    }
}
