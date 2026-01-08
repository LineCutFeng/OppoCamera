package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.Event;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: AiLightingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingVM$startAiLightLogic$stateFlow$1", f = "AiLightingVM.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 8}, l = {351, 359, 361, 362, 364, 365, 366, 368, 369}, m = "invokeSuspend", n = {"$this$flow", "startTime", "$this$flow", "analyzeLightTypeComplete", "aiLightingComplete", "startTime", "$this$flow", "analyzeLightTypeComplete", "aiLightingComplete", "startTime", "$this$flow", "analyzeLightTypeComplete", "aiLightingComplete", "startTime", "$this$flow", "aiLightingComplete", "startTime", "$this$flow", "aiLightingComplete", "startTime", "$this$flow", "aiLightingComplete", "startTime", "$this$flow", "startTime", "startTime"}, s = {"L$0", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0", "J$0"})
/* loaded from: classes10.dex */
public final class o80 extends SuspendLambda implements Function2<FlowCollector<? super Event>, Continuation<? super Unit>, Object> {
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ d80 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o80(d80 d80, Continuation<? super o80> continuation) {
        super(2, continuation);
        this.this$0 = d80;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o80 o80 = new o80(this.this$0, continuation);
        o80.L$0 = obj;
        return o80;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0118 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x012e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0140 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0152 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0165 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0175 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0189 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x019a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x019b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 458
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o80.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(FlowCollector<? super Event> flowCollector, Continuation<? super Unit> continuation) {
        return ((o80) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
