package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RenameFileOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.RenameFileOperation$processResult$2", f = "RenameFileOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xqi extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $count;
    final /* synthetic */ StorageLimitHelper.State $storageState;
    final /* synthetic */ OplusEnvironment.StorageType $storageType;
    int label;
    final /* synthetic */ ari this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xqi(StorageLimitHelper.State state, ari ari, OplusEnvironment.StorageType storageType, int i, Continuation<? super xqi> continuation) {
        super(2, continuation);
        this.$storageState = state;
        this.this$0 = ari;
        this.$storageType = storageType;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xqi(this.$storageState, this.this$0, this.$storageType, this.$count, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = null;
            if (this.$storageState != StorageLimitHelper.State.OK) {
                Context context2 = this.this$0.i;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                wcl.c(context, this.$storageType, this.$storageState, 0);
                ari ari = this.this$0;
                gxc.m(ari, "result_failed", null, new gxc.c("failed_external_dependencies_unsatisfied", this.$storageType + ", " + this.$storageState), false, 10);
            } else if (this.$count > 0) {
                kim.g(R$string.base_rename_photo_success);
                gxc.m(this.this$0, "result_success", null, null, false, 14);
            } else {
                kim.g(R$string.base_rename_photo_fail);
                gxc.m(this.this$0, "result_failed", null, new gxc.c("failed_unknown", null), false, 10);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xqi) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
