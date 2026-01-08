package com.oplus.aiunit.vision;

import com.oplus.channel.client.utils.Constants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ExportVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation", f = "ExportVideoOperation.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {259}, m = "exportVideoToPendingFile", n = {"this", "activity", Constants.METHOD_CALLBACK, "$this$exportVideoToPendingFile_u24lambda_u2414_u24lambda_u2412_u24lambda_u249", "pendingFileInfo", "index$iv", "start"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "I$0", "J$0"})
/* loaded from: classes8.dex */
public final class bk7 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ tj7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bk7(tj7 tj7, Continuation<? super bk7> continuation) {
        super(continuation);
        this.this$0 = tj7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F(null, null, this);
    }
}
