package com.oplus.aiunit.vision;

import androidx.appcompat.app.AppCompatActivity;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExportVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation$isSpaceEnough$2", f = "ExportVideoOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class jk7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    int label;
    final /* synthetic */ tj7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jk7(tj7 tj7, AppCompatActivity appCompatActivity, Continuation<? super jk7> continuation) {
        super(2, continuation);
        this.this$0 = tj7;
        this.$activity = appCompatActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jk7(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AppCompatActivity appCompatActivity = this.$activity;
            tj7 tj7 = this.this$0;
            ((wcl) this.this$0.D.getValue()).b(appCompatActivity, tj7.x, tj7.y, StorageLimitHelper.Scene.EXPORT_VIDEO);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jk7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
