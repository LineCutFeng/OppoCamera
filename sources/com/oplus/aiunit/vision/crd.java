package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.d;
import com.oplus.gallery.photoeditor.editingvvm.olive.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OLiveViewController.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OLiveViewController$playVideo$1", f = "OLiveViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class crd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $videoEndMs;
    final /* synthetic */ long $videoStartMs;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public crd(e eVar, long j, long j2, Continuation<? super crd> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$videoStartMs = j;
        this.$videoEndMs = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new crd(this.this$0, this.$videoStartMs, this.$videoEndMs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = this.this$0.f;
            LongRange longRange = new LongRange(this.$videoStartMs, this.$videoEndMs);
            dVar.getClass();
            Intrinsics.checkNotNullParameter(longRange, "range");
            dVar.b.g(longRange);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((crd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
