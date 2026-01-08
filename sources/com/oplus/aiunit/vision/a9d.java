package com.oplus.aiunit.vision;

import com.oplus.channel.client.utils.Constants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: MoveFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveFileOperation", f = "MoveFileOperation.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {307, 348}, m = "checkQuickList", n = {"this", "context", "operationList", "targetAlbumName", "targetAlbumPath", "bucketId", Constants.METHOD_CALLBACK}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes8.dex */
public final class a9d extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f9d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9d(f9d f9d, Continuation<? super a9d> continuation) {
        super(continuation);
        this.this$0 = f9d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return f9d.n(this.this$0, null, null, null, null, null, null, this);
    }
}
