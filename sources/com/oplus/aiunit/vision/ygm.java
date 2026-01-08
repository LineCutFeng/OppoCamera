package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: TimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$unselectAllInNode$1", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$unselectAllInNode$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1811:1\n1#2:1812\n*E\n"})
/* loaded from: classes8.dex */
public final class ygm extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
    final /* synthetic */ IntRange $range;
    int label;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygm(TimelineViewModel timelineViewModel, IntRange intRange, Continuation<? super ygm> continuation) {
        super(1, continuation);
        this.this$0 = timelineViewModel;
        this.$range = intRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ygm(this.this$0, this.$range, continuation);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
        return invoke((Continuation<? super Set<fue>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            e eVar = this.this$0.p;
            if (eVar != null) {
                IntRange intRange = this.$range;
                Set set = CollectionsKt.toSet(eVar.e.p().getPaths(intRange.getFirst(), w65.k(intRange)));
                if (set != null) {
                    return set;
                }
            }
            return SetsKt.emptySet();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(Continuation<? super Set<fue>> continuation) {
        return ((ygm) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
