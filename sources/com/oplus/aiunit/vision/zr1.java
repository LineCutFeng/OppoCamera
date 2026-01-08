package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.download.api.AIDownload;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseModelUpdater.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.base.download.BaseModelUpdater$removeDownloadRequestIfNeed$1", f = "BaseModelUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class zr1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ds1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zr1(ds1 ds1, Continuation<? super zr1> continuation) {
        super(2, continuation);
        this.this$0 = ds1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zr1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            AIDownload.removeOnly(SceneName.AI_PRIVACY_MOSAIC);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zr1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
