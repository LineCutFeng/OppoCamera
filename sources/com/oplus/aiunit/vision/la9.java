package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl", f = "GroupPhotoAbilityImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {354, 365}, m = "startClosestGroupPhotosPreHandle$preHandleTask", n = {"$preHandleCallback", "this$0", "$imageTag", "$rotation", "decodeStartTime", "$preHandleCallback", "this$0", "mainBitmap", "$imageTag", "decodeTime", "detectStartTime"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "J$0", "J$1"})
/* loaded from: classes9.dex */
public final class la9 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public la9(Continuation<? super la9> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return q99.q1(null, null, null, 0, 0, this);
    }
}
