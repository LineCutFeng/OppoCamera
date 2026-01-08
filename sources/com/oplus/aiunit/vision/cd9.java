package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GroupPhotoSaver.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoSaver", f = "GroupPhotoSaver.kt", i = {0, 0, 0, 0}, l = {436}, m = "createTempGpImageFileInCache", n = {"dstImageSize", "dstFile", "dstFileFillSucceed", "startSaveTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes9.dex */
public final class cd9 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ bd9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cd9(bd9 bd9, Continuation<? super cd9> continuation) {
        super(continuation);
        this.this$0 = bd9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        bd9 bd9 = this.this$0;
        Lazy<String> lazy = bd9.b;
        return bd9.a(null, null, null, this);
    }
}
