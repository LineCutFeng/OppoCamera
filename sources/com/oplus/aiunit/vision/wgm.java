package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$selectAllInNode$2", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$selectAllInNode$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1811:1\n1#2:1812\n*E\n"})
/* loaded from: classes8.dex */
public final class wgm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $nodeIndex;
    final /* synthetic */ IntRange $range;
    int label;
    final /* synthetic */ TimelineViewModel this$0;

    /* compiled from: TimelineViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<List<? extends fue>> {
        final /* synthetic */ List<fue> $nodePaths;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<fue> list) {
            super(0);
            this.$nodePaths = list;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.fue>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends fue> invoke() {
            List<fue> list = this.$nodePaths;
            Intrinsics.checkNotNullExpressionValue(list, "$nodePaths");
            return list;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wgm(TimelineViewModel timelineViewModel, int i, IntRange intRange, Continuation<? super wgm> continuation) {
        super(2, continuation);
        this.this$0 = timelineViewModel;
        this.$nodeIndex = i;
        this.$range = intRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wgm(this.this$0, this.$nodeIndex, this.$range, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0028, code lost:
        if (r7 == null) goto L_0x002a;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L_0x009b
            kotlin.ResultKt.throwOnFailure(r7)
            long r0 = java.lang.System.currentTimeMillis()
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r7 = r6.this$0
            com.oplus.gallery.business_lib.timeline.viewmodel.e r7 = r7.p
            if (r7 == 0) goto L_0x002a
            kotlin.ranges.IntRange r2 = r6.$range
            com.oplus.gallery.business_lib.timeline.viewmodel.a r7 = r7.e
            com.oplus.gallery.framework.abilities.data.model.a r7 = r7.p()
            int r3 = r2.getFirst()
            int r2 = com.oplus.aiunit.vision.w65.k(r2)
            java.util.List r7 = r7.getPaths(r3, r2)
            if (r7 != 0) goto L_0x002e
        L_0x002a:
            java.util.List r7 = java.util.Collections.emptyList()
        L_0x002e:
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r2 = r6.this$0
            java.lang.String r2 = r2.f13675a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "selectAllInNode nodePaths = "
            r3.<init>(r4)
            int r4 = r7.size()
            r3.append(r4)
            java.lang.String r4 = ", costTime = "
            r3.append(r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            r3.append(r4)
            java.lang.String r0 = " ms"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r1 = 0
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r0 = r6.this$0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            com.oplus.aiunit.vision.sla r2 = r0.getSelectionModel()
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r2 = r2.d(r7)
            com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType r3 = com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType.NO_LIMIT
            if (r2 == r3) goto L_0x0073
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType> r0 = r0.e
            r0.postValue(r2)
            r0 = 0
            goto L_0x0074
        L_0x0073:
            r0 = 1
        L_0x0074:
            if (r0 != 0) goto L_0x0083
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r6 = r6.this$0
            java.lang.String r6 = r6.f13675a
            java.lang.String r7 = "selectAllInNode !checkTimeNodeSelectable(nodePaths) so return"
            com.oplus.aiunit.vision.kg8.e(r6, r7, r1)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0083:
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r0 = r6.this$0
            int r6 = r6.$nodeIndex
            com.oplus.aiunit.vision.wgm$a r2 = new com.oplus.aiunit.vision.wgm$a
            r2.<init>(r7)
            com.oplus.aiunit.vision.sla r7 = r0.getSelectionModel()
            com.oplus.gallery.business_lib.timeline.viewmodel.l r3 = new com.oplus.gallery.business_lib.timeline.viewmodel.l
            r3.<init>(r2, r0, r6, r1)
            r7.t(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x009b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wgm.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wgm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
