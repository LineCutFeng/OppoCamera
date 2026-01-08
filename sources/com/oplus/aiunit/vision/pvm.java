package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransitionStorage.kt */
@SourceDebugExtension({"SMAP\nTransitionStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/TransitionStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1726#2,3:122\n1549#2:125\n1620#2,3:126\n*S KotlinDebug\n*F\n+ 1 TransitionStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/TransitionStorage\n*L\n40#1:122,3\n59#1:125\n59#1:126,3\n*E\n"})
/* loaded from: classes11.dex */
public final class pvm extends cv1<TransitionItem> {

    /* renamed from: a  reason: collision with root package name */
    public final uum f8713a;

    public pvm() {
        uum i = gxi.a().f4832a.i();
        Intrinsics.checkNotNullExpressionValue(i, "getTransitionDao(...)");
        this.f8713a = i;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final int a(List<? extends TransitionItem> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        List<? extends TransitionItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (TransitionItem transitionItem : list2) {
            arrayList.add(transitionItem.getId());
        }
        return this.f8713a.a(arrayList);
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.resource.room.bean.Item' to match base method */
    @Override // com.oplus.aiunit.vision.cv1
    public final TransitionItem b(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "id");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.f8713a.getItem(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("TransitionStorage", 3, "get " + str + " e:" + r0, null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (TransitionItem) obj;
    }

    @Override // com.oplus.aiunit.vision.cv1
    public final List<TransitionItem> c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.f8713a.c());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            v83.f("getAllOrderByPosition e:", r0, "TransitionStorage", 3, null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        List<TransitionItem> list = (List) obj;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.room.bean.Item] */
    @Override // com.oplus.aiunit.vision.cv1
    public final long d(TransitionItem transitionItem) {
        TransitionItem transitionItem2 = transitionItem;
        Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
        try {
            Result.Companion companion = Result.Companion;
            return this.f8713a.r(transitionItem2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                v83.f("save e:", c, "TransitionStorage", 3, null);
            }
            return -1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0046 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.cv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0047
            com.oplus.aiunit.vision.uum r6 = r6.f8713a     // Catch: all -> 0x0047
            java.util.List r6 = r6.o(r7)     // Catch: all -> 0x0047
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: all -> 0x0047
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: all -> 0x0047
            boolean r7 = r6 instanceof java.util.Collection     // Catch: all -> 0x0047
            r1 = 1
            if (r7 == 0) goto L_0x0022
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: all -> 0x0047
            boolean r7 = r7.isEmpty()     // Catch: all -> 0x0047
            if (r7 == 0) goto L_0x0022
            goto L_0x0045
        L_0x0022:
            java.util.Iterator r6 = r6.iterator()     // Catch: all -> 0x0047
        L_0x0026:
            boolean r7 = r6.hasNext()     // Catch: all -> 0x0047
            if (r7 == 0) goto L_0x0045
            java.lang.Object r7 = r6.next()     // Catch: all -> 0x0047
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: all -> 0x0047
            if (r7 != 0) goto L_0x0035
            goto L_0x003f
        L_0x0035:
            long r2 = r7.longValue()     // Catch: all -> 0x0047
            r4 = -1
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 == 0) goto L_0x0041
        L_0x003f:
            r7 = r1
            goto L_0x0042
        L_0x0041:
            r7 = r0
        L_0x0042:
            if (r7 != 0) goto L_0x0026
            goto L_0x0046
        L_0x0045:
            r0 = r1
        L_0x0046:
            return r0
        L_0x0047:
            r6 = move-exception
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Throwable r6 = com.oplus.aiunit.vision.vp1.c(r6)
            if (r6 == 0) goto L_0x0059
            java.lang.String r7 = "save e:"
            r1 = 0
            java.lang.String r2 = "TransitionStorage"
            r3 = 3
            com.oplus.aiunit.vision.v83.f(r7, r6, r2, r3, r1)
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pvm.e(java.util.List):boolean");
    }
}
