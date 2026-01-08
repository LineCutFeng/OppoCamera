package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CopyFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation", f = "CopyFileOperation.kt", i = {}, l = {Downloads.Impl.STATUS_CANCELED}, m = "checkNormalQuickImage", n = {}, s = {})
/* loaded from: classes8.dex */
public final class vu4 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ uu4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vu4(uu4 uu4, Continuation<? super vu4> continuation) {
        super(continuation);
        this.this$0 = uu4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(null, null, null, null, null, null, this);
    }
}
