package com.oplus.gallery.business_lib.gifsynthesis;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GifSynthesisSpecificationChecker.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker", f = "GifSynthesisSpecificationChecker.kt", i = {0, 0, 0}, l = {320}, m = "checkOliveVideo", n = {"isSuccess", "tmpFile", "start$iv"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes8.dex */
public final class a extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GifSynthesisSpecificationChecker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker, Continuation<? super a> continuation) {
        super(continuation);
        this.this$0 = gifSynthesisSpecificationChecker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GifSynthesisSpecificationChecker.a(this.this$0, null, null, null, null, this);
    }
}
