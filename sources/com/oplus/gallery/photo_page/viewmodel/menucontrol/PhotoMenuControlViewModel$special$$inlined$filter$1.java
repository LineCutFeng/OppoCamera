package com.oplus.gallery.photo_page.viewmodel.menucontrol;

import com.oplus.aiunit.vision.uwc;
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
public final class PhotoMenuControlViewModel$special$$inlined$filter$1 implements Flow<uwc> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Flow f14618a;

    public PhotoMenuControlViewModel$special$$inlined$filter$1(MutableStateFlow mutableStateFlow) {
        this.f14618a = mutableStateFlow;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(final FlowCollector<? super uwc> flowCollector, Continuation continuation) {
        Object collect = this.f14618a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1.2
            /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r7
                    com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1$2$1 r0 = (com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1$2$1 r0 = new com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1$2$1
                    r0.<init>(r5, r7)
                L_0x0018:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L_0x0031
                    if (r2 != r3) goto L_0x0029
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L_0x005a
                L_0x0029:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x0031:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r7 = r6
                    com.oplus.aiunit.vision.uwc r7 = (com.oplus.aiunit.vision.uwc) r7
                    com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r7 = r7.f11004a
                    r2 = -1
                    if (r7 == 0) goto L_0x003f
                    int r7 = r7.b
                    goto L_0x0040
                L_0x003f:
                    r7 = r2
                L_0x0040:
                    if (r7 != r2) goto L_0x004c
                    com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$i r7 = com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel.i.INSTANCE
                    java.lang.String r2 = "PhotoMenuControlViewModel"
                    r4 = 3
                    com.oplus.aiunit.vision.kg8.c(r2, r4, r7)
                    r7 = 0
                    goto L_0x004d
                L_0x004c:
                    r7 = r3
                L_0x004d:
                    if (r7 == 0) goto L_0x005a
                    r0.label = r3
                    kotlinx.coroutines.flow.FlowCollector r5 = r2
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L_0x005a
                    return r1
                L_0x005a:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }, continuation);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
}
