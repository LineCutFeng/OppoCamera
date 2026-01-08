package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AssetsPrebuildViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.assetsprebuild.AssetsPrebuildViewModel", f = "AssetsPrebuildViewModel.kt", i = {0}, l = {503}, m = "transcodeVideoForPopout", n = {"artifact"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class h91 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ v81 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h91(v81 v81, Continuation<? super h91> continuation) {
        super(continuation);
        this.this$0 = v81;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return v81.b(this.this$0, null, this);
    }
}
