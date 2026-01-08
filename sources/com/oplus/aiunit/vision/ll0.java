package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class ll0 extends Lambda implements Function1<a, Boolean> {
    final /* synthetic */ List<a> $outRemovedCacheSystemAlbums;
    final /* synthetic */ int $systemAlbumId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ll0(int i, List<a> list) {
        super(1);
        this.$systemAlbumId = i;
        this.$outRemovedCacheSystemAlbums = list;
    }

    public final Boolean invoke(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "cacheSystemAlbum");
        boolean z = aVar.f13970a == this.$systemAlbumId;
        if (z) {
            this.$outRemovedCacheSystemAlbums.add(aVar);
        }
        return Boolean.valueOf(z);
    }
}
