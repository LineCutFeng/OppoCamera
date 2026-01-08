package com.oplus.aiunit.vision;

import com.oplus.channel.client.utils.Constants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CopyFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyFileOperation", f = "CopyFileOperation.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {469, 470}, m = "checkQuickList", n = {"this", "applicationContext", "operationList", "targetAlbumName", "targetAlbumPath", "bucketId", Constants.METHOD_CALLBACK}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes8.dex */
public final class yu4 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ uu4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yu4(uu4 uu4, Continuation<? super yu4> continuation) {
        super(continuation);
        this.this$0 = uu4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return uu4.n(this.this$0, null, null, null, null, null, null, this);
    }
}
