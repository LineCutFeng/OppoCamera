package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SongStorage.kt */
@SourceDebugExtension({"SMAP\nSongStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SongStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/SongStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1726#2,3:146\n1549#2:149\n1620#2,3:150\n*S KotlinDebug\n*F\n+ 1 SongStorage.kt\ncom/oplus/gallery/videoeditorpage/resource/storage/SongStorage\n*L\n45#1:146,3\n57#1:149\n57#1:150,3\n*E\n"})
/* loaded from: classes11.dex */
public final class c1l extends cv1<SongItem> {

    /* renamed from: a  reason: collision with root package name */
    public final n0l f2620a;

    public c1l() {
        n0l f = gxi.a().f4832a.f();
        Intrinsics.checkNotNullExpressionValue(f, "getSongDao(...)");
        this.f2620a = f;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem>] */
    @Override // com.oplus.aiunit.vision.cv1
    public final int a(List<? extends SongItem> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        List<? extends SongItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (SongItem songItem : list2) {
            arrayList.add(songItem.getSongId());
        }
        return this.f2620a.a(arrayList);
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.resource.room.bean.Item' to match base method */
    @Override // com.oplus.aiunit.vision.cv1
    public final SongItem b(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        try {
            return this.f2620a.getItem(str);
        } catch (Exception e) {
            kg8.l("SongStorage", 3, "get e:" + e, null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.cv1
    public final List<SongItem> c() {
        try {
            ArrayList c = this.f2620a.c();
            if (c == null) {
                return CollectionsKt.emptyList();
            }
            return c;
        } catch (Exception e) {
            kg8.l("SongStorage", 3, "getAll e:" + e, null);
            return CollectionsKt.emptyList();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.videoeditorpage.resource.room.bean.Item] */
    @Override // com.oplus.aiunit.vision.cv1
    public final long d(SongItem songItem) {
        SongItem songItem2 = songItem;
        Intrinsics.checkNotNullParameter(songItem2, MapController.ITEM_LAYER_TAG);
        try {
            return this.f2620a.r(songItem2);
        } catch (Exception e) {
            kg8.l("SongStorage", 3, "save e:" + e, null);
            return -1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem>] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0046 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.cv1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0047
            com.oplus.aiunit.vision.n0l r6 = r6.f2620a     // Catch: all -> 0x0047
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
            java.lang.String r2 = "SongStorage"
            r3 = 3
            com.oplus.aiunit.vision.v83.f(r7, r6, r2, r3, r1)
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c1l.e(java.util.List):boolean");
    }
}
