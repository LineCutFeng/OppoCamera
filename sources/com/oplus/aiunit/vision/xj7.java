package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ExportVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation", f = "ExportVideoOperation.kt", i = {0}, l = {574}, m = "exportVideo", n = {"isExportSuccess"}, s = {"L$1"})
/* loaded from: classes8.dex */
public final class xj7 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ tj7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xj7(tj7 tj7, Continuation<? super xj7> continuation) {
        super(continuation);
        this.this$0 = tj7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.E(null, null, null, this);
    }
}
