package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GroupPhotoSaver.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoSaver", f = "GroupPhotoSaver.kt", i = {0, 0, 0, 0, 0}, l = {122}, m = "saveFile", n = {"this", "context", "saveParams", "operatorStateCallback", "lastDateModified"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes9.dex */
public final class qd9 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ bd9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qd9(bd9 bd9, Continuation<? super qd9> continuation) {
        super(continuation);
        this.this$0 = bd9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, null, null, null, this);
    }
}
