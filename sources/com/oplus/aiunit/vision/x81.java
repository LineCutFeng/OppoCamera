package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AssetsPrebuildViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.assetsprebuild.AssetsPrebuildViewModel", f = "AssetsPrebuildViewModel.kt", i = {0}, l = {637}, m = "transcodeVideo", n = {"artifact"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class x81 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ v81 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x81(v81 v81, Continuation<? super x81> continuation) {
        super(continuation);
        this.this$0 = v81;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return v81.a(this.this$0, null, null, this);
    }
}
