package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseReloadTask.kt */
/* loaded from: classes8.dex */
public final class gu1 extends Lambda implements Function0<String> {
    final /* synthetic */ BaseReloadTask<Object, Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(BaseReloadTask<Object, Object> baseReloadTask) {
        super(0);
        this.this$0 = baseReloadTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return kj1.a(new StringBuilder("[calculateDiff] when reloadStartPosition is -1, may calculate wrong diff leads photo remove or insert,so return nullreloadInfo.cacheDataArray.size : "), this.this$0.k.c.length, ' ');
    }
}
