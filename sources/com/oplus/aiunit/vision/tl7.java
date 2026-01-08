package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExtUnlockCameraAlbum.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.picture.set.ExtUnlockCameraAlbum$forceNotifyContentChanged$1", f = "ExtUnlockCameraAlbum.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class tl7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ sl7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tl7(sl7 sl7, Continuation<? super tl7> continuation) {
        super(2, continuation);
        this.this$0 = sl7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tl7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            sl7 sl7 = this.this$0;
            Uri uri = sl7.G;
            sl7.c.getContentResolver().notifyChange(sl7.G, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tl7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
