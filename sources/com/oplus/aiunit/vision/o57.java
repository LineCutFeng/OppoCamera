package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.toolkits.AISettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$currentEliminateStatus$2", f = "EliminateVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class o57 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ w37 $value;
    int label;
    final /* synthetic */ f47 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o57(f47 f47, w37 w37, Continuation<? super o57> continuation) {
        super(2, continuation);
        this.this$0 = f47;
        this.$value = w37;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o57(this.this$0, this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Application application = this.this$0.d;
            Intrinsics.checkNotNullParameter(application, "context");
            if (AISettings.getDetectData$default(application, "aigc_segmentation", null, 4, null).getRunType() == 0 || AISettings.getDetectData$default(application, "aigc_sdinpainting", null, 4, null).getRunType() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                f47 f47 = this.this$0;
                if (f47.y) {
                    f47.x.add(this.$value);
                    return Unit.INSTANCE;
                }
            }
            k8i<w37> k8i = this.this$0.h;
            if (k8i != null) {
                k8i.a(this.$value);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o57) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
