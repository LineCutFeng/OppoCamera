package com.oplus.gallery.collagepage.viewmodel.solution;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: SafeCollector.common.kt */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageSolutionRatiosViewModel$special$$inlined$map$1 implements Flow<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Flow f13890a;

    public CollageSolutionRatiosViewModel$special$$inlined$map$1(MutableStateFlow mutableStateFlow) {
        this.f13890a = mutableStateFlow;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(final FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
        Object collect = this.f13890a.collect(new FlowCollector() { // from class: com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1.2
            /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1$2$1 r0 = (com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1$2$1 r0 = new com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1$2$1
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x004c
                L_0x0029:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L_0x0031:
                    kotlin.ResultKt.throwOnFailure(r6)
                    com.oplus.gallery.cobox.solutions.SolutionType r5 = (com.oplus.gallery.cobox.solutions.SolutionType) r5
                    com.oplus.gallery.cobox.solutions.SolutionType r6 = com.oplus.gallery.cobox.solutions.SolutionType.Template
                    if (r5 != r6) goto L_0x003c
                    r5 = r3
                    goto L_0x003d
                L_0x003c:
                    r5 = 0
                L_0x003d:
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                    r0.label = r3
                    kotlinx.coroutines.flow.FlowCollector r4 = r2
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L_0x004c
                    return r1
                L_0x004c:
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }, continuation);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
}
