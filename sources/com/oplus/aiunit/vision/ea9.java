package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl", f = "GroupPhotoAbilityImpl.kt", i = {0, 0, 0, 0}, l = {402}, m = "mainFramePreHandle$preHandleTask$15", n = {"this$0", "$mainBitmap", "$preHandleCallback", "detectStartTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes9.dex */
public final class ea9 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ea9(Continuation<? super ea9> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return q99.a1(null, null, 0, null, this);
    }
}
