package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class tk0 extends Lambda implements Function1<com.oplus.gallery.foundation.database.album.entry.a, Boolean> {
    final /* synthetic */ Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> $finalAlbumMap;
    final /* synthetic */ List<com.oplus.gallery.foundation.database.album.entry.a> $localAlbums;
    final /* synthetic */ List<com.oplus.gallery.foundation.database.album.entry.a> $outFinalAlbums;

    /* compiled from: AlbumSetSyncManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<com.oplus.gallery.foundation.database.album.entry.a, Boolean> {
        final /* synthetic */ com.oplus.gallery.foundation.database.album.entry.a $cacheAlbum;
        final /* synthetic */ Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> $finalAlbumMap;
        final /* synthetic */ List<com.oplus.gallery.foundation.database.album.entry.a> $outFinalAlbums;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.foundation.database.album.entry.a aVar, Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> map, List<com.oplus.gallery.foundation.database.album.entry.a> list) {
            super(1);
            this.$cacheAlbum = aVar;
            this.$finalAlbumMap = map;
            this.$outFinalAlbums = list;
        }

        public final Boolean invoke(com.oplus.gallery.foundation.database.album.entry.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "localAlbum");
            com.oplus.gallery.foundation.database.album.entry.a aVar2 = this.$cacheAlbum;
            boolean z = true;
            boolean z2 = aVar2.f13970a == aVar.f13970a;
            if (z2) {
                fk0 fk0 = fk0.f4173a;
                Intrinsics.checkNotNullExpressionValue(aVar2, "$cacheAlbum");
                Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> map = this.$finalAlbumMap;
                List<com.oplus.gallery.foundation.database.album.entry.a> list = this.$outFinalAlbums;
                fk0.getClass();
                int i = aVar.f13970a;
                com.oplus.gallery.foundation.database.album.entry.a aVar3 = map.get(Integer.valueOf(i));
                if (aVar3 != null) {
                    if (!((aVar3.d & 4) == 4) && !bh0.d(aVar3.f13970a)) {
                        z = false;
                    }
                    if (!z) {
                        kg8.c("AlbumSetSyncManager", 3, new bl0(aVar3));
                    }
                }
                if (aVar3 != null) {
                    list.remove(aVar3);
                    kg8.c("AlbumSetSyncManager", 3, new al0(aVar3));
                }
                fk0.E(aVar, aVar2);
                list.add(aVar);
                map.put(Integer.valueOf(i), aVar);
            }
            return Boolean.valueOf(z2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tk0(List<com.oplus.gallery.foundation.database.album.entry.a> list, Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> map, List<com.oplus.gallery.foundation.database.album.entry.a> list2) {
        super(1);
        this.$localAlbums = list;
        this.$finalAlbumMap = map;
        this.$outFinalAlbums = list2;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final Boolean invoke(com.oplus.gallery.foundation.database.album.entry.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "cacheAlbum");
        boolean removeIf = this.$localAlbums.removeIf(new sk0(new a(aVar, this.$finalAlbumMap, this.$outFinalAlbums), 0));
        if (!removeIf) {
            fk0.f4173a.getClass();
            if (((aVar.d & 4) == 4) || bh0.d(aVar.f13970a)) {
                Map<Integer, com.oplus.gallery.foundation.database.album.entry.a> map = this.$finalAlbumMap;
                List<com.oplus.gallery.foundation.database.album.entry.a> list = this.$outFinalAlbums;
                int i = aVar.f13970a;
                if (map.get(Integer.valueOf(i)) == null) {
                    aVar.f(0);
                    aVar.g(0);
                    list.add(aVar);
                    map.put(Integer.valueOf(i), aVar);
                }
                removeIf = true;
            }
        }
        return Boolean.valueOf(removeIf);
    }
}
