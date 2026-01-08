package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageDetailsMenuBoundsViewBinder.kt */
/* loaded from: classes8.dex */
public final class z74 extends Lambda implements Function2<Integer, CollageDetailsMenuBoundsViewModel.BoundsEditType, Unit> {
    final /* synthetic */ CollageDetailsMenuBoundsViewModel $viewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z74(CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel) {
        super(2);
        this.$viewModel = collageDetailsMenuBoundsViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, CollageDetailsMenuBoundsViewModel.BoundsEditType boundsEditType) {
        invoke(num.intValue(), boundsEditType);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0048 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r0v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(int r5, com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.BoundsEditType r6) {
        /*
            r4 = this;
            java.lang.String r0 = "boundsEditType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel r4 = r4.$viewModel
            r4.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c> r4 = r4.d
            java.lang.Object r0 = r4.getValue()
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c r0 = (com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.c) r0
            com.oplus.gallery.collagepage.viewmodel.details.bounds.b r0 = r0.b
            if (r0 == 0) goto L_0x0044
            java.util.List<com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$b> r0 = r0.f13879a
            if (r0 == 0) goto L_0x0044
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.h(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x002c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0048
            java.lang.Object r2 = r0.next()
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$b r2 = (com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.b) r2
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$BoundsEditType r3 = r2.f13877a
            if (r3 != r6) goto L_0x0040
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$b r2 = com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.b.a(r2, r5)
        L_0x0040:
            r1.add(r2)
            goto L_0x002c
        L_0x0044:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0048:
            java.lang.Object r5 = r4.getValue()
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c r5 = (com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.c) r5
            com.oplus.gallery.collagepage.viewmodel.details.bounds.b r5 = r5.b
            if (r5 == 0) goto L_0x005d
            java.lang.String r5 = "boundsEditList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            com.oplus.gallery.collagepage.viewmodel.details.bounds.b r5 = new com.oplus.gallery.collagepage.viewmodel.details.bounds.b
            r5.<init>(r1)
            goto L_0x005e
        L_0x005d:
            r5 = 0
        L_0x005e:
            java.lang.Object r6 = r4.getValue()
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c r6 = (com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel.c) r6
            com.oplus.aiunit.vision.a84 r0 = r6.f13878a
            r6.getClass()
            com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c r6 = new com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$c
            r6.<init>(r0, r5)
            r4.setValue(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z74.invoke(int, com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel$BoundsEditType):void");
    }
}
