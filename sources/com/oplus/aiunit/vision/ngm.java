package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$isSelectAllPathOnCPU$2", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ngm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ IntRange $range;
    int label;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ngm(TimelineViewModel timelineViewModel, IntRange intRange, Continuation<? super ngm> continuation) {
        super(2, continuation);
        this.this$0 = timelineViewModel;
        this.$range = intRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ngm(this.this$0, this.$range, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<fue> list;
        boolean z;
        a aVar;
        com.oplus.gallery.framework.abilities.data.model.a<qlc> p;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TimelineViewModel timelineViewModel = this.this$0;
            IntRange intRange = this.$range;
            e eVar = timelineViewModel.p;
            if (eVar == null || (aVar = eVar.e) == null || (p = aVar.p()) == null || (list = p.getPaths(intRange.getFirst(), w65.k(intRange))) == null) {
                list = Collections.emptyList();
            }
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                fue fue = (fue) it.next();
                if (!timelineViewModel.getSelectionModel().i(fue)) {
                    kg8.e(timelineViewModel.f13675a, "isSelectAllBetweenRange. path:" + fue + " is no selected", null);
                    z = false;
                    break;
                }
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ngm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
