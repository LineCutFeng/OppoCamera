package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.hardware.hdr.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BlendBitmapAnimation.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BlendBitmapAnimation$startAnimationInternal$3", f = "BlendBitmapAnimation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class e62 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e62(d dVar, Continuation<? super e62> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e62(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = this.this$0;
            dVar.b = w52.f(dVar.f14154a.f11152a, null);
            d dVar2 = this.this$0;
            dVar2.c = w52.f(dVar2.f14154a.b, null);
            d dVar3 = this.this$0;
            dVar3.d = Bitmap.createBitmap(dVar3.f14154a.f11152a.getWidth(), this.this$0.f14154a.f11152a.getHeight(), a42.f(this.this$0.f14154a.f11152a));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e62) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
