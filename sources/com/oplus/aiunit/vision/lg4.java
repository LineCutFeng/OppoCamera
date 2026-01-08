package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.aiunit.vision.kg4;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageSolutionRatiosViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.solution.CollageSolutionRatiosViewBinder$bind$2$1$1$1$1", f = "CollageSolutionRatiosViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class lg4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ kg4 $adapter;
    final /* synthetic */ List<cg4> $it;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lg4(kg4 kg4, List<cg4> list, Continuation<? super lg4> continuation) {
        super(2, continuation);
        this.$adapter = kg4;
        this.$it = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lg4(this.$adapter, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg4 kg4 = this.$adapter;
            List<cg4> list = this.$it;
            kg4.getClass();
            Intrinsics.checkNotNullParameter(list, "data");
            List<cg4> list2 = kg4.f6294a;
            kg4.f6294a = list;
            DiffUtil.calculateDiff(new kg4.a(list2, list)).dispatchUpdatesTo(kg4);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lg4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
