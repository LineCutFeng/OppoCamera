package com.oplus.aiunit.vision;

import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoAISceneryViewModel.kt */
/* loaded from: classes8.dex */
public final class g6f<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i6f f4440a;

    public g6f(i6f i6f) {
        this.f4440a = i6f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0072  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            com.oplus.aiunit.vision.jj5 r6 = (com.oplus.aiunit.vision.jj5) r6
            com.oplus.aiunit.vision.i6f r5 = r5.f4440a
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = r5.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r6 = r6.H()
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r6 = r6.f
            java.lang.Object r6 = r6.getValue()
            com.oplus.aiunit.vision.jj5 r6 = (com.oplus.aiunit.vision.jj5) r6
            r7 = 0
            if (r6 == 0) goto L_0x0018
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r6.b
            goto L_0x0019
        L_0x0018:
            r0 = r7
        L_0x0019:
            if (r6 == 0) goto L_0x001e
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r6 = r6.f5920a
            goto L_0x001f
        L_0x001e:
            r6 = r7
        L_0x001f:
            if (r0 == 0) goto L_0x0024
            java.lang.String r1 = r0.c
            goto L_0x0025
        L_0x0024:
            r1 = r7
        L_0x0025:
            if (r6 == 0) goto L_0x002a
            java.lang.String r2 = r6.c
            goto L_0x002b
        L_0x002a:
            r2 = r7
        L_0x002b:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x0033
            goto L_0x0063
        L_0x0033:
            com.oplus.aiunit.vision.h6f r1 = com.oplus.aiunit.vision.h6f.INSTANCE
            if (r6 == 0) goto L_0x0040
            long r3 = r6.f()
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            goto L_0x0041
        L_0x0040:
            r6 = r7
        L_0x0041:
            java.lang.Object r6 = r1.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r0 == 0) goto L_0x0056
            long r3 = r0.f()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            goto L_0x0057
        L_0x0056:
            r0 = r7
        L_0x0057:
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r6 == r0) goto L_0x0065
        L_0x0063:
            r6 = r2
            goto L_0x0066
        L_0x0065:
            r6 = 0
        L_0x0066:
            java.lang.String r0 = "PhotoSceneryViewModel"
            if (r6 != 0) goto L_0x0072
            java.lang.String r5 = "<focusSlotViewDataDiffObserver> item is not changed"
            com.oplus.aiunit.vision.kg8.o(r0, r5, r7)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            goto L_0x0082
        L_0x0072:
            java.lang.String r6 = "[focusSlotViewDataDiffCollector] AIScenery status change"
            com.oplus.aiunit.vision.kg8.e(r0, r6, r7)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r5.e
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            r5.postValue(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x0082:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g6f.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
