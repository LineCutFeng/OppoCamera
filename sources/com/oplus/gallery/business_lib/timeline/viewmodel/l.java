package com.oplus.gallery.business_lib.timeline.viewmodel;

import com.oplus.aiunit.vision.fue;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$selectAll$1", f = "TimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$selectAll$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1811:1\n777#2:1812\n788#2:1813\n1864#2,2:1814\n789#2,2:1816\n1866#2:1818\n791#2:1819\n*S KotlinDebug\n*F\n+ 1 TimelineViewModel.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel$selectAll$1\n*L\n1047#1:1812\n1047#1:1813\n1047#1:1814,2\n1047#1:1816,2\n1047#1:1818\n1047#1:1819\n*E\n"})
/* loaded from: classes8.dex */
public final class l extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
    final /* synthetic */ int $nodeIndex;
    final /* synthetic */ Function0<List<fue>> $nodePaths;
    int label;
    final /* synthetic */ TimelineViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function0<? extends java.util.List<com.oplus.aiunit.vision.fue>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(Function0<? extends List<fue>> function0, TimelineViewModel timelineViewModel, int i, Continuation<? super l> continuation) {
        super(1, continuation);
        this.$nodePaths = function0;
        this.this$0 = timelineViewModel;
        this.$nodeIndex = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new l(this.$nodePaths, this.this$0, this.$nodeIndex, continuation);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
        return invoke((Continuation<? super Set<fue>>) continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r3 != false) goto L_0x0070;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto L_0x0080
            java.util.ArrayList r9 = com.oplus.aiunit.vision.tu4.a(r9)
            kotlin.jvm.functions.Function0<java.util.List<com.oplus.aiunit.vision.fue>> r0 = r8.$nodePaths
            java.lang.Object r0 = r0.invoke()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r1 = r8.this$0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
            r4 = r3
        L_0x0020:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r5 = r0.next()
            int r6 = r4 + 1
            if (r4 >= 0) goto L_0x0031
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L_0x0031:
            r4 = r5
            com.oplus.aiunit.vision.fue r4 = (com.oplus.aiunit.vision.fue) r4
            boolean r7 = com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.C(r1, r4)
            if (r7 != 0) goto L_0x003d
            r9.add(r4)
        L_0x003d:
            if (r7 == 0) goto L_0x0042
            r2.add(r5)
        L_0x0042:
            r4 = r6
            goto L_0x0020
        L_0x0044:
            boolean r0 = r9.isEmpty()
            r1 = 1
            if (r0 != 0) goto L_0x0070
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r0 = r8.this$0
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$b r4 = com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel.U
            r0.getClass()
            java.util.Iterator r9 = r9.iterator()
        L_0x0056:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x006d
            java.lang.Object r4 = r9.next()
            com.oplus.aiunit.vision.fue r4 = (com.oplus.aiunit.vision.fue) r4
            com.oplus.aiunit.vision.sla r5 = r0.getSelectionModel()
            boolean r4 = r5.i(r4)
            if (r4 != 0) goto L_0x0056
            goto L_0x006e
        L_0x006d:
            r3 = r1
        L_0x006e:
            if (r3 == 0) goto L_0x007b
        L_0x0070:
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r9 = r8.this$0
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel$c r9 = r9.T
            if (r9 == 0) goto L_0x007b
            int r8 = r8.$nodeIndex
            r9.b(r8, r1)
        L_0x007b:
            java.util.Set r8 = kotlin.collections.CollectionsKt.toSet(r2)
            return r8
        L_0x0080:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Continuation<? super Set<fue>> continuation) {
        return ((l) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
