package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean.AiCompositionProgressStage;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AiCompositionProxyImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$onAiCompositionDone$3", f = "AiCompositionProxyImpl.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class gy extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ cz $it;
    int label;
    final /* synthetic */ px this$0;

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAiCompositionAndAutoAdjustmentDone, real notify.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gy(px pxVar, cz czVar, Continuation<? super gy> continuation) {
        super(2, continuation);
        this.this$0 = pxVar;
        this.$it = czVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gy(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.this$0.u;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kg8.c("AiCompositionProxy", 3, a.INSTANCE);
        px pxVar = this.this$0;
        pxVar.v = null;
        Function1<? super List<? extends AiCompositionProgressStage>, Unit> function1 = pxVar.y;
        if (function1 != null) {
            function1.invoke(CollectionsKt.listOf(AiCompositionProgressStage.DONE));
        }
        px pxVar2 = this.this$0;
        pxVar2.y = null;
        pxVar2.getClass();
        Function1<? super cz, Unit> function12 = this.this$0.x;
        if (function12 != null) {
            function12.invoke(this.$it);
        }
        this.this$0.x = null;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((gy) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
