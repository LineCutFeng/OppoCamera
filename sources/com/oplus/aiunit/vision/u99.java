package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl", f = "GroupPhotoAbilityImpl.kt", i = {0, 0, 0, 0}, l = {475}, m = "extraFramePreHandle$preHandleTask$18", n = {"this$0", "$preHandleCallback", "i", "detectStartTime"}, s = {"L$0", "L$1", "I$0", "J$0"})
/* loaded from: classes9.dex */
public final class u99 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public u99(Continuation<? super u99> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return q99.Y0(null, null, 0, null, this);
    }
}
